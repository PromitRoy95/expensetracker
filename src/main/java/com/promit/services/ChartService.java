package com.promit.services;

import java.util.List;

import org.springframework.stereotype.Service;
import com.promit.models.BarChartData;
import com.promit.repositories.ChartRepository;

@Service 
public class ChartService {
    private final ChartRepository chartRepository;
    public ChartService(ChartRepository chartRepository) {
        this.chartRepository = chartRepository;
    }

    public List<BarChartData> getBarChartData() {
        return chartRepository.getBarData();
    }

    public List<BarChartData> getPieChartData() {
        return chartRepository.getPieData();
    }
}
