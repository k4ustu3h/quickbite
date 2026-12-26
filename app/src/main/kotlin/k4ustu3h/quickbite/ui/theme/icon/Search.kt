package k4ustu3h.quickbite.ui.theme.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Search: ImageVector
    get() {
        if (_Search != null) {
            return _Search!!
        }
        _Search = ImageVector.Builder(
            name = "Search",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.5f, 16f)
                quadToRelative(-2.72f, 0f, -4.61f, -1.89f)
                quadTo(3f, 12.23f, 3f, 9.5f)
                reflectiveQuadToRelative(1.89f, -4.61f)
                reflectiveQuadTo(9.5f, 3f)
                reflectiveQuadToRelative(4.61f, 1.89f)
                reflectiveQuadTo(16f, 9.5f)
                quadToRelative(0f, 1.1f, -0.35f, 2.07f)
                reflectiveQuadToRelative(-0.95f, 1.73f)
                lineToRelative(5.6f, 5.6f)
                quadToRelative(0.28f, 0.28f, 0.28f, 0.7f)
                reflectiveQuadToRelative(-0.28f, 0.7f)
                quadToRelative(-0.27f, 0.27f, -0.7f, 0.27f)
                reflectiveQuadToRelative(-0.7f, -0.27f)
                lineToRelative(-5.6f, -5.6f)
                quadToRelative(-0.75f, 0.6f, -1.72f, 0.95f)
                reflectiveQuadTo(9.5f, 16f)
                moveToRelative(0f, -2f)
                quadToRelative(1.88f, 0f, 3.19f, -1.31f)
                reflectiveQuadTo(14f, 9.5f)
                reflectiveQuadToRelative(-1.31f, -3.19f)
                reflectiveQuadTo(9.5f, 5f)
                reflectiveQuadTo(6.31f, 6.31f)
                reflectiveQuadTo(5f, 9.5f)
                reflectiveQuadToRelative(1.31f, 3.19f)
                reflectiveQuadTo(9.5f, 14f)
            }
        }.build()

        return _Search!!
    }

@Suppress("ObjectPropertyName")
private var _Search: ImageVector? = null
