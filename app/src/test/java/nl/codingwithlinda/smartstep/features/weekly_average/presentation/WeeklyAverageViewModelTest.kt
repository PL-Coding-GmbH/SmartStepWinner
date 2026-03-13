package nl.codingwithlinda.smartstep.features.weekly_average.presentation

import app.cash.turbine.test
import assertk.assertThat
import assertk.assertions.hasSize
import kotlinx.coroutines.test.runTest
import nl.codingwithlinda.smartstep.util.BaseJunitTest
import org.junit.Test

class WeeklyAverageViewModelTest : BaseJunitTest(){


    val vm = WeeklyAverageViewModel(fakeDailyStepRepo)

    @Test
    fun `test past week - all seven days in range`()= runTest(testDispatcher) {
        /* FEEDBACK: Minor - This test always passes, no matter what pastWeek returns. onEach is an
         * intermediate Flow operator. Without a terminal operator like .collect() or Turbine's
         * .test {}, the lambda never runs. So the println never executes and there is no assertion.
         *
         * Either remove it or turn it into a real test:
         *
         *   vm.pastWeek.test {
         *       val days = awaitItem()
         *       assertThat(days).hasSize(7)
         *       cancelAndIgnoreRemainingEvents()
         *   } */
        vm.pastWeek.onEach {
            println("past day: $it")
        }
    }

    @Test
    fun `test weekly average viewmodel - flow of items`() = runTest {
        vm.lastSevenStepCounts.test {
            val em0 = awaitItem()
            println("em0: $em0")
            val em1 = awaitItem()
            println("em1: $em1")
            assertThat(em1).hasSize(7)
        }
    }


}