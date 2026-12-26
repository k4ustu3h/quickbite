package k4ustu3h.quickbite.ui.theme.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val ArrowBack: ImageVector
    get() {
        if (_ArrowBack != null) {
            return _ArrowBack!!
        }
        _ArrowBack = ImageVector.Builder(
            name = "ArrowBack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveToRelative(7.83f, 13f)
                lineToRelative(4.9f, 4.9f)
                quadToRelative(0.3f, 0.3f, 0.29f, 0.7f)
                reflectiveQuadToRelative(-0.32f, 0.7f)
                quadToRelative(-0.3f, 0.27f, -0.7f, 0.29f)
                reflectiveQuadToRelative(-0.7f, -0.29f)
                lineToRelative(-6.6f, -6.6f)
                quadToRelative(-0.15f, -0.15f, -0.21f, -0.32f)
                reflectiveQuadTo(4.43f, 12f)
                reflectiveQuadToRelative(0.06f, -0.38f)
                reflectiveQuadToRelative(0.21f, -0.32f)
                lineToRelative(6.6f, -6.6f)
                quadToRelative(0.28f, -0.28f, 0.69f, -0.28f)
                reflectiveQuadToRelative(0.71f, 0.28f)
                quadToRelative(0.3f, 0.3f, 0.3f, 0.71f)
                reflectiveQuadToRelative(-0.3f, 0.72f)
                lineTo(7.83f, 11f)
                horizontalLineTo(19f)
                quadToRelative(0.43f, 0f, 0.71f, 0.29f)
                reflectiveQuadTo(20f, 12f)
                reflectiveQuadToRelative(-0.29f, 0.71f)
                reflectiveQuadTo(19f, 13f)
                close()
            }
        }.build()

        return _ArrowBack!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBack: ImageVector? = null
