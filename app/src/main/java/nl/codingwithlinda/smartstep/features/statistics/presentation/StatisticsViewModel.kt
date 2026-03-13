package nl.codingwithlinda.smartstep.features.statistics.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import nl.codingwithlinda.smartstep.core.domain.util.UiText
import nl.codingwithlinda.smartstep.features.statistics.domain.StatisticsManager
import nl.codingwithlinda.smartstep.features.statistics.presentation.model.StatisticsUi
import nl.codingwithlinda.smartstep.features.statistics.presentation.util.toUi
/* FEEDBACK: The production ViewModel imports fakeStatistics from the test utilities package and
 * uses it as the initial state. This means production code depends on test data.
 *
 * Replace with a proper empty/default state:
 *
 *   private val _statistics = MutableStateFlow(
 *       StatisticsUi(
 *           distance = UiText.DynamicText("--"),
 *           energy = UiText.DynamicText("--"),
 *           time = UiText.DynamicText("--")
 *       )
 *   ) */
import nl.codingwithlinda.smartstep.tests.util.fakeStatistics

class StatisticsViewModel(
    statisticsManager: StatisticsManager,
): ViewModel() {

    private val _statistics = MutableStateFlow<StatisticsUi>(
        fakeStatistics
    )

    val statistics = _statistics.asStateFlow()


    init {
        viewModelScope.launch {
            statisticsManager.distanceWalked.collect {concreteDistance ->
                val formatted = String.format(java.util.Locale.getDefault(),"%.1f", concreteDistance.value)

                _statistics.update {
                    it.copy(
                        distance = UiText.DynamicText(
                            formatted + " " + concreteDistance.distance.toUi()
                        )
                    )
                }
            }
        }

        viewModelScope.launch {
            statisticsManager.caloriesBurned.collect {
                val formatted = String.format(java.util.Locale.getDefault(),"%d", it)

                _statistics.update {
                    it.copy(
                        energy = UiText.DynamicText(
                            "$formatted kcal"
                        )
                    )
                }
            }
        }
        viewModelScope.launch {
            statisticsManager.timeWalked.collect {duration ->
                _statistics.update {
                    it.copy(
                        time = UiText.DynamicText(
                            "${duration} min"
                        )
                    )
                }
            }
        }

        /* FEEDBACK: startMinuteCounter() is called in init, but stopMinuteCounter() is never
         * called. When the ViewModel is cleared, the minute counter keeps running.
         *
         * Add cleanup:
         *
         *   override fun onCleared() {
         *       super.onCleared()
         *       statisticsManager.stopMinuteCounter()
         *   }
         *
         * You will also need to store statisticsManager in a property so you can reference it
         * in onCleared():
         *
         *   class StatisticsViewModel(
         *       private val statisticsManager: StatisticsManager,
         *   ): ViewModel() { */
        statisticsManager.startMinuteCounter()

    }
}
