package com.innovationCampus.challenger.controllers;

import com.innovationCampus.challenger.dto.ChallengeDto;
import com.innovationCampus.challenger.dto.CreateChallengeRequestDto;
import com.innovationCampus.challenger.dto.VerdictDto;
import com.innovationCampus.challenger.services.ChallengeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/challenges")
@RequiredArgsConstructor
public class ChallengeController {

    private final ChallengeService challengeService;

    @GetMapping
    public List<ChallengeDto> getChallenges(@RequestParam(defaultValue = "active") String tab) {
        return challengeService.getChallenges(tab);
    }

    @PostMapping
    public ResponseEntity<ChallengeDto> createChallenge(@RequestBody CreateChallengeRequestDto request) {
        ChallengeDto challenge = challengeService.createChallenge(request);
        return new ResponseEntity<>(challenge, HttpStatus.CREATED);
    }

    @PostMapping("/{id}/verdict")
    public ResponseEntity<Void> giveVerdict(@PathVariable Long id, @RequestBody VerdictDto request) {
        challengeService.giveVerdict(id, request.userId(), request.accepted());
        return ResponseEntity.ok().build();
    }
    @PostMapping("/{id}/accept")
    public ResponseEntity<Void> acceptChallenge(@PathVariable Long id) {
        challengeService.acceptChallenge(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/decline")
    public ResponseEntity<Void> declineChallenge(@PathVariable Long id) {
        challengeService.declineChallenge(id);
        return ResponseEntity.ok().build();
    }
}
