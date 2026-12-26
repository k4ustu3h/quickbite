package k4ustu3h.quickbite.ui.theme.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Add: ImageVector
    get() {
        if (_Add != null) {
            return _Add!!
        }
        _Add = ImageVector.Builder(
            name = "Add",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(11f, 13f)
                horizontalLineTo(6f)
                quadToRelative(-0.42f, 0f, -0.71f, -0.29f)
                quadTo(5f, 12.43f, 5f, 12f)
                reflectiveQuadToRelative(0.29f, -0.71f)
                reflectiveQuadTo(6f, 11f)
                horizontalLineToRelative(5f)
                verticalLineTo(6f)
                quadToRelative(0f, -0.43f, 0.29f, -0.71f)
                reflectiveQuadTo(12f, 5f)
                reflectiveQuadToRelative(0.71f, 0.29f)
                reflectiveQuadTo(13f, 6f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                quadToRelative(0.43f, 0f, 0.71f, 0.29f)
                reflectiveQuadTo(19f, 12f)
                reflectiveQuadToRelative(-0.29f, 0.71f)
                reflectiveQuadTo(18f, 13f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                quadToRelative(0f, 0.43f, -0.29f, 0.71f)
                reflectiveQuadTo(12f, 19f)
                reflectiveQuadToRelative(-0.71f, -0.29f)
                quadTo(11f, 18.43f, 11f, 18f)
                close()
            }
        }.build()

        return _Add!!
    }

@Suppress("ObjectPropertyName")
private var _Add: ImageVector? = null
