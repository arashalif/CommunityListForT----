package arash.aghelifar.tandem.community.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val TandemLightColorScheme = lightColorScheme(
    primary = Color(0xFF75D6CD),
    onPrimary = Color.White,
    primaryContainer = Color(0xFF75D6CD),
    onPrimaryContainer = Color.White,
    secondary = Color(0xFFFFB154),
    secondaryContainer = Color(0xFFE9E4DE),
    onSecondaryContainer = Color(0xFF44413F),
    background = Color(0xFFF3F0ED),
    onBackground = Color(0xFF44413F),
    surface = Color.White,
    onSurface = Color(0xFF44413F),
    onSurfaceVariant = Color(0xFF817C78),
    outline = Color(0xFFE2DED9)
)

@Composable
fun TandemCommunityTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = TandemLightColorScheme,
        typography = Typography,
        content = content
    )
}
