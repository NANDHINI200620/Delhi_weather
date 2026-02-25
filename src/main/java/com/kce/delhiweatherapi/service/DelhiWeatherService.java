package com.kce.delhiweatherapi.service;

import com.kce.delhiweatherapi.entity.DelhiWeather;
import com.kce.delhiweatherapi.repository.DelhiWeatherRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DelhiWeatherService {

    private final DelhiWeatherRepository repo;

    public DelhiWeatherService(DelhiWeatherRepository repo) {
        this.repo = repo;
    }

    public List<DelhiWeather> getByMonth(int year, int month) {
        return repo.findByYearNoAndMonthNo(year, month);
    }

    public List<DelhiWeather> getByDate(Date dt) {
        return repo.findByDt(dt);
    }

    public Map<String, Double> getTempStats(int year, int month) {
        Object[] row = repo.getTempStats(year, month);

        Map<String, Double> map = new HashMap<>();
        map.put("max", row[0] == null ? null : ((Number) row[0]).doubleValue());
        map.put("min", row[1] == null ? null : ((Number) row[1]).doubleValue());
        map.put("median", row[2] == null ? null : ((Number) row[2]).doubleValue());
        return map;
    }

    public DelhiWeather save(DelhiWeather weather) {
        return repo.save(weather);
    }
}