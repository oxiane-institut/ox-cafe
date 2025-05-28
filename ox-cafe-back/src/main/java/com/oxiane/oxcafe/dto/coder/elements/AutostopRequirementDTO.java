package com.oxiane.oxcafe.dto.coder.elements;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class AutostopRequirementDTO {
    @JsonProperty("days_of_week")
    private List<String> daysOfWeek;

    @JsonProperty("weeks")
    private int weeks;

    public List<String> getDaysOfWeek() {
        return daysOfWeek;
    }

    public void setDaysOfWeek(List<String> daysOfWeek) {
        this.daysOfWeek = daysOfWeek;
    }

    public int getWeeks() {
        return weeks;
    }

    public void setWeeks(int weeks) {
        this.weeks = weeks;
    }
}