package k4ustu3h.quickbite.ui.components.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.material3.ExpandedFullScreenSearchBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.ListItem
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SearchBarValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import k4ustu3h.quickbite.data.model.Restaurant
import k4ustu3h.quickbite.ui.theme.icon.ArrowBack
import k4ustu3h.quickbite.ui.theme.icon.Close
import k4ustu3h.quickbite.ui.theme.icon.Search
import kotlinx.coroutines.launch

@Composable
fun HomeSearchBar(
    onRestaurantClick: (String) -> Unit,
    restaurants: List<Restaurant>,
    textFieldState: TextFieldState,
    modifier: Modifier = Modifier,
) {
    val searchBarState = rememberSearchBarState()
    val scope = rememberCoroutineScope()

    val inputField = @Composable {
        SearchBarDefaults.InputField(
            textFieldState,
            searchBarState,
            {
                scope.launch { searchBarState.animateToCollapsed() }
            },
            placeholder = {
                Text(
                    "Search restaurants, cuisines, or dishes",
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                )
            },
            leadingIcon = {
                if (searchBarState.currentValue == SearchBarValue.Expanded) {
                    IconButton(
                        { scope.launch { searchBarState.animateToCollapsed() } },
                        IconButtonDefaults.shapes(),
                    ) {
                        Icon(ArrowBack, "Back")
                    }
                } else {
                    Icon(Search, null)
                }
            },
            trailingIcon = {
                if (searchBarState.targetValue == SearchBarValue.Expanded) {
                    IconButton({ textFieldState.clearText() }, IconButtonDefaults.shapes()) {
                        Icon(Close, "Clear search")
                    }
                }
            },
        )
    }

    SearchBar(
        searchBarState,
        inputField,
        modifier.fillMaxWidth(),
    )

    ExpandedFullScreenSearchBar(searchBarState, inputField) {
        val query = textFieldState.text.toString().trim()
        val matches = remember(restaurants, query) {
            if (query.isEmpty()) {
                emptyList()
            } else {
                restaurants.filter { restaurant ->
                    restaurant.name.contains(
                        query,
                        true,
                    ) || restaurant.area.contains(
                        query,
                        true,
                    ) || restaurant.cuisines.any {
                        it.contains(
                            query,
                            true,
                        )
                    } || restaurant.dishes.any { it.name.contains(query, true) }
                }
            }
        }
        LazyColumn {
            items(matches, { it.id }) { restaurant ->
                ListItem(
                    { Text(restaurant.name) },
                    Modifier.clickable {
                        scope.launch { searchBarState.animateToCollapsed() }
                        onRestaurantClick(restaurant.id)
                    },
                    supportingContent = {
                        Text("${restaurant.cuisines.joinToString(", ")} · ${restaurant.area}")
                    },
                )
            }
        }
    }
}
