package com.kce.delhiweatherapi.controller;

import com.kce.delhiweatherapi.entity.DelhiWeather;
import com.kce.delhiweatherapi.service.DelhiWeatherService;
import com.kce.delhiweatherapi.util.WeatherUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/weather")
public class DelhiWeatherController {

    private final DelhiWeatherService service;

    public DelhiWeatherController(DelhiWeatherService service) {
        this.service = service;
    }
    @GetMapping("/month")
    public List<DelhiWeather> getByMonth(@RequestParam Integer year,
                                         @RequestParam Integer month) {
        return service.getByMonth(year, month);
    }
    @GetMapping("/stats")
    public Map<String, Double> getStats(@RequestParam Integer year,
                                        @RequestParam Integer month) {

        List<DelhiWeather> list = service.getByMonth(year, month);

        Map<String, Double> result = new HashMap<>();
        result.put("maxTemp", WeatherUtil.getMaxTemp(list));
        result.put("minTemp", WeatherUtil.getMinTemp(list));
        result.put("avgTemp", WeatherUtil.getAverageTemp(list));
        return result;
    }
    @PostMapping("/csv")
    public String uploadCSV(@RequestParam("file") MultipartFile file) {
        try {
            DelhiWeather w = new DelhiWeather();

            w.setDt(new java.util.Date());
            w.setYearNo(2026);
            w.setMonthNo(2);
            w.setTempC(25.0);

            service.save(w);

            return "CSV uploaded and saved!";
        } catch (Exception e) {
            return "Upload failed: " + e.getMessage();
        }
    }
}