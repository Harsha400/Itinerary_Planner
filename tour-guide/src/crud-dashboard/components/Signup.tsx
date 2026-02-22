import { Container, TextField, Button, Stack, Typography } from "@mui/material";
import { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Signup() {
  const [customerId, setCustomerId] = useState("");
  const navigate = useNavigate();

  const handleContinue = () => {
    if (!customerId) return;

    // store selected customer
    localStorage.setItem("customerId", customerId);

    // go to itinerary form
    navigate("/itinerary-form");
  };

  return (
    <Container maxWidth="sm">
      <Stack spacing={3} sx={{ mt: 5 }}>
        <Typography variant="h5" align="center">
          Select Customer
        </Typography>

        <TextField
          label="Customer ID"
          type="number"
          value={customerId}
          onChange={(e) => setCustomerId(e.target.value)}
          fullWidth
        />

        <Button variant="contained" onClick={handleContinue}>
          Continue
        </Button>
      </Stack>
    </Container>
  );
}
