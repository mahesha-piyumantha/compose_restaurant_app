package com.example.restaurantcompose.ui.restaurant.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.LocalPizza
import androidx.compose.material.icons.filled.LunchDining
import androidx.compose.material.icons.filled.OutdoorGrill
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RiceBowl
import androidx.compose.material.icons.filled.SetMeal
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.restaurantcompose.ui.theme.stampColors

private fun iconForCuisine(type: String): ImageVector {
    val t = type.lowercase()
    return when {
        "biryani" in t || "rice" in t -> Icons.Default.RiceBowl
        "pizza" in t || "italian" in t -> Icons.Default.LocalPizza
        "cafe" in t || "coffee" in t -> Icons.Default.Coffee
        "bar" in t || "pub" in t -> Icons.Default.LocalBar
        "bakery" in t || "dessert" in t || "sweet" in t -> Icons.Default.Cake
        "seafood" in t || "fish" in t -> Icons.Default.SetMeal
        "grill" in t || "bbq" in t || "kebab" in t -> Icons.Default.OutdoorGrill
        "vegan" in t || "vegetarian" in t -> Icons.Default.Eco
        "fast food" in t || "burger" in t -> Icons.Default.LunchDining
        else -> Icons.Default.Restaurant
    }
}

private fun colorForCuisine(type: String): Color {
    val index = type.hashCode().let { if (it < 0) -it else it } % stampColors.size
    return stampColors[index]
}

@Composable
fun CuisineStamp(cuisineType: String, size: Dp = 52.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(RoundedCornerShape(12.dp))
            .background(colorForCuisine(cuisineType).copy(alpha = 0.18f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = iconForCuisine(cuisineType),
            contentDescription = cuisineType,
            tint = colorForCuisine(cuisineType),
            modifier = Modifier.size(size * 0.48f)
        )
    }
}

@Preview
@Composable
fun CuisineStampPreview() {
    CuisineStamp("Pizza")
}