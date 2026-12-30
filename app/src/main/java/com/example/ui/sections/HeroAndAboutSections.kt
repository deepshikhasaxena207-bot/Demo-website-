package com.example.ui.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.MedicalInformation
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ClinicProfile
import com.example.model.DemoClinicRepository
import com.example.ui.components.ClinicPhoto
import com.example.ui.components.GlassPanel
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CardBorder
import com.example.ui.theme.CormorantGaramond
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.DemoNoticeBg
import com.example.ui.theme.DemoNoticeBorder
import com.example.ui.theme.GlassCyanTint
import com.example.ui.theme.HeroScrimEnd
import com.example.ui.theme.HeroScrimStart
import com.example.ui.theme.LightCyanTint
import com.example.ui.theme.MedicalBlue
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalBlueLight
import com.example.ui.theme.SoftGreen
import com.example.ui.theme.SoftGreenBright
import com.example.ui.theme.SoftGreenTint

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HeroSection(
    profile: ClinicProfile,
    isWide: Boolean,
    onExploreClinic: () -> Unit,
    onMeetDoctors: () -> Unit,
    onContactUs: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = if (isWide) 600.dp else 640.dp),
    ) {
        // Full-bleed luxury clinic reception photograph
        ClinicPhoto(
            resId = R.drawable.img_hero_clinic_1798614352718,
            contentDescription = "Modern medical clinic reception lobby",
            modifier = Modifier
                .matchParentSize(),
        )

        // Rich medical sapphire gradient overlay for effortless contrast & elegance
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    brush = Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to HeroScrimStart,
                            0.55f to HeroScrimEnd,
                            1.0f to MedicalBlueDark.copy(alpha = 0.94f),
                        ),
                    ),
                ),
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 1140.dp)
                .align(Alignment.Center)
                .padding(
                    start = if (isWide) 36.dp else 20.dp,
                    end = if (isWide) 36.dp else 20.dp,
                    top = 116.dp,
                    bottom = 44.dp,
                ),
            horizontalAlignment = Alignment.Start,
        ) {
            // Subtle demo transparency badge
            GlassPanel(
                containerColor = GlassCyanTint,
                borderColor = Color(0xFF5CE1E6).copy(alpha = 0.45f),
                shape = CircleShape,
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(SoftGreenBright, CircleShape),
                    )
                    Text(
                        text = "${profile.clinicName} • ${profile.brandTagline}",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = stringResource(R.string.hero_heading),
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = if (isWide) 52.sp else 38.sp,
                    lineHeight = if (isWide) 58.sp else 44.sp,
                ),
                color = Color.White,
                modifier = Modifier.widthIn(max = 680.dp),
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(R.string.hero_subtitle),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Normal,
                    fontSize = if (isWide) 19.sp else 16.sp,
                    lineHeight = if (isWide) 28.sp else 24.sp,
                ),
                color = Color.White.copy(alpha = 0.90f),
                modifier = Modifier.widthIn(max = 580.dp),
            )

            Spacer(modifier = Modifier.height(28.dp))

            // 3 Required Hero CTAs
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Button(
                    onClick = onExploreClinic,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = MedicalBlueDark,
                    ),
                    shape = CircleShape,
                    contentPadding = PaddingValues(horizontal = 22.dp, vertical = 14.dp),
                    modifier = Modifier
                        .heightIn(min = 52.dp)
                        .testTag("hero_explore_clinic_button"),
                ) {
                    Text(
                        text = stringResource(R.string.cta_explore_clinic),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                }

                Button(
                    onClick = onMeetDoctors,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MedicalBlueLight,
                        contentColor = Color.White,
                    ),
                    shape = CircleShape,
                    contentPadding = PaddingValues(horizontal = 22.dp, vertical = 14.dp),
                    modifier = Modifier
                        .heightIn(min = 52.dp)
                        .testTag("hero_meet_doctors_button"),
                ) {
                    Text(
                        text = stringResource(R.string.cta_meet_doctors),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    )
                }

                OutlinedButton(
                    onClick = onContactUs,
                    border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.72f)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White.copy(alpha = 0.12f),
                        contentColor = Color.White,
                    ),
                    shape = CircleShape,
                    contentPadding = PaddingValues(horizontal = 22.dp, vertical = 14.dp),
                    modifier = Modifier
                        .heightIn(min = 52.dp)
                        .testTag("hero_contact_us_button"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Phone,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.cta_contact_us),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 3 Glassmorphic Highlight Strips
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                DemoClinicRepository.heroHighlights.forEachIndexed { index, highlight ->
                    val icon = when (index) {
                        0 -> Icons.Outlined.Verified
                        1 -> Icons.Outlined.Shield
                        else -> Icons.Outlined.MedicalInformation
                    }
                    GlassPanel(
                        shape = RoundedCornerShape(16.dp),
                        containerColor = Color.White.copy(alpha = 0.14f),
                        borderColor = Color.White.copy(alpha = 0.28f),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = if (index == 1) SoftGreenBright else Color(0xFF7CE8EF),
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = highlight,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DemoDisclaimerStrip(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        color = DemoNoticeBg,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, DemoNoticeBorder),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(
                imageVector = Icons.Outlined.MedicalInformation,
                contentDescription = null,
                tint = MedicalBlue,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = stringResource(R.string.demo_disclaimer_banner),
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                color = MedicalBlueDark,
            )
        }
    }
}

@Composable
fun AboutSection(
    profile: ClinicProfile,
    isWide: Boolean,
    modifier: Modifier = Modifier,
) {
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
                eyebrow = "About Our Clinic",
                title = "Compassionate Care in a Calm, Modern Setting",
                subtitle = "Designed to introduce patients to your clinic’s story, medical ethics, and commitment to accessible, transparent healthcare.",
            )

            Spacer(modifier = Modifier.height(34.dp))

            if (isWide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(28.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    AboutVisualCard(profile = profile, modifier = Modifier.weight(1f))
                    AboutNarrativeColumn(profile = profile, modifier = Modifier.weight(1.1f))
                }
            } else {
                AboutVisualCard(profile = profile, modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(24.dp))
                AboutNarrativeColumn(profile = profile, modifier = Modifier.fillMaxWidth())
            }

            Spacer(modifier = Modifier.height(28.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                DemoClinicRepository.clinicStats.forEach { (value, label) ->
                    Surface(
                        color = LightCyanTint,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.25f)),
                        modifier = Modifier.weight(1f),
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                text = value,
                                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = MedicalBlueDark,
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AboutVisualCard(
    profile: ClinicProfile,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier) {
        ClinicPhoto(
            resId = R.drawable.img_doctor_consultation_1798614353755,
            contentDescription = "Doctor warmly consulting a patient in a bright modern room",
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4f / 3f)
                .clip(RoundedCornerShape(26.dp)),
        )
        // Floating editorial establishment pill
        Surface(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp),
            color = Color.White.copy(alpha = 0.96f),
            shape = RoundedCornerShape(18.dp),
            shadowElevation = 6.dp,
            border = BorderStroke(1.dp, CardBorder),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(SoftGreenTint, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CheckCircle,
                        contentDescription = null,
                        tint = SoftGreen,
                        modifier = Modifier.size(22.dp),
                    )
                }
                Column {
                    Text(
                        text = "Established",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = profile.establishedYear,
                        style = MaterialTheme.typography.titleMedium,
                        color = MedicalBlueDark,
                    )
                }
            }
        }
    }
}

@Composable
private fun AboutNarrativeColumn(
    profile: ClinicProfile,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Text(
            text = "Welcome to ${profile.clinicName}",
            style = MaterialTheme.typography.headlineMedium,
            color = MedicalBlueDark,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = profile.shortDescription,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(modifier = Modifier.height(14.dp))
        // Subtle editorial quote flourish
        Surface(
            color = LightCyanTint,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.22f)),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = "“Clear communication, hygienic surroundings, and attentive doctors form the foundation of every visit.”",
                fontFamily = CormorantGaramond,
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Medium,
                fontSize = 20.sp,
                lineHeight = 26.sp,
                color = MedicalBlueDark,
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
            )
        }
        Spacer(modifier = Modifier.height(18.dp))

        // 4 About Pillars
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            DemoClinicRepository.aboutPillars.forEach { (heading, desc) ->
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, CardBorder),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .background(Color.White, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.CheckCircle,
                                contentDescription = null,
                                tint = MedicalBlueLight,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                        Column {
                            Text(
                                text = heading,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = desc,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }
    }
}
