package cd.zgeniuscoders.zfoods.modules.catolog.presentation.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import cd.zgeniuscoders.zfoods.R
import cd.zgeniuscoders.zfoods.core.presentation.components.ZButton
import cd.zgeniuscoders.zfoods.core.presentation.components.ZSizeBox
import cd.zgeniuscoders.zfoods.core.presentation.components.ZTextField
import cd.zgeniuscoders.zfoods.modules.catolog.presentation.models.CategoryUi
import cd.zgeniuscoders.zfoods.modules.catolog.presentation.models.ProductUi
import cd.zgeniuscoders.zfoods.ui.theme.ZfoodsTheme
import coil3.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomePage(navHostController: NavController, snackbar: SnackbarHostState) {

    val vm = koinViewModel<HomeViewModel>()
    val state by vm.state.collectAsState()
    val onEvent = vm::onTriggerEvent

    LaunchedEffect(state.flashMessage) {
        if (state.flashMessage != null && state.flashMessage!!.isNotBlank()) {
            snackbar.showSnackbar(state.flashMessage ?: "")
        }
    }

    HomeBody(
        state, snackbar, onEvent
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeBody(
    state: HomeState,
    snackbar: SnackbarHostState,
    onEvent: (HomeEvent) -> Unit
) {

    Scaffold(
        topBar = { TopAppBar(title = { Text("ZFood") }) },
        snackbarHost = {
            SnackbarHost(hostState = snackbar)
        },
    ) { innerP ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .padding(innerP)
        ) {
            item(span = { GridItemSpan(2) }) {
                SearchSection(state.search, onEvent)
            }
            item(span = { GridItemSpan(2) }) {
                CategoriesSection(state.categories)
            }
            item(span = { GridItemSpan(2) }) {
                DrinkSection(productList)
            }
            item(span = { GridItemSpan(2) }) {
                Text(
                    "Decouvrir nos plats",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                )
            }
            items(state.products) { product ->
                ProductItem(product)
            }
        }
    }

}

@Composable
fun CategoriesSection(categories: List<CategoryUi>) {
    Column {
        ZSizeBox()
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(categories) { category ->
                Column(
                    modifier = Modifier.width(60.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Card {
                        AsyncImage(
                            model = category.photo,
                            contentDescription = category.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(40.dp),
                        )
                    }
                    ZSizeBox()
                    Text(
                        category.name,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun SearchSection(search: String, onEvent: (HomeEvent) -> Unit) {
    Column {
        Text(
            "Que désirez-vous \nCommander ?",
            fontSize = 28.sp,
            fontWeight = FontWeight.Medium,
            lineHeight = 34.sp
        )
        ZSizeBox()
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ZTextField(
                leadingIcon = {
                    Icon(
                        Icons.Rounded.Search,
                        contentDescription = "search icon"
                    )
                },
                modifier = Modifier
                    .weight(0.7f)
                    .height(50.dp),
                value = search,
                placeholder = {
                    Text("Recherche...")
                },
                onValueChange = {})
            ZButton(
                modifier = Modifier
                    .weight(0.2f)
                    .height(50.dp),
                shape = RoundedCornerShape(8.dp),
                content = {
                    Icon(Icons.Rounded.FilterList, contentDescription = "filter icon")
                }, onClick = {

                })
        }
    }
}

@Composable
fun DrinkSection(products: List<ProductUi>) {
    Column {
        Row(
            modifier = Modifier
                .padding(vertical = 10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Boissons",
                fontWeight = FontWeight.Medium,
                fontSize = 18.sp,
            )
            Text(
                "Voir tout",
                color = MaterialTheme.colorScheme.primary
            )
        }
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(products) { product ->
                ProductItem(product)
            }
        }
    }
}

@Composable
fun ProductItem(product: ProductUi) {

    Column {
        Card {
            AsyncImage(
                model = product.photo,
                contentDescription = product.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(180.dp)
                    .height(180.dp),
            )
        }
        ZSizeBox()
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(product.name, fontWeight = FontWeight.Medium, fontSize = 18.sp)
                Text(product.price, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
            Box(modifier = Modifier.weight(1f))
            IconButton(onClick = {}) {
                Icon(Icons.Default.AddShoppingCart, contentDescription = "add to cart button")
            }
        }
        ZSizeBox()
    }
}


@PreviewLightDark
@Composable
private fun HomePreview() {
    ZfoodsTheme {
        HomeBody(HomeState(), SnackbarHostState(), {})
    }
}

var productList = (0..10).map {
    ProductUi(
        it,
        name = "Chawarma $it",
        "",
        "${it * 250}  $",
        "category",
        "zfood",
        "une descriptipon banale pour tout les produits"
    )
}
var categoriesList = (0..10).map {
    CategoryUi(
        id = it,
        name = "Desert",
        photo = ""
    )
}