package com.example.restaurantcompose.ui.restaurant.detail

import android.R.attr.onClick
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.restaurantcompose.ui.theme.AppBackground
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.LocalParking
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import com.example.restaurantcompose.data.repository.MenuItem
import com.example.restaurantcompose.data.repository.PriceSort
import com.example.restaurantcompose.ui.components.CartIconButton
import com.example.restaurantcompose.ui.restaurant.list.AnimatedListItem
import com.example.restaurantcompose.ui.theme.AppSurface
import com.example.restaurantcompose.ui.theme.AppSurfaceHigh
import com.example.restaurantcompose.ui.theme.Green
import com.example.restaurantcompose.ui.theme.TextMuted
import com.example.restaurantcompose.ui.theme.TextPrimary
import com.example.restaurantcompose.ui.theme.TextSecondary
import kotlin.collections.listOf


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RestaurantMenuScreen(
    onBack: () -> Unit,
    onItemClick: (restaurantId: Int, itemId: Int) -> Unit,
    onCartClick: () -> Unit,
    viewModel: RestaurantMenuViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBackIosNew, contentDescription = "Back", tint = TextPrimary, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(4.dp))
                Column {
                    Text(
                        uiState.restaurantName.ifBlank { "Menu" },
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (uiState.restaurantAddress.isNotBlank()) {
                        Text(
                            uiState.restaurantAddress,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Spacer(modifier = Modifier.weight(1f))

                CartIconButton(onClick = onCartClick)
            }

            if (uiState.restaurantType.isNotBlank()) {
                Row(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(AppSurfaceHigh)
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text(uiState.restaurantType, style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                    }
                    if (uiState.hasParking) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.Default.LocalParking, contentDescription = "Parking", tint = Green, modifier = Modifier.size(15.dp))
                        Spacer(modifier = Modifier.width(3.dp))
                        Text("Parking available", style = MaterialTheme.typography.labelMedium, color = Green)
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SortPill("Default", uiState.sort == PriceSort.NONE) { viewModel.onSortChange(PriceSort.NONE) }
                SortPill("Price ↑", uiState.sort == PriceSort.ASC) { viewModel.onSortChange(PriceSort.ASC) }
                SortPill("Price ↓", uiState.sort == PriceSort.DESC) { viewModel.onSortChange(PriceSort.DESC) }
            }

            Box(modifier = Modifier.fillMaxSize()) {
                when {
                    uiState.isLoading -> MenuListSkeleton()
                    uiState.error != null -> MenuErrorState(uiState.error ?: "", onRetry = { viewModel.onSortChange(uiState.sort) })
                    uiState.menu.isEmpty() -> MenuEmptyState()
                    else -> {
                        LazyColumn(
                            contentPadding = PaddingValues(20.dp, 0.dp, 20.dp, 24.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            itemsIndexed(uiState.menu, key = { _, item -> item.id }) { index, item ->
                                AnimatedListItem(index = index) {
                                    MenuItemCard(item, onClick = { onItemClick(uiState.restaurantId, item.id) })
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SortPill(label: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(if (selected) Green else AppSurface)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) Color(0xFF0A0A0A) else TextSecondary
        )
    }
}

@Composable
private fun MenuItemCard(item: MenuItem , onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(AppSurface)
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(88.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(AppSurfaceHigh)
        ) {
            SubcomposeAsyncImage(
                model = item.imageUrl,
                contentDescription = item.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                loading = {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Green, strokeWidth = 2.dp, modifier = Modifier.size(20.dp))
                    }
                },
                error = {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.RestaurantMenu, contentDescription = null, tint = TextMuted, modifier = Modifier.size(28.dp))
                    }
                }
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.35f))))
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                item.name,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                item.description,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "₹${item.price.toInt()}",
                style = MaterialTheme.typography.titleMedium,
                color = Green,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun MenuEmptyState() {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.RestaurantMenu, contentDescription = null, modifier = Modifier.size(56.dp), tint = TextMuted)
        Spacer(modifier = Modifier.height(14.dp))
        Text("No menu items available", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
    }
}

@Composable
private fun MenuErrorState(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.WifiOff, contentDescription = null, modifier = Modifier.size(56.dp), tint = Color(0xFFE0623E))
        Spacer(modifier = Modifier.height(12.dp))
        Text(message, style = MaterialTheme.typography.bodyLarge, color = TextPrimary)
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(containerColor = Green, contentColor = Color(0xFF0A0A0A)),
            shape = RoundedCornerShape(12.dp)
        ) { Text("Retry") }
    }
}