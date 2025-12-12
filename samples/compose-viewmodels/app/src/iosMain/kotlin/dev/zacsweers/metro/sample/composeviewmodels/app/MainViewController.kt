package dev.zacsweers.metro.sample.composeviewmodels.app

import androidx.compose.ui.window.ComposeUIViewController
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.createGraph
import dev.zacsweers.metro.sample.composeviewmodels.details.DetailsBindings
import dev.zacsweers.metro.sample.composeviewmodels.home.HomeBindings
import dev.zacsweers.metro.sample.composeviewmodels.settings.SettingsBindings
import dev.zacsweers.metrox.viewmodel.ViewModelGraph

val iosAppGraph: AppGraph by lazy {
  createGraph<AppGraph>()
}

fun MainViewController() = ComposeUIViewController {
  ComposeApp(iosAppGraph.metroViewModelFactory)
}

@DependencyGraph(
  AppScope::class, bindingContainers = [
    HomeBindings::class,
    DetailsBindings::class,
    SettingsBindings::class
  ]
)
interface AppGraph : ViewModelGraph
