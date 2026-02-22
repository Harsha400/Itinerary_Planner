import { Card, CardContent, Typography, Box } from "@mui/material";

const sampleItinerary = {
  days: [
    { place: "Goa Beach", duration: "3 hours", cost: "₹500" },
    { place: "Fort Aguada", duration: "2 hours", cost: "₹200" },
  ],
};

export default function ItineraryPage() {
  return (
    <Box p={3}>
      <Typography variant="h4" gutterBottom>
        Your Itinerary
      </Typography>

      {sampleItinerary.days.map((day, index) => (
        <Card key={index} sx={{ mb: 2 }}>
          <CardContent>
            <Typography variant="h6">Day {index + 1}</Typography>
            <Typography>Place: {day.place}</Typography>
            <Typography>Duration: {day.duration}</Typography>
            <Typography>Cost: {day.cost}</Typography>
          </CardContent>
        </Card>
      ))}
    </Box>
  );
}
