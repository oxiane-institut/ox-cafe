package com.oxiane.oxcafe.dto.coder.elements;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BuildTimeStatDTO {
    @JsonProperty("p50")
    private int p50;

    @JsonProperty("p95")
    private int p95;

    public int getP50() {
        return p50;
    }

    public void setP50(int p50) {
        this.p50 = p50;
    }

    public int getP95() {
        return p95;
    }

    public void setP95(int p95) {
        this.p95 = p95;
    }
}
