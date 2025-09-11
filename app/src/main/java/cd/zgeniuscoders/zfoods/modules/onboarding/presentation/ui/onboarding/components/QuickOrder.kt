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
fun QuickOrder() {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.people_order),
            contentDescription = "a person get order"
        )
        ZSizeBox()
        Text(
            "Commandez en 3 étapes simples", fontSize = 28.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Medium
        )
        ZSizeBox()
        Text(
            "Choisissez vos plats préférés, personnalisez votre commande et validez en un instant.",
            textAlign = TextAlign.Center,
            fontSize = 18.sp
        )
    }
}
