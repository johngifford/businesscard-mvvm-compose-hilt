@file:OptIn(ExperimentalCoroutinesApi::class)

package com.jrgifford.businesscardmvvm.ui

import app.cash.turbine.test
import com.jrgifford.businesscardmvvm.data.BusinessCardRepository
import com.jrgifford.businesscardmvvm.model.BusinessCard
import com.jrgifford.businesscardmvvm.testutil.MainDispatcherRule
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test

private class FakeBusinessCardRepository(
    initial: BusinessCard
) : BusinessCardRepository {
    private val state = MutableStateFlow(initial)
    override val card = state.asStateFlow()
    override suspend fun update(card: BusinessCard) { state.value = card }
}

class CardViewModelTest {

    @get:Rule
    val mainRule = MainDispatcherRule()

    private fun makeVm(): Pair<CardViewModel, BusinessCard> {
        val card = BusinessCard(
            name = "John Doe",
            title = "Customer Service Expert",
            email = "johndoe@gmail.com",
            phone = "(555) 555-5555",
            website = "johndoe.com",
            location = "Anytown, CA",
            bio = "Ensuring customer satisfaction since 2000"
        )
        val repo = FakeBusinessCardRepository(card)
        val vm = CardViewModel(repo)
        return vm to card
    }

    @Test
    fun `state starts loading then shows card`() = runTest {
        val (vm, card) = makeVm()
        // Wait for repo → VM pipeline to populate the state
        vm.state.test {
            // first emission: default UiState() from VM (loading = true)
            val first = awaitItem()
            assertThat(first.loading).isTrue()
            assertThat(first.card).isNull()

            // second emission: repo value collected, loading = false, card present
            val second = awaitItem()
            assertThat(second.loading).isFalse()
            assertThat(second.card).isEqualTo(card)

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `share emits UiEffect_Share with formatted text`() = runTest {
        val (vm, card) = makeVm()
        runCurrent()

        vm.effects.test {
            vm.onShareClicked()

            val effect = awaitItem()
            assertThat(effect).isInstanceOf(UiEffect.Share::class.java)

            val text = (effect as UiEffect.Share).text
            // Basic checks – you can assert exact lines if you want
            assertThat(text).contains("${card.name} - ${card.title}")
            assertThat(text).contains("Email: ${card.email}")
            assertThat(text).contains("Phone: ${card.phone}")
            assertThat(text).contains("Website: ${card.website}")
            assertThat(text).contains("Location: ${card.location}")

            cancelAndIgnoreRemainingEvents()
        }
    }
}