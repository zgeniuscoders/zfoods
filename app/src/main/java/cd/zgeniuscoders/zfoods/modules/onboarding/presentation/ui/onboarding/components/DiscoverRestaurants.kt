package cd.zgeniuscoders.zfoods.modules.onboarding.presentation.ui.onboarding.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import cd.zgeniuscoders.zfoods.R
import cd.zgeniuscoders.zfoods.core.presentation.components.ZSizeBox

@Composable
fun DiscoverRestaurants() {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(painter = painterResource(R.drawable.fast_food), contentDescription = "restaurant")
        ZSizeBox()
        Text(
            "Explorez les meilleurs fast-foods près de chez vous",
            fontSize = 28.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Medium
        )
        ZSizeBox()
        Text(
            "Avec ZFood, accédez en un clin d’œil à une grande variété de restaurants et menus.",
            textAlign = TextAlign.Center,
            fontSize = 18.sp
        )
    }
}
