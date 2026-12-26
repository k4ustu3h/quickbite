package k4ustu3h.quickbite.ui.theme.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Favorites: ImageVector
    get() {
        if (_Favorites != null) {
            return _Favorites!!
        }
        _Favorites = ImageVector.Builder(
            name = "Favorites",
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
                moveToRelative(-0.24f, -13.45f)
                quadToRelative(-0.72f, -1.03f, -1.55f, -1.56f)
                quadToRelative(-0.82f, -0.54f, -2f, -0.54f)
                quadToRelative(-1.5f, 0f, -2.5f, 1f)
                reflectiveQuadToRelative(-1f, 2.5f)
                quadToRelative(0f, 1.3f, 0.93f, 2.76f)
                reflectiveQuadToRelative(2.21f, 2.84f)
                reflectiveQuadToRelative(2.65f, 2.57f)
                reflectiveQuadTo(12f, 18.3f)
                quadToRelative(0.85f, -0.78f, 2.21f, -1.98f)
                reflectiveQuadToRelative(2.65f, -2.57f)
                reflectiveQuadToRelative(2.21f, -2.84f)
                reflectiveQuadToRelative(0.93f, -2.76f)
                quadToRelative(0f, -1.5f, -1f, -2.5f)
                reflectiveQuadToRelative(-2.5f, -1f)
                quadToRelative(-1.17f, 0f, -2f, 0.54f)
                quadToRelative(-0.82f, 0.54f, -1.55f, 1.56f)
                quadToRelative(-0.17f, 0.25f, -0.42f, 0.38f)
                reflectiveQuadToRelative(-0.53f, 0.12f)
                reflectiveQuadToRelative(-0.52f, -0.12f)
                reflectiveQuadToRelative(-0.43f, -0.38f)
            }
        }.build()

        return _Favorites!!
    }

@Suppress("ObjectPropertyName")
private var _Favorites: ImageVector? = null
