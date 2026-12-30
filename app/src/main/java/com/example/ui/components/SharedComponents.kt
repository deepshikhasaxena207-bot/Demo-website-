package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.GlassWhiteBorder
import com.example.ui.theme.GlassWhiteFill
import com.example.ui.theme.LightCyanTint
import com.example.ui.theme.MedicalBlue
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalBlueLight
import com.example.ui.theme.SoftGreenBright

/**
 * Custom crisp geometric clinic logo mark matching the adaptive launcher icon.
 */
@Composable
fun ClinicLogoMark(
    modifier: Modifier = Modifier,
    size: Dp = 38.dp,
    inverted: Boolean = false,
) {
    val bgColor = if (inverted) Color.White.copy(alpha = 0.14f) else MedicalBlue
    val crossColor = Color.White
    val pulseColor = if (inverted) Color(0xFF5CE1E6) else Color(0xFF5CE1E6)
    val leafColor = SoftGreenBright

    Box(
        modifier = modifier
            .size(size)
            .background(
                brush = if (inverted) {
                    Brush.linearGradient(listOf(bgColor, bgColor))
                } else {
                    Brush.linearGradient(listOf(MedicalBlue, MedicalBlueDark))
                },
                shape = RoundedCornerShape(size * 0.28f),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.size(size * 0.68f)) {
            val w = this.size.width
            val h = this.size.height
            val arm = w * 0.34f
            val r = CornerRadius(w * 0.08f, w * 0.08f)

            // Vertical bar of medical cross
            drawRoundRect(
                color = crossColor,
                topLeft = Offset((w - arm) / 2f, 0f),
                size = Size(arm, h),
                cornerRadius = r,
            )
            // Horizontal bar of medical cross
            drawRoundRect(
                color = crossColor,
                topLeft = Offset(0f, (h - arm) / 2f),
                size = Size(w, arm),
                cornerRadius = r,
            )
            // Subtle heartbeat pulse line
            val pulse = Path().apply {
                moveTo(0f, h * 0.50f)
                lineTo(w * 0.28f, h * 0.50f)
                lineTo(w * 0.39f, h * 0.30f)
                lineTo(w * 0.51f, h * 0.72f)
                lineTo(w * 0.62f, h * 0.42f)
                lineTo(w * 0.70f, h * 0.50f)
                lineTo(w, h * 0.50f)
            }
            drawPath(
                path = pulse,
                color = MedicalBlueDark,
                style = Stroke(width = w * 0.12f, cap = StrokeCap.Round, join = StrokeJoin.Round),
            )
            drawPath(
                path = pulse,
                color = pulseColor,
                style = Stroke(width = w * 0.07f, cap = StrokeCap.Round, join = StrokeJoin.Round),
            )
            // Vitality leaf accent dot at top-right
            drawCircle(
                color = leafColor,
                radius = w * 0.10f,
                center = Offset(w * 0.80f, h * 0.19f),
            )
        }
    }
}

/**
 * AsyncImage wrapper for bundled medical photographs with LocalInspectionMode preview support.
 */
@Composable
fun ClinicPhoto(
    @DrawableRes resId: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(resId)
    } else {
        null
    }
    AsyncImage(
        model = resId,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = contentScale,
        modifier = modifier,
    )
}

/**
 * Consistent editorial section header with cyan eyebrow pill, bold title, and soft subtitle.
 */
@Composable
fun SectionHeader(
    eyebrow: String,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    centered: Boolean = true,
) {
    val align = if (centered) Alignment.CenterHorizontally else Alignment.Start
    val textAlign = if (centered) TextAlign.Center else TextAlign.Start

    Column(
        modifier = modifier
            .fillMaxWidth()
            .widthIn(max = 760.dp),
        horizontalAlignment = align,
    ) {
        Surface(
            color = LightCyanTint,
            shape = CircleShape,
            border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.28f)),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .background(MedicalBlueLight, CircleShape),
                )
                Text(
                    text = eyebrow.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MedicalBlue,
                )
            }
        }
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = textAlign,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = textAlign,
            modifier = Modifier.widthIn(max = 620.dp),
        )
        Spacer(modifier = Modifier.height(14.dp))
        Box(
            modifier = Modifier
                .width(52.dp)
                .height(3.dp)
                .background(
                    brush = Brush.horizontalGradient(listOf(MedicalBlue, CyanAccent, SoftGreenBright)),
                    shape = CircleShape,
                ),
        )
    }
}

/**
 * Glassmorphic translucent surface for hero highlights and full-screen enquiry popup.
 */
@Composable
fun GlassPanel(
    modifier: Modifier = Modifier,
    containerColor: Color = GlassWhiteFill,
    borderColor: Color = GlassWhiteBorder,
    shape: RoundedCornerShape = RoundedCornerShape(22.dp),
    content: @Composable () -> Unit,
) {
    Surface(
        modifier = modifier,
        color = containerColor,
        shape = shape,
        border = BorderStroke(1.dp, borderColor),
    ) {
        content()
    }
}

/**
 * Small trust/placeholder pill used across demo sections.
 */
@Composable
fun DemoPillBadge(
    label: String,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MedicalBlueDark,
) {
    Surface(
        modifier = modifier,
        color = containerColor,
        shape = CircleShape,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = contentColor,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
        )
    }
}
