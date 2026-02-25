package com.kce.delhiweatherapi.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "DELHI_WEATHER")
public class DelhiWeather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DT", nullable = false)
    private Date dt;

    @Column(name = "WEATHER_CONDITION")
    private String weatherCondition;

    @Column(name = "TEMP_C")
    private Double tempC;

    @Column(name = "HUMIDITY")
    private Double humidity;

    @Column(name = "PRESSURE")
    private Double pressure;

    @Column(name = "HEAT_INDEX_C")
    private Double heatIndexC;

    @Column(name = "YEAR_NO")
    private Integer yearNo;

    @Column(name = "MONTH_NO")
    private Integer monthNo;

    @Column(name = "DAY_NO")
    private Integer dayNo;

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDt() {
        return dt;
    }

    public void setDt(Date dt) {
        this.dt = dt;
    }

    public String getWeatherCondition() {
        return weatherCondition;
    }

    public void setWeatherCondition(String weatherCondition) {
        this.weatherCondition = weatherCondition;
    }

    public Double getTempC() {
        return tempC;
    }

    public void setTempC(Double tempC) {
        this.tempC = tempC;
    }

    public Double getHumidity() {
        return humidity;
    }

    public void setHumidity(Double humidity) {
        this.humidity = humidity;
    }

    public Double getPressure() {
        return pressure;
    }

    public void setPressure(Double pressure) {
        this.pressure = pressure;
    }

    public Double getHeatIndexC() {
        return heatIndexC;
    }

    public void setHeatIndexC(Double heatIndexC) {
        this.heatIndexC = heatIndexC;
    }

    public Integer getYearNo() {
        return yearNo;
    }

    public void setYearNo(Integer yearNo) {
        this.yearNo = yearNo;
    }

    public Integer getMonthNo() {
        return monthNo;
    }

    public void setMonthNo(Integer monthNo) {
        this.monthNo = monthNo;
    }

    public Integer getDayNo() {
        return dayNo;
    }

    public void setDayNo(Integer dayNo) {
        this.dayNo = dayNo;
    }
}