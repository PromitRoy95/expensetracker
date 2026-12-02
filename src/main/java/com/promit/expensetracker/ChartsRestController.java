package com.promit.expensetracker;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.promit.services.ChartService;
import com.promit.models.BarChartData;

@RestController 
@Controller 
public class ChartsRestController {
    private final ChartService chartService;

    public ChartsRestController(ChartService chartService) {
        this.chartService = chartService;
    }

    @RequestMapping("api/chartdata/bar")
    public List<BarChartData> getBarChartData() {
        return chartService.getBarChartData();
    }

    @RequestMapping("api/chartdata/pie")
    public List<BarChartData> getPieChartData() {
        return chartService.getPieChartData();
    }
}
