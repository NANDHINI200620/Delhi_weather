package com.kce.delhiweatherapi.util;
import java.util.List;
import com.kce.delhiweatherapi.entity.DelhiWeather;
public class WeatherUtil {
	public static double getMaxTemp(List<DelhiWeather> list) {
        return list.stream()
                .mapToDouble(DelhiWeather::getTempC)
                .max()
                .orElse(0);
    }

    public static double getMinTemp(List<DelhiWeather> list) {
        return list.stream()
                .mapToDouble(DelhiWeather::getTempC)
                .min()
                .orElse(0);
    }

    public static double getAverageTemp(List<DelhiWeather> list) {
        return list.stream()
                .mapToDouble(DelhiWeather::getTempC)
                .average()
                .orElse(0);
    }
}
