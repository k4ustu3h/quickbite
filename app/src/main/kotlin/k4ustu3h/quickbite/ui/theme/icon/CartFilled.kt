package k4ustu3h.quickbite.ui.theme.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val CartFilled: ImageVector
    get() {
        if (_CartFilled != null) {
            return _CartFilled!!
        }
        _CartFilled = ImageVector.Builder(
            name = "CartFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(5.59f, 21.41f)
                quadTo(5f, 20.83f, 5f, 20f)
                reflectiveQuadToRelative(0.59f, -1.41f)
                reflectiveQuadTo(7f, 18f)
                quadToRelative(0.83f, 0f, 1.41f, 0.59f)
                quadTo(9f, 19.18f, 9f, 20f)
                reflectiveQuadToRelative(-0.59f, 1.41f)
                quadTo(7.83f, 22f, 7f, 22f)
                reflectiveQuadToRelative(-1.41f, -0.59f)
                moveToRelative(10f, 0f)
                quadTo(15f, 20.83f, 15f, 20f)
                reflectiveQuadToRelative(0.59f, -1.41f)
                reflectiveQuadTo(17f, 18f)
                reflectiveQuadToRelative(1.41f, 0.59f)
                quadToRelative(0.59f, 0.59f, 0.59f, 1.41f)
                reflectiveQuadToRelative(-0.59f, 1.41f)
                reflectiveQuadTo(17f, 22f)
                reflectiveQuadToRelative(-1.41f, -0.59f)
                moveTo(5.2f, 4f)
                horizontalLineToRelative(14.75f)
                quadToRelative(0.57f, 0f, 0.88f, 0.51f)
                reflectiveQuadToRelative(0.02f, 1.04f)
                lineToRelative(-3.55f, 6.4f)
                quadToRelative(-0.27f, 0.5f, -0.74f, 0.78f)
                reflectiveQuadToRelative(-1.01f, 0.27f)
                horizontalLineTo(8.1f)
                lineTo(7f, 15f)
                horizontalLineToRelative(11f)
                quadToRelative(0.43f, 0f, 0.71f, 0.29f)
                reflectiveQuadTo(19f, 16f)
                reflectiveQuadToRelative(-0.29f, 0.71f)
                reflectiveQuadTo(18f, 17f)
                horizontalLineTo(7f)
                quadToRelative(-1.13f, 0f, -1.7f, -0.99f)
                quadToRelative(-0.58f, -0.99f, -0.05f, -1.96f)
                lineTo(6.6f, 11.6f)
                lineTo(3f, 4f)
                horizontalLineTo(2f)
                quadToRelative(-0.42f, 0f, -0.71f, -0.29f)
                reflectiveQuadTo(1f, 3f)
                quadToRelative(0f, -0.43f, 0.29f, -0.71f)
                reflectiveQuadTo(2f, 2f)
                horizontalLineToRelative(1.63f)
                quadToRelative(0.27f, 0f, 0.52f, 0.15f)
                reflectiveQuadToRelative(0.38f, 0.42f)
                close()
            }
        }.build()

        return _CartFilled!!
    }

@Suppress("ObjectPropertyName")
private var _CartFilled: ImageVector? = null
