package k4ustu3h.quickbite.ui.theme.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Cart: ImageVector
    get() {
        if (_Cart != null) {
            return _Cart!!
        }
        _Cart = ImageVector.Builder(
            name = "Cart",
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
                moveTo(6.15f, 6f)
                lineToRelative(2.4f, 5f)
                horizontalLineToRelative(7f)
                lineToRelative(2.75f, -5f)
                close()
                moveTo(5.2f, 4f)
                horizontalLineToRelative(14.75f)
                quadToRelative(0.57f, 0f, 0.88f, 0.51f)
                reflectiveQuadToRelative(0.02f, 1.04f)
                lineToRelative(-3.55f, 6.4f)
                quadToRelative(-0.27f, 0.5f, -0.74f, 0.78f)
                reflectiveQuadToRelative(-1.01f, 0.27f)
                lineTo(8.1f, 13f)
                lineTo(7f, 15f)
                horizontalLineToRelative(11f)
                quadToRelative(0.43f, 0f, 0.71f, 0.29f)
                reflectiveQuadTo(19f, 16f)
                reflectiveQuadToRelative(-0.29f, 0.71f)
                reflectiveQuadTo(18f, 17f)
                lineTo(7f, 17f)
                quadToRelative(-1.13f, 0f, -1.7f, -0.99f)
                quadToRelative(-0.58f, -0.99f, -0.05f, -1.96f)
                lineTo(6.6f, 11.6f)
                lineTo(3f, 4f)
                lineTo(2f, 4f)
                quadToRelative(-0.42f, 0f, -0.71f, -0.29f)
                reflectiveQuadTo(1f, 3f)
                quadToRelative(0f, -0.43f, 0.29f, -0.71f)
                reflectiveQuadTo(2f, 2f)
                horizontalLineToRelative(1.63f)
                quadToRelative(0.27f, 0f, 0.52f, 0.15f)
                reflectiveQuadToRelative(0.38f, 0.42f)
                close()
                moveTo(8.55f, 11f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()

        return _Cart!!
    }

@Suppress("ObjectPropertyName")
private var _Cart: ImageVector? = null
