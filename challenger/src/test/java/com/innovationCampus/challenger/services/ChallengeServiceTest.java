package com.innovationCampus.challenger.services;

import com.innovationCampus.challenger.dto.ChallengeDto;
import com.innovationCampus.challenger.dto.CreateChallengeRequestDto;
import com.innovationCampus.challenger.entities.Challenge;
import com.innovationCampus.challenger.entities.ProofType;
import com.innovationCampus.challenger.entities.User;
import com.innovationCampus.challenger.repositories.ChallengeRepository;
import com.innovationCampus.challenger.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ChallengeServiceTest {

    @Mock
    private ChallengeRepository challengeRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ChallengeService challengeService;

    private User creator;
    private User invitedUser;

    @BeforeEach
    void setUp() {
        creator = new User();
        creator.setId(1L);
        creator.setUsername("creator");

        invitedUser = new User();
        invitedUser.setId(2L);
        invitedUser.setUsername("invited");

        Authentication authentication = mock(Authentication.class);
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getPrincipal()).thenReturn(creator);
        SecurityContextHolder.setContext(securityContext);
    }

    @Test
    void testCreateChallenge() {
        CreateChallengeRequestDto request = new CreateChallengeRequestDto(
                "Test Challenge",
                "Test Description",
                ProofType.PHOTO,
                7,
                List.of(invitedUser.getId())
        );

        when(userRepository.findById(invitedUser.getId())).thenReturn(Optional.of(invitedUser));
        when(challengeRepository.save(any(Challenge.class))).thenAnswer(invocation -> {
            Challenge challenge = invocation.getArgument(0);
            challenge.setId(1L);
            return challenge;
        });

        ChallengeDto result = challengeService.createChallenge(request);

        assertEquals("Test Challenge", result.title());
        assertEquals("Test Description", result.description());
        assertEquals(creator.getId(), result.creatorId());
        assertEquals(2, result.participantCount());
    }
}
