package k4ustu3h.quickbite.ui.theme.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Orders: ImageVector
    get() {
        if (_Orders != null) {
            return _Orders!!
        }
        _Orders = ImageVector.Builder(
            name = "Orders",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(4f, 18f)
                lineTo(4f, 7.1f)
                lineTo(2.45f, 3.75f)
                quadToRelative(-0.17f, -0.37f, -0.02f, -0.76f)
                reflectiveQuadToRelative(0.52f, -0.57f)
                reflectiveQuadToRelative(0.76f, -0.03f)
                reflectiveQuadToRelative(0.57f, 0.51f)
                lineTo(6.2f, 7.05f)
                horizontalLineToRelative(11.6f)
                lineToRelative(1.93f, -4.15f)
                quadToRelative(0.18f, -0.38f, 0.56f, -0.52f)
                quadToRelative(0.39f, -0.15f, 0.76f, 0.05f)
                quadToRelative(0.38f, 0.18f, 0.53f, 0.56f)
                quadToRelative(0.15f, 0.39f, -0.03f, 0.76f)
                lineTo(20f, 7.1f)
                lineTo(20f, 18f)
                quadToRelative(0f, 0.82f, -0.59f, 1.41f)
                reflectiveQuadTo(18f, 20f)
                lineTo(6f, 20f)
                quadToRelative(-0.82f, 0f, -1.41f, -0.59f)
                reflectiveQuadTo(4f, 18f)
                moveToRelative(6f, -5f)
                horizontalLineToRelative(4f)
                quadToRelative(0.43f, 0f, 0.71f, -0.29f)
                quadToRelative(0.29f, -0.28f, 0.29f, -0.71f)
                reflectiveQuadToRelative(-0.29f, -0.71f)
                reflectiveQuadTo(14f, 11f)
                horizontalLineToRelative(-4f)
                quadToRelative(-0.42f, 0f, -0.71f, 0.29f)
                reflectiveQuadTo(9f, 12f)
                reflectiveQuadToRelative(0.29f, 0.71f)
                reflectiveQuadToRelative(0.71f, 0.29f)
                moveToRelative(-4f, 5f)
                horizontalLineToRelative(12f)
                lineTo(18f, 9.05f)
                lineTo(6f, 9.05f)
                close()
                moveTo(6f, 18f)
                lineTo(6f, 9.05f)
                close()
            }
        }.build()

        return _Orders!!
    }

@Suppress("ObjectPropertyName")
private var _Orders: ImageVector? = null
