package cd.zgeniuscoders.zfoods.modules.catolog.presentation.ui.home

sealed interface HomeEvent {
    data object OnPullRefresh : HomeEvent
}