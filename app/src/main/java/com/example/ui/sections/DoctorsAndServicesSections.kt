package com.example.ui.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Info
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ConsultationTier
import com.example.model.DemoClinicRepository
import com.example.model.DoctorProfile
import com.example.model.MedicalService
import com.example.ui.components.ClinicPhoto
import com.example.ui.components.DemoPillBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CardBorder
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.LightCyan
import com.example.ui.theme.LightCyanTint
import com.example.ui.theme.MedicalBlue
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalBlueLight
import com.example.ui.theme.MedicalSky
import com.example.ui.theme.PorcelainBg
import com.example.ui.theme.SoftGreen
import com.example.ui.theme.SoftGreenTint

@Composable
fun DoctorsSection(
    isWide: Boolean,
    onContactDoctor: (DoctorProfile) -> Unit,
    modifier: Modifier = Modifier,
) {
    val doctors = DemoClinicRepository.doctors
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
                eyebrow = "Our Doctors",
                title = "Experienced Medical Specialists",
                subtitle = "Meet our dedicated team across general medicine, diabetes & metabolic care, and senior consultant evaluations.",
            )
            Spacer(modifier = Modifier.height(32.dp))

            if (isWide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                ) {
                    doctors.forEach { doctor ->
                        DoctorCard(
                            doctor = doctor,
                            onContact = { onContactDoctor(doctor) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
                    doctors.forEach { doctor ->
                        DoctorCard(
                            doctor = doctor,
                            onContact = { onContactDoctor(doctor) },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DoctorCard(
    doctor: DoctorProfile,
    onContact: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val accentTint = when (doctor.accentIndex) {
        0 -> MedicalBlue
        1 -> SoftGreen
        else -> MedicalBlueDark
    }

    Surface(
        modifier = modifier,
        color = Color.White,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, CardBorder),
        shadowElevation = 3.dp,
    ) {
        Column {
            // Real generated studio portrait photo with experience badge overlay
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3.4f)
                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
            ) {
                ClinicPhoto(
                    resId = doctor.photoRes,
                    contentDescription = "${doctor.name} — ${doctor.specialization}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colorStops = arrayOf(
                                    0.55f to Color.Transparent,
                                    1.0f to MedicalBlueDark.copy(alpha = 0.72f),
                                ),
                            ),
                        ),
                )
                DemoPillBadge(
                    label = doctor.experience.uppercase(),
                    containerColor = Color.White.copy(alpha = 0.94f),
                    contentColor = accentTint,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp),
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp),
                ) {
                    Text(
                        text = doctor.name,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = Color.White,
                    )
                    Text(
                        text = doctor.specialization,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = Color(0xFFCCF2F4),
                    )
                }
            }

            Column(modifier = Modifier.padding(20.dp)) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    doctor.expertiseTags.forEach { tag ->
                        DemoPillBadge(
                            label = tag,
                            containerColor = LightCyanTint,
                            contentColor = MedicalBlue,
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))

                DoctorMetaRow(
                    icon = Icons.Outlined.School,
                    tint = MedicalBlueLight,
                    text = "${doctor.qualification} • ${doctor.education}",
                )
                Spacer(modifier = Modifier.height(6.dp))
                DoctorMetaRow(
                    icon = Icons.Outlined.Schedule,
                    tint = SoftGreen,
                    text = doctor.consultationTimings,
                )
                Spacer(modifier = Modifier.height(6.dp))
                DoctorMetaRow(
                    icon = Icons.Outlined.Language,
                    tint = MedicalBlue,
                    text = "Speaks: ${doctor.languages}",
                )
                Spacer(modifier = Modifier.height(6.dp))
                DoctorMetaRow(
                    icon = Icons.Outlined.VerifiedUser,
                    tint = MedicalBlueDark.copy(alpha = 0.72f),
                    text = doctor.registrationNote,
                )

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = doctor.summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = CardBorder)
                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            text = "Consultation Fee",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = doctor.feeRupees,
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = MedicalBlueDark,
                        )
                    }
                    Button(
                        onClick = onContact,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MedicalBlue,
                            contentColor = Color.White,
                        ),
                        shape = CircleShape,
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("contact_doctor_${doctor.id}"),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Phone,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.cta_contact_doctor),
                            style = MaterialTheme.typography.labelMedium,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DoctorMetaRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    text: String,
) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(16.dp),
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
fun ServicesSection(
    isWide: Boolean,
    onLearnMore: (MedicalService) -> Unit,
    modifier: Modifier = Modifier,
) {
    val services = DemoClinicRepository.services
    val columns = if (isWide) 2 else 1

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
                eyebrow = "Medical Services",
                title = "Comprehensive Healthcare Services",
                subtitle = "Clearly presented clinical offerings with direct enquiry options — tailor descriptions to match your practice.",
            )
            Spacer(modifier = Modifier.height(32.dp))

            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                services.chunked(columns).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        rowItems.forEach { service ->
                            ServiceCard(
                                service = service,
                                onLearnMore = { onLearnMore(service) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                        if (rowItems.size < columns) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ServiceCard(
    service: MedicalService,
    onLearnMore: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        color = PorcelainBg,
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, CardBorder),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            service.imageRes?.let { img ->
                ClinicPhoto(
                    resId = img,
                    contentDescription = service.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(138.dp)
                        .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)),
                )
            }
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Surface(
                        color = LightCyan,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.size(46.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = service.icon,
                                contentDescription = null,
                                tint = MedicalBlue,
                                modifier = Modifier.size(24.dp),
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = service.name,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "Demo fee reference: ${service.suggestedFee}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MedicalBlueLight,
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = service.shortDescription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(12.dp))
                TextButton(
                    onClick = onLearnMore,
                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("service_learn_more_${service.id}"),
                ) {
                    Text(
                        text = stringResource(R.string.cta_learn_more),
                        style = MaterialTheme.typography.labelLarge,
                        color = MedicalBlue,
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                        contentDescription = null,
                        tint = MedicalBlue,
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
        }
    }
}

@Composable
fun PricingSection(
    isWide: Boolean,
    onEnquireTier: (ConsultationTier) -> Unit,
    modifier: Modifier = Modifier,
) {
    val tiers = DemoClinicRepository.pricingTiers
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    listOf(LightCyanTint, PorcelainBg),
                ),
            )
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
                eyebrow = "Consultation Pricing",
                title = "Transparent Consultation Fee Display",
                subtitle = "All prices shown below are editable demo placeholders. No online payments are collected on this website.",
            )
            Spacer(modifier = Modifier.height(32.dp))

            if (isWide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    tiers.forEach { tier ->
                        PricingTierCard(
                            tier = tier,
                            onEnquire = { onEnquireTier(tier) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
                    tiers.forEach { tier ->
                        PricingTierCard(
                            tier = tier,
                            onEnquire = { onEnquireTier(tier) },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, CardBorder),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = null,
                        tint = MedicalBlueLight,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = "Fees are displayed purely for enquiry reference. Payment and final consultation timings are handled directly at the clinic.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Start,
                    )
                }
            }
        }
    }
}

@Composable
private fun PricingTierCard(
    tier: ConsultationTier,
    onEnquire: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val containerColor = if (tier.isHighlighted) MedicalBlueDark else Color.White
    val primaryInk = if (tier.isHighlighted) Color.White else MaterialTheme.colorScheme.onBackground
    val secondaryInk = if (tier.isHighlighted) Color.White.copy(alpha = 0.80f) else MaterialTheme.colorScheme.onSurfaceVariant
    val dividerColor = if (tier.isHighlighted) Color.White.copy(alpha = 0.16f) else CardBorder

    Surface(
        modifier = modifier,
        color = containerColor,
        shape = RoundedCornerShape(26.dp),
        border = BorderStroke(
            width = if (tier.isHighlighted) 1.5.dp else 1.dp,
            color = if (tier.isHighlighted) CyanAccent.copy(alpha = 0.5f) else CardBorder,
        ),
        shadowElevation = if (tier.isHighlighted) 10.dp else 2.dp,
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                DemoPillBadge(
                    label = tier.badge ?: "DEMO FEE",
                    containerColor = if (tier.isHighlighted) CyanAccent.copy(alpha = 0.22f) else MedicalSky,
                    contentColor = if (tier.isHighlighted) Color(0xFF9AF3F7) else MedicalBlue,
                )
                Icon(
                    imageVector = Icons.Outlined.Badge,
                    contentDescription = null,
                    tint = if (tier.isHighlighted) Color(0xFF9AF3F7) else MedicalBlueLight,
                    modifier = Modifier.size(20.dp),
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = tier.title,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = primaryInk,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = tier.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = secondaryInk,
            )

            Spacer(modifier = Modifier.height(18.dp))
            Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = tier.feeRupees,
                    style = MaterialTheme.typography.displayLarge.copy(fontSize = 42.sp),
                    color = primaryInk,
                )
                Text(
                    text = "per consultation\n(demo price)",
                    style = MaterialTheme.typography.bodySmall,
                    color = secondaryInk,
                    modifier = Modifier.padding(bottom = 6.dp),
                )
            }

            Spacer(modifier = Modifier.height(18.dp))
            HorizontalDivider(color = dividerColor)
            Spacer(modifier = Modifier.height(16.dp))

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                tier.inclusions.forEach { item ->
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(20.dp)
                                .background(
                                    if (tier.isHighlighted) SoftGreen.copy(alpha = 0.25f) else SoftGreenTint,
                                    CircleShape,
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Check,
                                contentDescription = null,
                                tint = if (tier.isHighlighted) Color(0xFF86EFAC) else SoftGreen,
                                modifier = Modifier.size(13.dp),
                            )
                        }
                        Text(
                            text = item,
                            style = MaterialTheme.typography.bodyMedium,
                            color = primaryInk.copy(alpha = 0.92f),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))
            if (tier.isHighlighted) {
                Button(
                    onClick = onEnquire,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = MedicalBlueDark,
                    ),
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("enquire_tier_${tier.id}"),
                ) {
                    Text(
                        text = stringResource(R.string.cta_request_consultation),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    )
                }
            } else {
                OutlinedButton(
                    onClick = onEnquire,
                    border = BorderStroke(1.5.dp, MedicalBlue),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MedicalBlue),
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                        .testTag("enquire_tier_${tier.id}"),
                ) {
                    Text(
                        text = stringResource(R.string.cta_enquire_now),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    )
                }
            }
        }
    }
}
