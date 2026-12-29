package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mosque
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.ViewAgenda
import androidx.compose.material.icons.rounded.Workspaces
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.model.GameType
import com.example.ui.theme.LoacThemeTokens
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AsyncDrawableBanner(
    drawableRes: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(drawableRes)
    } else {
        null
    }
    AsyncImage(
        model = drawableRes,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        modifier = modifier
    )
}

fun subjectIcon(iconKey: String): ImageVector = when (iconKey) {
    "math" -> Icons.Rounded.Calculate
    "physics" -> Icons.Rounded.Science
    "svt" -> Icons.Rounded.Biotech
    "arabic" -> Icons.Rounded.MenuBook
    "french" -> Icons.Rounded.Translate
    "social" -> Icons.Rounded.Public
    "islamic" -> Icons.Rounded.Mosque
    else -> Icons.Rounded.MenuBook
}

fun gameTypeIcon(gameType: GameType): ImageVector = when (gameType) {
    GameType.QUIZ_SPEED -> Icons.Rounded.Timer
    GameType.MATCHING -> Icons.Rounded.Extension
    GameType.FLASHCARDS -> Icons.Rounded.Style
    GameType.BLANK_ORDER -> Icons.Rounded.ViewAgenda
}

fun badgeIcon(iconKey: String): ImageVector = when (iconKey) {
    "book" -> Icons.Rounded.MenuBook
    "game" -> Icons.Rounded.SportsEsports
    "star" -> Icons.Rounded.Star
    "flame" -> Icons.Rounded.LocalFireDepartment
    "bolt" -> Icons.Rounded.Bolt
    "trophy" -> Icons.Rounded.EmojiEvents
    else -> Icons.Rounded.AutoAwesome
}

@Composable
fun StarRatingRow(
    stars: Int,
    starSize: Dp = 18.dp,
    modifier: Modifier = Modifier
) {
    val starGold = LoacThemeTokens.colors.starGold
    val outlineColor = MaterialTheme.colorScheme.outlineVariant
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(3) { index ->
            val filled = index < stars
            Icon(
                imageVector = if (filled) Icons.Rounded.Star else Icons.Outlined.StarOutline,
                contentDescription = if (filled) "نجمة مكتسبة" else "نجمة غير مكتسبة",
                tint = if (filled) starGold else outlineColor,
                modifier = Modifier.size(starSize)
            )
        }
    }
}

@Composable
fun StatPill(
    icon: ImageVector,
    label: String,
    tint: Color,
    containerColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = containerColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(16.dp)
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = tint,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun MoroccanZelligePattern(
    tint: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val radius = size.minDimension * 0.24f
        val centers = listOf(
            Offset(size.width * 0.14f, size.height * 0.22f),
            Offset(size.width * 0.88f, size.height * 0.78f)
        )
        centers.forEach { center ->
            // Draw subtle 8-point Moroccan star geometry
            val path = Path()
            val outer = radius
            val inner = radius * 0.56f
            val points = 16
            for (i in 0 until points) {
                val angle = Math.toRadians((i * 360.0 / points) - 90.0)
                val r = if (i % 2 == 0) outer else inner
                val x = center.x + (r * cos(angle)).toFloat()
                val y = center.y + (r * sin(angle)).toFloat()
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            path.close()
            drawPath(path = path, color = tint, style = Stroke(width = 2f))
            drawCircle(color = tint, radius = inner * 0.55f, center = center, style = Stroke(width = 1.5f))
        }
    }
}

@Composable
fun DirectionalText(
    text: String,
    isLtr: Boolean,
    content: @Composable (String) -> Unit
) {
    CompositionLocalProvider(
        LocalLayoutDirection provides if (isLtr) LayoutDirection.Ltr else LayoutDirection.Rtl
    ) {
        content(text)
    }
}

@Composable
fun SubjectIconCircle(
    iconKey: String,
    accentColor: Color,
    size: Dp = 48.dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(accentColor.copy(alpha = 0.14f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = subjectIcon(iconKey),
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(size * 0.52f)
        )
    }
}

@Composable
fun GameIconBadge(
    gameType: GameType,
    accentColor: Color,
    size: Dp = 46.dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(14.dp))
            .background(accentColor.copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = gameTypeIcon(gameType),
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(size * 0.54f)
        )
    }
}

@Composable
fun PillCounter(
    count: String,
    backgroundColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = backgroundColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Rounded.Workspaces,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(13.dp)
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = count,
                style = MaterialTheme.typography.labelSmall,
                color = contentColor,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
