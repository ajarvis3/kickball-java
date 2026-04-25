import { Navigate, Route, Routes } from "react-router-dom";
import ControlBar from "./components/ControlBar/ControlBar";
import { LoginPage, SignupPage } from "./pages/AuthPage/index";
import LeagueDashboardPage from "./pages/LeagueDashboardPage/index";
import LeagueSearchPage from "./pages/LeagueSearchPage/index";
import GameViewPage, { UmpireViewPage } from "./pages/GameViewPage/index";
import PlayerDashboardPage from "./pages/PlayerDashboardPage/index";
import SeasonDashboardPage from "./pages/SeasonDashboardPage/index";
import TeamDashboardPage from "./pages/TeamDashboardPage/index";

export default function App() {
  return (
    <>
      <ControlBar />
      <Routes>
        <Route path="/" element={<Navigate to="/league-search" replace />} />
        <Route path="/league-search" element={<LeagueSearchPage />} />
        <Route path="/login" element={<LoginPage />} />
        <Route path="/signup" element={<SignupPage />} />
        <Route path="/league-dashboard" element={<LeagueDashboardPage />} />
        <Route path="/team-dashboard" element={<TeamDashboardPage />} />
        <Route path="/player-dashboard" element={<PlayerDashboardPage />} />
        <Route path="/game-view" element={<GameViewPage />} />
        <Route path="/umpire-view" element={<UmpireViewPage />} />
        <Route path="/season-dashboard" element={<SeasonDashboardPage />} />
        <Route path="*" element={<Navigate to="/league-search" replace />} />
      </Routes>
    </>
  );
}
