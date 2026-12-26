package k4ustu3h.quickbite.ui.theme.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val HomeFilled: ImageVector
    get() {
        if (_HomeFilled != null) {
            return _HomeFilled!!
        }
        _HomeFilled = ImageVector.Builder(
            name = "HomeFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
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
                horizontalLineToRelative(-3f)
                quadToRelative(-0.42f, 0f, -0.71f, -0.29f)
                quadTo(14f, 20.43f, 14f, 20f)
                verticalLineToRelative(-5f)
                quadToRelative(0f, -0.43f, -0.29f, -0.71f)
                reflectiveQuadTo(13f, 14f)
                horizontalLineToRelative(-2f)
                quadToRelative(-0.42f, 0f, -0.71f, 0.29f)
                reflectiveQuadTo(10f, 15f)
                verticalLineToRelative(5f)
                quadToRelative(0f, 0.43f, -0.29f, 0.71f)
                reflectiveQuadTo(9f, 21f)
                horizontalLineTo(6f)
                quadToRelative(-0.82f, 0f, -1.41f, -0.59f)
                reflectiveQuadTo(4f, 19f)
            }
        }.build()

        return _HomeFilled!!
    }

@Suppress("ObjectPropertyName")
private var _HomeFilled: ImageVector? = null
