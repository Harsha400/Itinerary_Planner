import { useLocation } from "react-router-dom";
import { useState, useEffect } from "react";
import {
  Container, Card, CardContent, Button, Typography, CardHeader, Divider, Box,FormControl,InputLabel,
  Select, Paper, Chip,Grid, ListItemButton,List, ListItemText,
  MenuItem, SelectChangeEvent, Stack
} from "@mui/material";

export default function ItineraryDisplay() {
  const location = useLocation();

  const [plans, setPlans] = useState<any[]>([]);
  const [editMode, setEditMode] = useState(false);
  const [allPlaces, setAllPlaces] = useState<any[]>([]);
  const [selectedPlace, setSelectedPlace] = useState<{ [day: number]: number }>(
    {}
  );
  const [showAdd, setShowAdd] = useState<{ [day: number]: boolean }>({});
  const [showGuidesForDay, setShowGuidesForDay] = useState<number | null>(null);
const [guides, setGuides] = useState<Guides[]>([]);
const [services, setServices] = useState<LocalService[]>([]);
const [showServicesForDay, setShowServicesForDay] = useState<number | null>(null);
const [selectedDay, setSelectedDay] = useState<number>(1);

interface Guides {
  guideId: number;
  guideName: string;
  phoneNum: string;
  email: string;
  experience: number;
  age: number;
  languages: string;
  price: number;
}

interface LocalService {
  serviceId: number;
  name: string;
  address: string;
  rating: number;
  phone?: string;
  website?: string;
  operatingHours?: string;
  type?: string;
}
  // ---------------- REMOVE PLACE ----------------
  const removePlace = async (planId: number, dayNumber: number, placesPlanId: number) => {
    await fetch(
      `http://localhost:8080/api/plans/placesplan/${placesPlanId}`,
      { method: "DELETE" }
    );

    setPlans(prevPlans =>
      prevPlans.map(plan => {
        if (plan.planId !== planId) return plan;

        return {
          ...plan,
          days: plan.days.map((day: any) => {
            if (day.day !== dayNumber) return day;

            return {
              ...day,
              places: day.places.filter(
                (p: any) => p.placesPlanId !== placesPlanId
              )
            };
          })
        };
      })
    );
  };

  // ---------------- FETCH PLACES BY CITY ----------------
  useEffect(() => {
    if (plans.length === 0) return;

    const city = plans[0].city;
    fetch(`http://localhost:8080/api/places/city/${city}`)
      .then(res => res.json())
      .then(data => setAllPlaces(Array.isArray(data) ? data : []));
  }, [plans]);

  // ---------------- GET PLANS FROM ROUTER ----------------
  useEffect(() => {
    if (location.state?.plans) {
      setPlans(location.state.plans);
    }
  }, [location.state]);

  if (plans.length === 0) {
    return <h2>No itinerary data found.</h2>;
  }

  // ---------------- ADD PLACE ----------------
  const addPlace = async (planId: number, day: number) => {
    const placeId = selectedPlace[day];
    console.log("🟢 Add button clicked", { planId, day, placeId });

    console.log("🟡 Selected placeId =", placeId);
    if (placeId === undefined ){ 
      console.log("❌ placeId is missing");
      return;}

    if (Number.isNaN(placeId)) {
    console.log("❌ placeId is NaN");
    return;
  }

    const res = await fetch("http://localhost:8080/api/plans/add-place", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ planId, day, placeId })
    });

    const updatedPlan = await res.json();
    console.log("UPDATED PLAN FROM API 👉", updatedPlan);

    setPlans(prev =>
      prev.map(p => (p.placeId === updatedPlan.placeId ? updatedPlan : p))
    );

    setShowAdd(prev => ({ ...prev, [day]: false }));
    setSelectedPlace(prev => {
    const updated = { ...prev };
    delete updated[day];
    return updated;
  });
  };

  const MapsLink = (placeName: string, city: string) => {
  const query = encodeURIComponent(`${placeName} ${city}`);
  return `https://www.google.com/maps/search/?api=1&query=${query}`;
};

const fetchGuidesByCity = async (city: string) => {
  if (!city) {
    console.error("cityId is missing");
    return;
  }
  const response = await fetch(`http://localhost:8080/api/guides/city/${city}`);
  const data = await response.json();
  setGuides(data);
};

const fetchServicesByCity = async (city: string) => {
  if (!city) return;

  const response = await fetch(
    `http://localhost:8080/api/local-services/city/${city}`
  );
  const data = await response.json();
  setServices(data);
};
const currentDay = plans[0].days.find(
  (day: any) => day.day === selectedDay
);
// Checks if EVERY placeId is a number
const isValid = allPlaces.every(place => typeof place.placeId === 'number');
console.log("All IDs are numbers:", isValid);

// Find the first element that is causing the "undefined" or Nan issue
const problematicEntry = allPlaces.find(place => typeof place.placeId !== 'number');
if (problematicEntry) {
  console.log("Found string or undefined ID:", problematicEntry.placeId, "Type:", typeof problematicEntry.placeID);
}
  // ---------------- UI ----------------
  return (

    <Container>
      <Typography variant="h5" sx={{ mb: 2, textAlign: "center" }}>
        Your Itinerary
      </Typography>

      <Button variant="outlined" sx={{ mb: 2 }} onClick={() => setEditMode(!editMode)}>
        {editMode ? "Save" : "Edit Plan"}
      </Button>

      {plans.map((plan: any) => {
        console.log("Plan object:", plan);
        return (
        <Card key={plan.planId} sx={{ mb: 4 }}>
          <CardHeader
            title={`Plan ${plan.planId}`}
            subheader={`Customer: ${plan.customer}`}
          />

          <Divider />

          <CardContent>
            
    <Box sx={{ display: "flex", gap: 3 }}>
  
    {/* SIDEBAR */}
    <Box sx={{ display: "flex", gap: 3 }}>
  
  <Box sx={{ width: "25%" }}>
      <Paper elevation={3} sx={{ p: 2 }}>
        {plan.days.map((day: any) => (
          <Button
            key={day.day}
            fullWidth
            variant={selectedDay === day.day ? "contained" : "outlined"}
            sx={{ mb: 1 }}
            onClick={() => setSelectedDay(day.day)}
          >
            Day {day.day}
          </Button>
        ))}
      </Paper>
    </Box>
    <Box sx={{ width: "75%" }}>
            {plan.days
  .filter((day: any) => day.day === selectedDay)
  .map((day: any) => (
              <Paper elevation={3} sx={{ p: 2,mb: 3, borderRadius: 3 }}>
              <Box key={day.day} sx={{ mb: 2 }}>
                
                <Typography variant="h6">Day {day.day}</Typography>
              <Stack direction="row" spacing={2}  sx={{ mt: 2 }} alignItems="center">
                <Button variant="outlined" sx={{ mb: 2, mr: 2 }}  onClick={() => {
                  if (showServicesForDay === day.day) {
                    setShowServicesForDay(null); // collapse
                  } else {
                    setShowServicesForDay(day.day); // expand
                    fetchServicesByCity(plan.city);
                  }}}>
                    View Services
                  </Button>


                <Button variant="outlined" sx={{ mb: 4 }} onClick={() => {
                  if (showGuidesForDay === day.day) {
                    setShowGuidesForDay(null); // collapse
                  } else {
                    setShowGuidesForDay(day.day); // expand
                    fetchGuidesByCity(plan.city);
                  }}}>
                        View Guides
                  </Button>
                  {showGuidesForDay === day.day && (
  <Box sx={{ mt: 2 }}>
    {guides.length === 0 ? (
      <p>No guides available</p>
    ) : (
      guides.map(guide => (
        <Card key={guide.guideId} sx={{ mb: 2 }}>
          <CardContent>
          <Typography variant="h6">{guide.guideName}</Typography>
          <Typography variant="body2">Experience: {guide.experience} years</Typography>
          <Typography variant="body2">Languages: {guide.languages}</Typography>
          <Typography variant="body2">Price: ₹{guide.price}</Typography>
          </CardContent>
        </Card>
      ))
    )}
  </Box>
)}

{showServicesForDay === day.day && (
  <Box sx={{ mt: 2 }}>
    {services.length === 0 ? (
      <Typography>No services available</Typography>
    ) : (
      services.map(service => (
        <Card key={service.serviceId} sx={{ mb: 2 }}>
          <CardContent>
            <Typography variant="h6">
              {service.name}
            </Typography>

            <Typography variant="body2" color="text.secondary">
              {service.address}
            </Typography>

            <Typography sx={{ mt: 1 }}>
              ⭐ {service.rating}
            </Typography>

            {service.operatingHours && (
              <Typography variant="body2">
                🕒 {service.operatingHours}
              </Typography>
            )}

            {service.phone && (
              <Typography variant="body2">
                📞 {service.phone}
              </Typography>
            )}
          </CardContent>
        </Card>
      ))
    )}
  </Box>
)}


                <Button size="small" variant="outlined" onClick={() =>
                    setShowAdd(prev => ({ ...prev, [day.day]: true }))
                  }
                >
                  Add Place
                </Button>
                </Stack>
                {showAdd[day.day] && (
                  <Box sx={{ mt: 2 }}>
                    <FormControl fullWidth size="small">
                      <InputLabel>Select Place</InputLabel>
                      <Select
                        value={selectedPlace[day.day] ?? ""}
                        label="Select Place"
                        onChange={(e) =>{
                          //console.log(e.target.value) 
                          const newValue = e.target.value;
                          console.log("Selected Value Type:", typeof newValue);                         
                          setSelectedPlace(prev => ({
                            ...prev,
                            [day.day]:  Number(e.target.value)
                          })) 
                         
                         console.log(e)
                          }}>
                       
                        {allPlaces.map(place => (
                          <MenuItem
                            key={place.placeId}
                            value={place.placeId}>
                            {console.log(place.placeId)}
                            {place.placeName}
                          </MenuItem>
                          
                        ))}
                      </Select>
                    </FormControl>

                    <Button sx={{ mt: 1 }} variant="contained" size="small"
                     onClick={() => addPlace(plan.planId, day.day)}>
                      Add
                    </Button>
                  </Box>
                )}

                {day.places.map((place: any, idx: number) => (
                  <Box key={idx} sx={{ ml: 2 }}>
                    <p>Place: {place.placeName}</p>
                    <a href={MapsLink(place.placeName, plan.city)}
                  target="_blank"
                  rel="noopener noreferrer"
                  style={{ color: "#1382f0ff", textDecoration: "none" }}>
                    View on Google Maps
                 </a>
                    <p>Duration: {place.durationReq} hrs</p>
                    <p>Cost: ₹{place.entryFee}</p>

                    {editMode && (
                      <Button color="error" size="small" variant="outlined"
                        onClick={() =>
                          removePlace(plan.planId,day.day,place.placesPlanId)
                        }>
                        Remove
                      </Button>
                    )}

                    <p>Tags: {place.tags.join(", ")}</p>
                  </Box>
                ))}
              </Box>
              </Paper>
            ))}
            </Box>
            </Box>
            </Box>
            
          </CardContent>
        </Card>
        );
})}
    </Container>
  );
}
