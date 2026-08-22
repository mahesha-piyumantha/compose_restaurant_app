package com.example.restaurantcompose.ui.restaurant.itemdetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.SubcomposeAsyncImage
import com.example.restaurantcompose.ui.theme.AppBackground
import com.example.restaurantcompose.ui.theme.AppSurfaceHigh
import com.example.restaurantcompose.ui.theme.Green
import com.example.restaurantcompose.ui.theme.TextMuted
import com.example.restaurantcompose.ui.theme.TextPrimary
import com.example.restaurantcompose.ui.theme.TextSecondary

@Composable
fun ItemDetailScreen(
    onBack: () -> Unit,
    onViewCart: () -> Unit,
    viewModel: ItemDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        when {
            uiState.isLoading -> Box(Modifier.fillMaxSize(), Alignment.Center) { CircularProgressIndicator(color = Green) }
            uiState.error != null -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                Text(uiState.error ?: "", color = TextPrimary)
            }
            uiState.item != null -> {
                val item = uiState.item!!
                Column(modifier = Modifier.fillMaxSize()) {

                    Box {
                        SubcomposeAsyncImage(
                            model = item.imageUrl,
                            contentDescription = item.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxWidth().height(280.dp),
                            error = {
                                Box(Modifier.fillMaxSize().background(AppSurfaceHigh), Alignment.Center) {
                                    Icon(Icons.Default.RestaurantMenu, contentDescription = null, tint = TextMuted, modifier = Modifier.size(48.dp))
                                }
                            }
                        )
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier
                                .padding(12.dp)
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color.Black.copy(alpha = 0.4f))
                        ) {
                            Icon(Icons.Default.ArrowBackIosNew, contentDescription = "Back", tint = Color.White, modifier = Modifier.size(18.dp))
                        }
                    }

                    Column(modifier = Modifier.fillMaxWidth().padding(20.dp)) {
                        Text(item.name, style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(uiState.restaurantName, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                        Spacer(modifier = Modifier.height(14.dp))
                        Text("₹${item.price.toInt()}", style = MaterialTheme.typography.headlineMedium, color = Green, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Description", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(item.description, style = MaterialTheme.typography.bodyLarge, color = TextSecondary)
                        Spacer(modifier = Modifier.height(24.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Quantity", style = MaterialTheme.typography.titleMedium, color = TextPrimary, modifier = Modifier.weight(1f))
                            QuantityStepper(
                                quantity = uiState.quantity,
                                onIncrement = viewModel::incrementQuantity,
                                onDecrement = viewModel::decrementQuantity
                            )
                        }
                    }
                }
            }
        }

        Box(modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(20.dp)) {
            if (uiState.addedToCart) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(AppSurfaceHigh)
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Green)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("Added to cart", color = TextPrimary, modifier = Modifier.weight(1f))
                    TextButton(onClick = onViewCart) {
                        Text("View Cart", color = Green, fontWeight = FontWeight.SemiBold)
                    }
                }
            } else if (uiState.item != null) {
                Button(
                    onClick = viewModel::addToCart,
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Green, contentColor = Color(0xFF0A0A0A))
                ) {
                    Text("Add to order · ₹${(uiState.item!!.price * uiState.quantity).toInt()}", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun QuantityStepper(quantity: Int, onIncrement: () -> Unit, onDecrement: () -> Unit) {
    Row(
        modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(AppSurfaceHigh),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onDecrement) {
            Icon(Icons.Default.Remove, contentDescription = "Decrease", tint = TextPrimary)
        }
        Text(
            quantity.toString(),
            style = MaterialTheme.typography.titleMedium,
            color = TextPrimary,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
        IconButton(onClick = onIncrement) {
            Icon(Icons.Default.Add, contentDescription = "Increase", tint = Green)
        }
    }
}