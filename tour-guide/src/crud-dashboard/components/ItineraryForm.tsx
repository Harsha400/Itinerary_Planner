import { Container, Stack, Card, CardContent, TextField, Button, Typography } from "@mui/material";
import { useState } from "react";
import { useNavigate } from "react-router-dom";
export default function ItineraryForm() {
    
  const [place, setPlace] = useState("");
  const [days, setDays] = useState("");
  const [customerId, setCustomerId] = useState("");

  const navigate = useNavigate();

  
    const handleGenerate = async () => {
  const customerId = localStorage.getItem("customerId");

  const res = await fetch("http://localhost:8080/api/plans/generate", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      customerId: Number(customerId),
      cityName: place,
      numOfDays: Number(days)
    })
  });

  const generatedPlan = await res.json();

  navigate("/itinerary", {
    state: {
      plans: [generatedPlan]
    }
  });
};

const handleFetchByCustomer = async () => {
  try {
    const response = await fetch(
      `http://localhost:8080/api/plans/customer/${customerId}/full`
    );
    const data = await response.json();

    navigate("/itinerary", {
      state: {
        plans: data
      }
    });
  } catch (error) {
    console.error("Failed to fetch plans", error);
  }
};


  return (
    <Container maxWidth="sm"> 
      <Stack spacing={3} sx={{ mt: 5 }}>
        <Card sx={{ p: 2 }}>
          <CardContent>
            <Typography variant="h5" sx={{ mb: 2, textAlign: "center" }}>
              Create Your Itinerary
            </Typography>

            <Stack spacing={2}>
              <TextField label="Place" fullWidth value={place} onChange={(e) => setPlace(e.target.value)}/>
              <TextField label="Number of Days" type="number" fullWidth value={days} onChange={(e) => setDays(e.target.value)}/>
              <TextField label="Customer ID" type="number" fullWidth value={customerId} onChange={(e) => setCustomerId(e.target.value)}/>
              <Button variant="contained" size="large" onClick={handleGenerate}>
                Generate
              </Button>
              <Button variant="outlined" size="large" onClick={handleFetchByCustomer}>
                Fetch Existing Plan
              </Button>
            </Stack>
          </CardContent>
        </Card>
      </Stack>
    </Container>
  );
}

