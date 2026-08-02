package com.example.restaurantcompose.ui.auth.restaurant.detail

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.example.restaurantcompose.ui.theme.AppSurface
import com.example.restaurantcompose.ui.theme.AppSurfaceHigh
import kotlin.collections.listOf

@Composable
private fun shimmerBrush(): Brush {
    val transition = rememberInfiniteTransition(label = "menuShimmer")
    val translate by transition.animateFloat(
        initialValue = -400f,
        targetValue = 400f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1100, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "menuShimmerTranslate"
    )
    return Brush.linearGradient(
        colors = listOf(AppSurfaceHigh.copy(alpha = 0.6f), AppSurfaceHigh.copy(alpha = 0.95f), AppSurfaceHigh.copy(alpha = 0.6f)),
        start = Offset(translate, 0f),
        end = Offset(translate + 300f, 300f)
    )
}

@Composable
private fun ShimmerBlock(modifier: Modifier = Modifier, shape: RoundedCornerShape = RoundedCornerShape(8.dp)) {
    Box(modifier = modifier.clip(shape).background(shimmerBrush()))
}

@Composable
private fun MenuItemCardSkeleton() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(AppSurface)
            .padding(12.dp)
    ) {
        ShimmerBlock(modifier = Modifier.size(88.dp), shape = RoundedCornerShape(14.dp))
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f).padding(vertical = 4.dp)) {
            ShimmerBlock(modifier = Modifier.fillMaxWidth(0.55f).height(16.dp))
            Spacer(modifier = Modifier.height(8.dp))
            ShimmerBlock(modifier = Modifier.fillMaxWidth().height(12.dp))
            Spacer(modifier = Modifier.height(4.dp))
            ShimmerBlock(modifier = Modifier.fillMaxWidth(0.7f).height(12.dp))
            Spacer(modifier = Modifier.height(10.dp))
            ShimmerBlock(modifier = Modifier.fillMaxWidth(0.25f).height(16.dp))
        }
    }
}

@Composable
fun MenuListSkeleton() {
    LazyColumn(
        contentPadding = PaddingValues(20.dp, 12.dp, 20.dp, 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(6) { MenuItemCardSkeleton() }
    }
}