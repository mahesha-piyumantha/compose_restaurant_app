package com.example.restaurantcompose.ui.order.confirmation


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
import com.example.restaurantcompose.data.repository.PlacedOrderItem
import com.example.restaurantcompose.ui.theme.AppBackground
import com.example.restaurantcompose.ui.theme.AppSurface
import com.example.restaurantcompose.ui.theme.Green
import com.example.restaurantcompose.ui.theme.TextMuted
import com.example.restaurantcompose.ui.theme.TextPrimary
import com.example.restaurantcompose.ui.theme.TextSecondary

@Composable
fun OrderConfirmationScreen(
    onDone: () -> Unit,
    viewModel: OrderConfirmationViewModel = hiltViewModel()
) {
    val order by viewModel.order.collectAsState()
    val isProcessing by viewModel.isProcessing.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        if (order == null) {
            Column(
                modifier = Modifier.fillMaxSize().padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Default.Cancel, contentDescription = null, modifier = Modifier.size(56.dp), tint = TextMuted)
                Spacer(modifier = Modifier.height(14.dp))
                Text("Order cancelled", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Spacer(modifier = Modifier.height(20.dp))
                Button(
                    onClick = onDone,
                    colors = ButtonDefaults.buttonColors(containerColor = Green, contentColor = Color(0xFF0A0A0A)),
                    shape = RoundedCornerShape(14.dp)
                ) { Text("Back to restaurants") }
            }
            return@Box
        }

        val currentOrder = order!!

        Column(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(56.dp), tint = Green)
                Spacer(modifier = Modifier.height(10.dp))
                Text("Order placed!", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Order #${currentOrder.masterId}", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(20.dp, 4.dp, 20.dp, 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(currentOrder.items, key = { it.orderId }) { item ->
                    OrderLineRow(item = item, onCancel = { viewModel.cancelItem(item.orderId) })
                }
            }

            Column(modifier = Modifier.fillMaxWidth().background(AppSurface).padding(20.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Grand total", style = MaterialTheme.typography.titleMedium, color = TextSecondary)
                    Text("₹${currentOrder.grandTotal.toInt()}", style = MaterialTheme.typography.titleLarge, color = TextPrimary, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(14.dp))
                OutlinedButton(
                    onClick = viewModel::cancelWholeOrder,
                    enabled = !isProcessing,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(14.dp)
                ) { Text("Cancel entire order", color = Color(0xFFE0623E)) }
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = onDone,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Green, contentColor = Color(0xFF0A0A0A))
                ) { Text("Done", fontWeight = FontWeight.Bold) }
            }
        }
    }
}

@Composable
private fun OrderLineRow(item: PlacedOrderItem, onCancel: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(AppSurface)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(item.itemName, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
            Text("${item.quantity} × ₹${item.itemPrice.toInt()}", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        }
        Text("₹${item.totalPrice.toInt()}", style = MaterialTheme.typography.titleMedium, color = Green, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.width(10.dp))
        IconButton(onClick = onCancel) {
            Icon(Icons.Default.Close, contentDescription = "Remove item", tint = TextMuted)
        }
    }
}