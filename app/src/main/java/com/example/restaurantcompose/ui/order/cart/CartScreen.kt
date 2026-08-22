package com.example.restaurantcompose.ui.order.cart
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.restaurantcompose.data.repository.CartItem
import com.example.restaurantcompose.ui.restaurant.itemdetail.QuantityStepper
import com.example.restaurantcompose.ui.theme.AppBackground
import com.example.restaurantcompose.ui.theme.AppSurface
import com.example.restaurantcompose.ui.theme.AppSurfaceHigh
import com.example.restaurantcompose.ui.theme.Green
import com.example.restaurantcompose.ui.theme.TextMuted
import com.example.restaurantcompose.ui.theme.TextPrimary
import com.example.restaurantcompose.ui.theme.TextSecondary

@Composable
fun CartScreen(
    onBack: () -> Unit,
    onOrderPlaced: () -> Unit,
    viewModel: CartViewModel = hiltViewModel()
) {
    val cartState by viewModel.cartState.collectAsState()
    val isPlacingOrder by viewModel.isPlacingOrder.collectAsState()
    val error by viewModel.error.collectAsState()
    val orderPlaced by viewModel.orderPlaced.collectAsState()

    LaunchedEffect(orderPlaced) {
        if (orderPlaced) onOrderPlaced()
    }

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
                Text("Your order", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
            }

            if (cartState.items.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = null, modifier = Modifier.size(56.dp), tint = TextMuted)
                    Spacer(modifier = Modifier.height(14.dp))
                    Text("Your cart is empty", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Add items from a restaurant's menu", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
            } else {
                Text(
                    cartState.restaurantName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(20.dp, 8.dp, 20.dp, 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(cartState.items, key = { it.itemName }) { item ->
                        CartItemRow(
                            item = item,
                            onIncrement = { viewModel.increment(item.itemName) },
                            onDecrement = { viewModel.decrement(item.itemName) },
                            onRemove = { viewModel.removeItem(item.itemName) }
                        )
                    }
                }

                if (error != null) {
                    Text(error ?: "", color = Color(0xFFE0623E), modifier = Modifier.padding(horizontal = 20.dp))
                    Spacer(modifier = Modifier.height(6.dp))
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(AppSurface)
                        .padding(20.dp)
                ) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Grand total", style = MaterialTheme.typography.titleMedium, color = TextSecondary)
                        Text("₹${cartState.grandTotal.toInt()}", style = MaterialTheme.typography.titleLarge, color = TextPrimary, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = viewModel::placeOrder,
                        enabled = !isPlacingOrder,
                        modifier = Modifier.fillMaxWidth().height(54.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Green, contentColor = Color(0xFF0A0A0A))
                    ) {
                        if (isPlacingOrder) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp, color = Color(0xFF0A0A0A))
                        } else {
                            Text("Proceed", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CartItemRow(item: CartItem, onIncrement: () -> Unit, onDecrement: () -> Unit, onRemove: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(AppSurface)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = item.imageUrl,
            contentDescription = item.itemName,
            modifier = Modifier.size(56.dp).clip(RoundedCornerShape(12.dp)).background(AppSurfaceHigh)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(item.itemName, style = MaterialTheme.typography.titleMedium, color = TextPrimary, maxLines = 1)
            Spacer(modifier = Modifier.height(4.dp))
            Text("₹${item.itemPrice.toInt()} each", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        }
        QuantityStepper(quantity = item.quantity, onIncrement = onIncrement, onDecrement = onDecrement)
        IconButton(onClick = onRemove) {
            Icon(Icons.Default.DeleteOutline, contentDescription = "Remove", tint = Color(0xFFE0623E))
        }
    }
}