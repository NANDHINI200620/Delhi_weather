package com.kce.delhiweatherapi.repository;
import com.kce.delhiweatherapi.entity.DelhiWeather;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Date;
import java.util.List;
public interface DelhiWeatherRepository extends JpaRepository<DelhiWeather, Long> {
    List<DelhiWeather> findByYearNoAndMonthNo(Integer yearNo, Integer monthNo);
    List<DelhiWeather> findByDt(Date dt);
    @Query(value = """
        SELECT 
          MAX(temp_c) AS max_temp,
          MIN(temp_c) AS min_temp,
          PERCENTILE_CONT(0.5) WITHIN GROUP (ORDER BY temp_c) AS median_temp
        FROM delhi_weather
        WHERE year_no = :yearNo AND month_no = :monthNo
        """, nativeQuery = true)
    Object[] getTempStats(@Param("yearNo") int yearNo, @Param("monthNo") int monthNo);
}