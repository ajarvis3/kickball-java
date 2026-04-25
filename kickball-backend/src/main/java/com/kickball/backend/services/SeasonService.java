package com.kickball.backend.services;

import com.kickball.backend.domain.SeasonDTO;
import com.kickball.backend.entities.League;
import com.kickball.backend.entities.Season;
import com.kickball.backend.repositories.LeagueRepository;
import com.kickball.backend.repositories.SeasonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeasonService {

    private final SeasonRepository seasonRepository;
    private final LeagueRepository leagueRepository;

    public SeasonService(SeasonRepository seasonRepository, LeagueRepository leagueRepository) {
        this.seasonRepository = seasonRepository;
        this.leagueRepository = leagueRepository;
    }

    public List<Season> getAllSeasons() {
        return seasonRepository.findAll();
    }

    public Season getSeasonById(Long id) {
        return ServiceSupport.requireEntity(seasonRepository, id, "Season");
    }

    public Season createSeason(SeasonDTO seasonDTO) {
        Season season = new Season();
        applyChanges(season, seasonDTO);
        return seasonRepository.save(season);
    }

    public Season updateSeason(Long id, SeasonDTO seasonDTO) {
        Season season = getSeasonById(id);
        applyChanges(season, seasonDTO);
        return seasonRepository.save(season);
    }

    public void deleteSeason(Long id) {
        seasonRepository.delete(getSeasonById(id));
    }

    private void applyChanges(Season season, SeasonDTO seasonDTO) {
        League league = seasonDTO.getLeagueId() == null
                ? null
                : ServiceSupport.requireEntity(leagueRepository, seasonDTO.getLeagueId(), "League");
        season.setName(seasonDTO.getName());
        season.setLeague(league);
    }
}
