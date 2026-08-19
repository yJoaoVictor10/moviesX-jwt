package br.com.fiap.fiapmovies.domain.watchlist;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/watchlist-entries")
@RequiredArgsConstructor
public class WatchlistEntryController {

    private final WatchlistEntryRepository watchlistEntryRepository;

    @GetMapping
    public List<WatchlistEntry> listAll(@AuthenticationPrincipal Jwt jwt) {
        var username = jwt.getSubject();
        return watchlistEntryRepository.findByUserUsername(username);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WatchlistEntry save(@RequestBody @Valid WatchlistEntry watchlistEntry) {
        return watchlistEntryRepository.save(watchlistEntry);
    }


}
