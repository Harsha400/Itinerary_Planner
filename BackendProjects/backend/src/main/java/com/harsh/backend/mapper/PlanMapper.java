package com.harsh.backend.mapper;

import com.harsh.backend.dto.*;
import com.harsh.backend.model.*;

import java.util.List;
import java.util.stream.Collectors;

public class PlanMapper {

    public static PlanDTO toDTO(Plan plan) {

        PlanDTO dto = new PlanDTO();
        dto.planId = plan.getPlanId();
        dto.numOfDays = plan.getNumOfDays();
        dto.city = plan.getCity().getCityName();
        dto.customer = plan.getCustomer().getName();

        dto.days = plan.getDaysplans()
                .stream()
                .map(dp -> {
                    DayDTO d = new DayDTO();
                    d.day = dp.getDay();

                    d.places = dp.getPlacesplans()
                            .stream()
                            .map(pp -> {
                                Place p = pp.getPlace();
                                PlaceDTO placeDTO = new PlaceDTO();

                                placeDTO.placesPlanId = pp.getPlacesPlanId();
                                placeDTO.placeId = p.getPlaceID();
                                placeDTO.placeName = p.getPlaceName();
                                placeDTO.durationReq = p.getDurationReq();
                                placeDTO.entryFee = p.getEntryFee();

                                placeDTO.tags = p.getPlacetags()
                                        .stream()
                                        .map(Placetag::getTagName)
                                        .collect(Collectors.toList());

                                return placeDTO;
                            })
                            .collect(Collectors.toList());

                    return d;
                })
                .collect(Collectors.toList());

        return dto;
    }
}

