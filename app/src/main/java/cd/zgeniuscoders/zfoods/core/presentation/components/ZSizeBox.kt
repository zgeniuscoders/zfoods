package cd.zgeniuscoders.zfoods.core.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ZSizeBox(width: Dp = 0.dp, height: Dp = 10.dp) {
    Box(modifier = Modifier
        .height(height)
        .width(width))
}