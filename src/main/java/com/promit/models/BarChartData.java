package com.promit.models;

public class BarChartData {
    private String label;
    private Long data;

    public BarChartData(String label, Long data) {
        this.label = label;
        this.data = data;
    }

    public String getLabel() {
        return this.label;
    }

    public Long getData() {
        return this.data;
    }
}
