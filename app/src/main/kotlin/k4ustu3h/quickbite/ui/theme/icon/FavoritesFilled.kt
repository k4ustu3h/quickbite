package k4ustu3h.quickbite.ui.theme.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val FavoritesFilled: ImageVector
    get() {
        if (_FavoritesFilled != null) {
            return _FavoritesFilled!!
        }
        _FavoritesFilled = ImageVector.Builder(
            name = "FavoritesFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(11.29f, 20.2f)
                quadToRelative(-0.36f, -0.13f, -0.64f, -0.4f)
                lineToRelative(-1.72f, -1.57f)
                quadToRelative(-2.65f, -2.43f, -4.79f, -4.82f)
                reflectiveQuadTo(2f, 8.15f)
                quadTo(2f, 5.8f, 3.58f, 4.22f)
                reflectiveQuadTo(7.5f, 2.65f)
                quadToRelative(1.33f, 0f, 2.5f, 0.56f)
                reflectiveQuadToRelative(2f, 1.54f)
                quadToRelative(0.83f, -0.98f, 2f, -1.54f)
                reflectiveQuadToRelative(2.5f, -0.56f)
                quadToRelative(2.35f, 0f, 3.93f, 1.57f)
                reflectiveQuadTo(22f, 8.15f)
                quadToRelative(0f, 2.88f, -2.13f, 5.28f)
                reflectiveQuadToRelative(-4.82f, 4.83f)
                lineToRelative(-1.7f, 1.55f)
                quadToRelative(-0.28f, 0.27f, -0.64f, 0.4f)
                reflectiveQuadToRelative(-0.71f, 0.12f)
                reflectiveQuadToRelative(-0.71f, -0.13f)
            }
        }.build()

        return _FavoritesFilled!!
    }

@Suppress("ObjectPropertyName")
private var _FavoritesFilled: ImageVector? = null
