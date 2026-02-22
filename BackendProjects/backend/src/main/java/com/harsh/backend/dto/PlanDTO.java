package com.harsh.backend.dto;

import java.util.List;

public class PlanDTO {
    public Integer planId;
    public Integer numOfDays;
    public String city;
    public String customer;
    public List<DayDTO> days;
}
