package com.harsh.backend.controller;
import com.harsh.backend.dto.AddPlaceRequest;
import com.harsh.backend.dto.PlanDTO;
import com.harsh.backend.mapper.PlanMapper;
import com.harsh.backend.dto.CreatePlanRequest;
import com.harsh.backend.model.Customer;
import com.harsh.backend.model.City;
import com.harsh.backend.model.Place;

import com.harsh.backend.repository.CustomerRepository;
import com.harsh.backend.repository.CityRepository;
import com.harsh.backend.repository.PlaceRepository;
import com.harsh.backend.repository.PlacesplanRepository;
import com.harsh.backend.repository.DaysplanRepository;

import com.harsh.backend.model.Daysplan;
import com.harsh.backend.model.Placesplan;
import com.harsh.backend.model.Plan;
import com.harsh.backend.repository.PlanRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/plans")
@CrossOrigin(origins = "*")
public class PlanController {
    private final PlanRepository planRepository;
    private final CustomerRepository customerRepository;
    private final CityRepository cityRepository;
    private final PlaceRepository placeRepository;
    private final PlacesplanRepository placesplanRepository;
    private final DaysplanRepository daysplanRepository;

    public PlanController(
            PlanRepository planRepository,
            CustomerRepository customerRepository,
            CityRepository cityRepository,
            PlaceRepository placeRepository,
            PlacesplanRepository placesplanRepository,
            DaysplanRepository daysplanRepository
    ) {
        this.planRepository = planRepository;
        this.customerRepository = customerRepository;
        this.cityRepository = cityRepository;
        this.placeRepository = placeRepository;
        this.placesplanRepository = placesplanRepository;
        this.daysplanRepository = daysplanRepository;
    }

    // 1️⃣ Existing endpoint -> get all plans
    @GetMapping
    public List<Plan> getAllPlans() {
        return planRepository.findAll();
    }

    // 2️⃣ NEW endpoint -> get plans by Customer ID
    @GetMapping("/customer/{customerId}")
    public List<Plan> getPlansByCustomerId(@PathVariable Integer customerId) {
        return planRepository.findByCustomerId(customerId);
    }

    @GetMapping("/customer/{customerId}/full")
    public List<PlanDTO> getFullPlans(@PathVariable Integer customerId) {

        List<Plan> plans = planRepository.findByCustomerId(customerId);

        // Convert entities → DTO
        return plans.stream()
                .map(PlanMapper::toDTO)
                .toList();
    }

    @PostMapping("/generate")
    public PlanDTO generatePlan(@RequestBody CreatePlanRequest request) {

        // Fetch customer
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // Fetch city
        City city = cityRepository.findByCityName(request.getCityName());
        if (city == null) {
            throw new RuntimeException("City not found");
        }

        //Fetch places of that city
        List<Place> places = new ArrayList<>(placeRepository.findByCity(city));
        Collections.shuffle(places);

        //Create Plan
        Plan plan = new Plan();
        plan.setCustomer(customer);
        plan.setCity(city);
        plan.setNumOfDays(request.getNumOfDays());

        List<Daysplan> daysplans = new ArrayList<>();

        int day = 1;
        int hoursLeft = 6;
        Daysplan currentDay = new Daysplan();
        currentDay.setDay(day);
        currentDay.setPlan(plan);
        currentDay.setPlacesplans(new ArrayList<>());

        for (Place place : places) {

            if (place.getDurationReq() > hoursLeft) {
                // start next day
                daysplans.add(currentDay);

                day++;
                if (day > request.getNumOfDays()) break;

                currentDay = new Daysplan();
                currentDay.setDay(day);
                currentDay.setPlan(plan);
                currentDay.setPlacesplans(new ArrayList<>());

                hoursLeft = 6;
            }

            Placesplan pp = new Placesplan();
            pp.setPlace(place);
            pp.setDaysplan(currentDay);

            currentDay.getPlacesplans().add(pp);
            hoursLeft -= place.getDurationReq();
        }

        if (day <= request.getNumOfDays() && !currentDay.getPlacesplans().isEmpty()) {
            daysplans.add(currentDay);
        }
        plan.setDaysplans(daysplans);

        // 5️⃣ Save plan (cascade saves days & places)
        Plan savedPlan = planRepository.save(plan);

        // 6️⃣ Convert to DTO and return
        return PlanMapper.toDTO(savedPlan);
    }
    @DeleteMapping("/placesplan/{placesPlanId}")
    public void deletePlaceFromDay(@PathVariable Integer placesPlanId) {

        Placesplan pp = placesplanRepository.findById(placesPlanId)
                .orElseThrow(() -> new RuntimeException("Place not found in plan"));

        placesplanRepository.delete(pp);
    }

    //@PostMapping("/add-place")
    @PostMapping("/add-place")
    public PlanDTO addPlaceToPlan(@RequestBody AddPlaceRequest request) {

        // 1. Fetch plan
        Plan plan = planRepository.findById(request.getPlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        // 2. Fetch day
        Daysplan day = daysplanRepository.findByPlanAndDay(plan, request.getDay());


        if (day == null) {
            throw new RuntimeException("Day not found in plan");
        }

        // 3. Fetch place
        Place place = placeRepository.findById(request.getPlaceId())
                .orElseThrow(() -> new RuntimeException("Place not found"));

        // 4. Create join entity
        Placesplan pp = new Placesplan();
        pp.setPlace(place);
        pp.setDaysplan(day);

        // 5. Save

        placesplanRepository.save(pp);

        // Reload plan so it reflects new place
        Plan updatedPlan = planRepository.findById(plan.getPlanId()).get();

        // 6. Return updated plan
        return PlanMapper.toDTO(updatedPlan);
    }

}

