/*import {Container, Typography} from "@mui/material";
import ItineraryForm from "./crud-dashboard/components/ItineraryForm";
export default function NewApp() {
  return (
    <div>
      <Typography variant = "h5" sx={{ textAlign: "center" }}>
      <h1>My Itinerary Builder</h1></Typography>
      <ItineraryForm />
    </div>
  );
}
*/
/*import { Container, Typography } from "@mui/material";
import ItineraryForm from "./crud-dashboard/components/ItineraryForm";
import ItineraryDisplay from "./crud-dashboard/components/ItineraryDisplay";

import { BrowserRouter, Routes, Route } from "react-router-dom";

export default function NewApp() {
  return (
    <BrowserRouter>
      <Container maxWidth="md" sx={{ mt: 4 }}>
        <Typography variant="h4" sx={{ textAlign: "center", mb: 3 }}>
          My Itinerary Builder
        </Typography>

        <Routes>
          <Route path="/" element={<ItineraryForm />} />
          <Route path="/itinerary" element={<ItineraryDisplay />} />
        </Routes>
      </Container>
    </BrowserRouter>
  );
}
*/
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import ItineraryForm from "./crud-dashboard/components/ItineraryForm";
import ItineraryDisplay from "./crud-dashboard/components/ItineraryDisplay";
import Signup from "./crud-dashboard/components/Signup";

export default function NewApp() {
  return (
    <Router>
      <Routes>
        <Route path="/signup" element={<Signup />} />
        <Route path="/itinerary-form" element={<ItineraryForm />} />
        <Route path="/itinerary" element={<ItineraryDisplay />} />
        <Route path="/" element={<Signup />} />
      </Routes>
    </Router>
  );
}
