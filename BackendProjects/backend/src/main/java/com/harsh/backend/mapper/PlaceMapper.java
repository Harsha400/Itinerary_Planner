package com.harsh.backend.mapper;

import com.harsh.backend.dto.PlaceDTO;
import com.harsh.backend.model.Place;

public class PlaceMapper {

    public static PlaceDTO toDTO(Place place) {
        PlaceDTO dto = new PlaceDTO();

        dto.placeId = place.getPlaceID();   // 🔥 KEY FIX
        dto.placeName = place.getPlaceName();
        dto.durationReq = place.getDurationReq();
        dto.entryFee = place.getEntryFee();

        return dto;
    }
}
