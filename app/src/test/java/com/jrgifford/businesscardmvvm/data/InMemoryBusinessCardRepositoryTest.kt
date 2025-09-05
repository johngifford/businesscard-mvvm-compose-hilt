package com.jrgifford.businesscardmvvm.data

import app.cash.turbine.test
import com.jrgifford.businesscardmvvm.model.BusinessCard
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Test

class InMemoryBusinessCardRepositoryTest {

    @Test
    fun `emits initial card then updates`() = runTest {
        val initial = BusinessCard(
            name = "John", title = "Dev",
            email = "j@g.com", phone = "111", website = "johng.dev", location = "MTV"
        )
        val updated = initial.copy(name = "John G.")

        val repo = InMemoryBusinessCardRepository()
        // seed repo to known value (matches your prod default or change default in repo)
        repo.update(initial)

        repo.card.test {
            assertThat(awaitItem()).isEqualTo(initial)
            repo.update(updated)
            assertThat(awaitItem()).isEqualTo(updated)
            cancelAndIgnoreRemainingEvents()
        }
    }
}