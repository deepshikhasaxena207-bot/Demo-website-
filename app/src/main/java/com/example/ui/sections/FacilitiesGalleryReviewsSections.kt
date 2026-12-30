package com.example.ui.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FormatQuote
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.ZoomIn
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.DemoClinicRepository
import com.example.model.FacilityItem
import com.example.model.GalleryItem
import com.example.model.SampleReview
import com.example.ui.components.ClinicPhoto
import com.example.ui.components.DemoPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.AmberStar
import com.example.ui.theme.CardBorder
import com.example.ui.theme.DemoNoticeBg
import com.example.ui.theme.DemoNoticeBorder
import com.example.ui.theme.LightCyan
import com.example.ui.theme.MedicalBlue
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalBlueLight
import com.example.ui.theme.PorcelainBg
import com.example.ui.theme.SoftGreen
import com.example.ui.theme.SoftGreenTint

@Composable
fun FacilitiesSection(
    isWide: Boolean,
    modifier: Modifier = Modifier,
) {
    val facilities = DemoClinicRepository.facilities
    val columns = if (isWide) 3 else 1

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(
                horizontal = if (isWide) 36.dp else 20.dp,
                vertical = 56.dp,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1140.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            SectionHeader(
                eyebrow = "Clinic Facilities",
                title = "Thoughtful Amenities for Every Visitor",
                subtitle = "Designed for cleanliness, accessibility, and a calm clinical experience from arrival to consultation.",
            )
            Spacer(modifier = Modifier.height(32.dp))

            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                facilities.chunked(columns).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        rowItems.forEach { facility ->
                            FacilityCard(
                                facility = facility,
                                modifier = Modifier.weight(1f),
                            )
                        }
                        repeat(columns - rowItems.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FacilityCard(
    facility: FacilityItem,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        color = PorcelainBg,
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, CardBorder),
    ) {
        Column {
            facility.imageRes?.let { img ->
                ClinicPhoto(
                    resId = img,
                    contentDescription = facility.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 10f)
                        .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)),
                )
            }
            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Surface(
                    color = if (facility.imageRes == null) SoftGreenTint else LightCyan,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.size(44.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = facility.icon,
                            contentDescription = null,
                            tint = if (facility.imageRes == null) SoftGreen else MedicalBlue,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = facility.title,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = facility.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
fun GallerySection(
    isWide: Boolean,
    onOpenLightbox: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val items = DemoClinicRepository.galleryItems
    val columns = if (isWide) 3 else 2

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(PorcelainBg)
            .padding(
                horizontal = if (isWide) 36.dp else 20.dp,
                vertical = 56.dp,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1140.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            SectionHeader(
                eyebrow = "Clinic Gallery",
                title = "Explore Our Spaces",
                subtitle = "Tap any photograph to open the full-screen lightbox viewer. Replace sample photos with your clinic’s real photography.",
            )
            Spacer(modifier = Modifier.height(32.dp))

            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                items.chunked(columns).forEachIndexed { rowIndex, rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        rowItems.forEachIndexed { colIndex, galleryItem ->
                            val absoluteIndex = rowIndex * columns + colIndex
                            GalleryTile(
                                item = galleryItem,
                                onClick = { onOpenLightbox(absoluteIndex) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                        repeat(columns - rowItems.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GalleryTile(
    item: GalleryItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag("gallery_tile_${item.id}"),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, CardBorder),
        shadowElevation = 2.dp,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4f / 3f),
        ) {
            ClinicPhoto(
                resId = item.imageRes,
                contentDescription = item.title,
                modifier = Modifier.fillMaxSize(),
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colorStops = arrayOf(
                                0.35f to Color.Transparent,
                                1.0f to MedicalBlueDark.copy(alpha = 0.85f),
                            ),
                        ),
                    ),
            )
            Surface(
                color = Color.White.copy(alpha = 0.86f),
                shape = CircleShape,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(10.dp)
                    .size(34.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Outlined.ZoomIn,
                        contentDescription = "View full screen",
                        tint = MedicalBlueDark,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp),
            ) {
                Text(
                    text = item.category.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF9AF3F7),
                )
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White,
                )
            }
        }
    }
}

@Composable
fun ReviewsSection(
    isWide: Boolean,
    modifier: Modifier = Modifier,
) {
    val reviews = DemoClinicRepository.sampleReviews

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(
                horizontal = if (isWide) 36.dp else 20.dp,
                vertical = 56.dp,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1140.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            SectionHeader(
                eyebrow = "Patient Reviews (Sample)",
                title = "Sample Testimonial Layout",
                subtitle = "Clearly labelled demo cards illustrating how verified patient feedback will appear on your live website.",
            )
            Spacer(modifier = Modifier.height(18.dp))

            // Prominent sample-data transparency notice
            Surface(
                color = DemoNoticeBg,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, DemoNoticeBorder),
                modifier = Modifier.widthIn(max = 760.dp),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 11.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = null,
                        tint = MedicalBlue,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = "Demo Notice: The cards below are sample placeholders — not genuine patient feedback. Replace with verified reviews before publishing.",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = MedicalBlueDark,
                    )
                }
            }

            Spacer(modifier = Modifier.height(26.dp))

            if (isWide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(18.dp),
                ) {
                    reviews.forEach { review ->
                        ReviewCard(
                            review = review,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    reviews.forEach { review ->
                        ReviewCard(
                            review = review,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ReviewCard(
    review: SampleReview,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        color = PorcelainBg,
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, CardBorder),
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                DemoPillBadge(
                    label = "SAMPLE DEMO",
                    containerColor = LightCyan,
                    contentColor = MedicalBlueDark,
                )
                Icon(
                    imageVector = Icons.Outlined.FormatQuote,
                    contentDescription = null,
                    tint = MedicalBlueLight.copy(alpha = 0.45f),
                    modifier = Modifier.size(28.dp),
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                repeat(review.rating) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = null,
                        tint = AmberStar,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = review.text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = review.patientName,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MedicalBlueDark,
            )
            Text(
                text = review.visitTag,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
