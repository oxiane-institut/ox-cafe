package com.oxiane.oxcafe.dto.coder.elements;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;

public class MatchedProvisionersDTO {
    private int count;

    private int available;

    @JsonProperty("most_recently_seen")
    private OffsetDateTime mostRecentlySeen;

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int getAvailable() {
        return available;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    public OffsetDateTime getMostRecentlySeen() {
        return mostRecentlySeen;
    }

    public void setMostRecentlySeen(OffsetDateTime mostRecentlySeen) {
        this.mostRecentlySeen = mostRecentlySeen;
    }
}
