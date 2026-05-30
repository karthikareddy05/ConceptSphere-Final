package com.conceptsphere.backend.model;

import java.util.List;

public class HcfRequest {
    private List<Integer> numbers;

    public HcfRequest() {
    }

    public HcfRequest(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public void setNumbers(List<Integer> numbers) {
        this.numbers = numbers;
    }
}
