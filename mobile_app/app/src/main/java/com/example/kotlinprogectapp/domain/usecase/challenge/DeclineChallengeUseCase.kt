package com.example.kotlinprogectapp.domain.usecase.challenge

import com.example.kotlinprogectapp.domain.repository.ChallengeRepository
import javax.inject.Inject

class DeclineChallengeUseCase @Inject constructor(
    private val repository: ChallengeRepository
) {
    suspend operator fun invoke(challengeId: Long) =
        repository.declineChallenge(challengeId)
}