package com.harsh.backend.dto;

public class AddPlaceRequest {

        private Integer planId;
        private Integer day;
        private Integer placeId;

        // getters & setters
        public Integer getPlanId() {
            return planId;
        }

        public void setPlanId(Integer planId) {
            this.planId = planId;
        }
        public Integer getDay() {
            return day;
        }

        public void setDay(Integer day) {
            this.day = day;
        }
        public Integer getPlaceId() {
            return placeId;
        }

        public void setPlaceId(Integer placeId) {
            this.placeId = placeId;
        }

}
