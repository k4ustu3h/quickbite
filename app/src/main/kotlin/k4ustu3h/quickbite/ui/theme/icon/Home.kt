package k4ustu3h.quickbite.ui.theme.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Home: ImageVector
    get() {
        if (_Home != null) {
            return _Home!!
        }
        _Home = ImageVector.Builder(
            name = "Home",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(6f, 19f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-5f)
                quadToRelative(0f, -0.43f, 0.29f, -0.71f)
                quadToRelative(0.29f, -0.29f, 0.71f, -0.29f)
                horizontalLineToRelative(4f)
                quadToRelative(0.43f, 0f, 0.71f, 0.29f)
                reflectiveQuadTo(15f, 14f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-9f)
                lineToRelative(-6f, -4.5f)
                lineTo(6f, 10f)
                close()
                moveTo(4f, 19f)
                verticalLineToRelative(-9f)
                quadToRelative(0f, -0.48f, 0.21f, -0.9f)
                quadToRelative(0.22f, -0.43f, 0.59f, -0.7f)
                lineToRelative(6f, -4.5f)
                quadToRelative(0.53f, -0.4f, 1.2f, -0.4f)
                reflectiveQuadToRelative(1.2f, 0.4f)
                lineToRelative(6f, 4.5f)
                quadToRelative(0.38f, 0.28f, 0.59f, 0.7f)
                reflectiveQuadToRelative(0.21f, 0.9f)
                verticalLineToRelative(9f)
                quadToRelative(0f, 0.82f, -0.59f, 1.41f)
                reflectiveQuadTo(18f, 21f)
                horizontalLineToRelative(-4f)
                quadToRelative(-0.42f, 0f, -0.71f, -0.29f)
                quadTo(13f, 20.43f, 13f, 20f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(5f)
                quadToRelative(0f, 0.43f, -0.29f, 0.71f)
                reflectiveQuadTo(10f, 21f)
                lineTo(6f, 21f)
                quadToRelative(-0.82f, 0f, -1.41f, -0.59f)
                reflectiveQuadTo(4f, 19f)
                moveToRelative(8f, -6.75f)
            }
        }.build()

        return _Home!!
    }

@Suppress("ObjectPropertyName")
private var _Home: ImageVector? = null
