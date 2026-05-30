package com.conceptsphere.backend.model;

import java.util.List;

public class HcfResponse {
    private String message;
    private Integer hcf;
    private List<String> steps;

    public HcfResponse() {
    }

    public HcfResponse(String message, Integer hcf, List<String> steps) {
        this.message = message;
        this.hcf = hcf;
        this.steps = steps;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getHcf() {
        return hcf;
    }

    public void setHcf(Integer hcf) {
        this.hcf = hcf;
    }

    public List<String> getSteps() {
        return steps;
    }

    public void setSteps(List<String> steps) {
        this.steps = steps;
    }
}
