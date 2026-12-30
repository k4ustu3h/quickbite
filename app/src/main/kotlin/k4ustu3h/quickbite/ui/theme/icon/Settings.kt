package k4ustu3h.quickbite.ui.theme.icon

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val Settings: ImageVector
    get() {
        if (_Settings != null) {
            return _Settings!!
        }
        _Settings = ImageVector.Builder(
            name = "Settings",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.83f, 22f)
                quadToRelative(-0.68f, 0f, -1.16f, -0.45f)
                reflectiveQuadToRelative(-0.59f, -1.1f)
                lineToRelative(-0.23f, -1.65f)
                quadToRelative(-0.32f, -0.13f, -0.61f, -0.3f)
                reflectiveQuadToRelative(-0.56f, -0.37f)
                lineToRelative(-1.55f, 0.64f)
                quadToRelative(-0.63f, 0.28f, -1.25f, 0.06f)
                reflectiveQuadToRelative(-0.98f, -0.81f)
                lineToRelative(-1.17f, -2.04f)
                quadToRelative(-0.35f, -0.57f, -0.2f, -1.22f)
                reflectiveQuadToRelative(0.67f, -1.08f)
                lineToRelative(1.33f, -1f)
                quadToRelative(-0.03f, -0.18f, -0.03f, -0.34f)
                verticalLineToRelative(-0.68f)
                quadToRelative(0f, -0.16f, 0.03f, -0.34f)
                lineToRelative(-1.33f, -1f)
                quadToRelative(-0.52f, -0.42f, -0.67f, -1.07f)
                reflectiveQuadToRelative(0.2f, -1.23f)
                lineTo(3.9f, 5.97f)
                quadToRelative(0.35f, -0.57f, 0.98f, -0.79f)
                reflectiveQuadToRelative(1.25f, 0.04f)
                lineToRelative(1.55f, 0.66f)
                quadToRelative(0.27f, -0.2f, 0.57f, -0.38f)
                reflectiveQuadToRelative(0.6f, -0.3f)
                lineToRelative(0.23f, -1.65f)
                quadToRelative(0.1f, -0.65f, 0.59f, -1.1f)
                reflectiveQuadTo(10.83f, 2f)
                horizontalLineToRelative(2.35f)
                quadToRelative(0.68f, 0f, 1.16f, 0.45f)
                reflectiveQuadToRelative(0.59f, 1.1f)
                lineToRelative(0.22f, 1.65f)
                quadToRelative(0.33f, 0.13f, 0.61f, 0.3f)
                reflectiveQuadToRelative(0.56f, 0.38f)
                lineToRelative(1.55f, -0.65f)
                quadToRelative(0.63f, -0.27f, 1.25f, -0.05f)
                reflectiveQuadToRelative(0.98f, 0.8f)
                lineToRelative(1.18f, 2.05f)
                quadToRelative(0.35f, 0.58f, 0.2f, 1.23f)
                reflectiveQuadToRelative(-0.68f, 1.07f)
                lineToRelative(-1.32f, 1f)
                quadToRelative(0.02f, 0.18f, 0.02f, 0.34f)
                reflectiveQuadToRelative(0f, 0.34f)
                reflectiveQuadToRelative(0f, 0.34f)
                reflectiveQuadToRelative(-0.05f, 0.34f)
                lineToRelative(1.32f, 1f)
                quadToRelative(0.52f, 0.43f, 0.68f, 1.08f)
                reflectiveQuadToRelative(-0.2f, 1.22f)
                lineToRelative(-1.2f, 2.05f)
                quadToRelative(-0.35f, 0.58f, -0.98f, 0.8f)
                reflectiveQuadToRelative(-1.25f, -0.05f)
                lineToRelative(-1.5f, -0.65f)
                quadToRelative(-0.27f, 0.2f, -0.57f, 0.38f)
                reflectiveQuadToRelative(-0.6f, 0.3f)
                lineToRelative(-0.22f, 1.65f)
                quadToRelative(-0.1f, 0.65f, -0.59f, 1.1f)
                reflectiveQuadToRelative(-1.16f, 0.43f)
                close()
                moveTo(11f, 20f)
                horizontalLineToRelative(1.98f)
                lineToRelative(0.35f, -2.65f)
                quadToRelative(0.78f, -0.2f, 1.44f, -0.59f)
                reflectiveQuadToRelative(1.21f, -0.94f)
                lineToRelative(2.47f, 1.03f)
                lineToRelative(0.98f, -1.7f)
                lineToRelative(-2.15f, -1.63f)
                quadToRelative(0.13f, -0.35f, 0.17f, -0.74f)
                reflectiveQuadToRelative(0.05f, -0.78f)
                reflectiveQuadToRelative(-0.05f, -0.79f)
                quadToRelative(-0.05f, -0.39f, -0.17f, -0.74f)
                lineToRelative(2.15f, -1.63f)
                lineToRelative(-0.98f, -1.7f)
                lineToRelative(-2.47f, 1.06f)
                quadToRelative(-0.55f, -0.57f, -1.21f, -0.96f)
                reflectiveQuadToRelative(-1.44f, -0.59f)
                lineTo(13f, 4f)
                horizontalLineToRelative(-1.97f)
                lineToRelative(-0.35f, 2.65f)
                quadToRelative(-0.78f, 0.2f, -1.44f, 0.59f)
                reflectiveQuadToRelative(-1.21f, 0.93f)
                lineTo(5.55f, 7.15f)
                lineToRelative(-0.97f, 1.7f)
                lineToRelative(2.15f, 1.6f)
                quadToRelative(-0.13f, 0.38f, -0.18f, 0.75f)
                reflectiveQuadToRelative(-0.05f, 0.8f)
                quadToRelative(0f, 0.4f, 0.05f, 0.77f)
                reflectiveQuadToRelative(0.17f, 0.75f)
                lineToRelative(-2.14f, 1.63f)
                lineToRelative(0.98f, 1.7f)
                lineToRelative(2.47f, -1.05f)
                quadToRelative(0.55f, 0.58f, 1.21f, 0.96f)
                reflectiveQuadToRelative(1.44f, 0.59f)
                close()
                moveTo(12.05f, 15.5f)
                quadToRelative(1.45f, 0f, 2.47f, -1.03f)
                reflectiveQuadTo(15.55f, 12f)
                reflectiveQuadToRelative(-1.02f, -2.48f)
                reflectiveQuadToRelative(-2.48f, -1.02f)
                quadToRelative(-1.47f, 0f, -2.49f, 1.02f)
                reflectiveQuadTo(8.55f, 12f)
                reflectiveQuadToRelative(1.01f, 2.47f)
                reflectiveQuadToRelative(2.49f, 1.03f)
                moveTo(12f, 12f)
            }
        }.build()

        return _Settings!!
    }

@Suppress("ObjectPropertyName")
private var _Settings: ImageVector? = null
