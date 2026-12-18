package hr.restaurantdiary.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Zajedničke boje koje će moći koristiti i budući zasloni.
private val RestaurantDiaryColors = lightColorScheme(
    primary = Color(0xFF315B49),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE5EEE6),
    onPrimaryContainer = Color(0xFF315B49),
    background = Color(0xFFF8F5EF),
    onBackground = Color(0xFF242C27),
    surface = Color.White,
    onSurface = Color(0xFF242C27),
    onSurfaceVariant = Color(0xFF58635C),
    outlineVariant = Color(0xFFDFE4DD)
)

@Composable
fun RestaurantDiaryTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RestaurantDiaryColors,
        content = content
    )
}
