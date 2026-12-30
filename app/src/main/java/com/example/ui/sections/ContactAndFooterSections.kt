package com.example.ui.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Directions
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ClinicProfile
import com.example.model.ClinicSection
import com.example.ui.components.ClinicLogoMark
import com.example.ui.components.ClinicPhoto
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CardBorder
import com.example.ui.theme.CormorantGaramond
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.LightCyan
import com.example.ui.theme.MedicalBlue
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalBlueLight
import com.example.ui.theme.PorcelainBg
import com.example.ui.theme.SoftGreenBright
import com.example.ui.theme.SoftGreenTint
import com.example.ui.theme.WhatsAppGreen

@Composable
fun ContactSection(
    profile: ClinicProfile,
    isWide: Boolean,
    onGetDirections: () -> Unit,
    onWhatsAppClick: () -> Unit,
    onCallClick: () -> Unit,
    onEmailClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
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
                eyebrow = "Contact Us",
                title = "Visit or Reach Our Clinic Directly",
                subtitle = "For consultation timings, directions, and general healthcare enquiries, call or message our clinic reception.",
            )
            Spacer(modifier = Modifier.height(32.dp))

            if (isWide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    ContactInfoCard(
                        profile = profile,
                        onCallClick = onCallClick,
                        onWhatsAppClick = onWhatsAppClick,
                        onEmailClick = onEmailClick,
                        modifier = Modifier.weight(1.1f),
                    )
                    MapLocationCard(
                        profile = profile,
                        onGetDirections = onGetDirections,
                        onWhatsAppClick = onWhatsAppClick,
                        onCallClick = onCallClick,
                        modifier = Modifier.weight(1f),
                    )
                }
            } else {
                ContactInfoCard(
                    profile = profile,
                    onCallClick = onCallClick,
                    onWhatsAppClick = onWhatsAppClick,
                    onEmailClick = onEmailClick,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(modifier = Modifier.height(20.dp))
                MapLocationCard(
                    profile = profile,
                    onGetDirections = onGetDirections,
                    onWhatsAppClick = onWhatsAppClick,
                    onCallClick = onCallClick,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
private fun ContactInfoCard(
    profile: ClinicProfile,
    onCallClick: () -> Unit,
    onWhatsAppClick: () -> Unit,
    onEmailClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        color = Color.White,
        shape = RoundedCornerShape(26.dp),
        border = BorderStroke(1.dp, CardBorder),
        shadowElevation = 2.dp,
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                text = profile.clinicName,
                style = MaterialTheme.typography.headlineMedium,
                color = MedicalBlueDark,
            )
            Text(
                text = profile.brandTagline,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(18.dp))

            ContactDetailRow(
                icon = Icons.Outlined.LocationOn,
                label = "Complete Address",
                value = profile.address,
                tint = MedicalBlue,
                bg = LightCyan,
            )
            Spacer(modifier = Modifier.height(12.dp))
            ContactDetailRow(
                icon = Icons.Outlined.Phone,
                label = "Phone Number",
                value = profile.phoneNumberDisplay,
                tint = MedicalBlueLight,
                bg = Color(0xFFE0F2FE),
                onClick = onCallClick,
            )
            Spacer(modifier = Modifier.height(12.dp))
            ContactDetailRow(
                icon = Icons.Rounded.Chat,
                label = "WhatsApp Number",
                value = profile.whatsappNumberDisplay,
                tint = WhatsAppGreen,
                bg = SoftGreenTint,
                onClick = onWhatsAppClick,
            )
            Spacer(modifier = Modifier.height(12.dp))
            ContactDetailRow(
                icon = Icons.Outlined.Email,
                label = "Email Address",
                value = profile.emailAddress,
                tint = MedicalBlueDark,
                bg = Color(0xFFEEF4F9),
                onClick = onEmailClick,
            )

            Spacer(modifier = Modifier.height(18.dp))
            HorizontalDivider(color = CardBorder)
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = MedicalBlue,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = "Clinic Opening Hours (Editable)",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                profile.openingHours.forEach { (day, time) ->
                    Column {
                        Text(
                            text = day,
                            style = MaterialTheme.typography.labelMedium,
                            color = MedicalBlueDark,
                        )
                        Text(
                            text = time,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactDetailRow(
    icon: ImageVector,
    label: String,
    value: String,
    tint: Color,
    bg: Color,
    onClick: (() -> Unit)? = null,
) {
    val rowMod = if (onClick != null) {
        Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp, horizontal = 2.dp)
    } else {
        Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp, horizontal = 2.dp)
    }
    Row(
        modifier = rowMod,
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Surface(
            color = bg,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.size(40.dp),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = tint,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onBackground,
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MapLocationCard(
    profile: ClinicProfile,
    onGetDirections: () -> Unit,
    onWhatsAppClick: () -> Unit,
    onCallClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        color = Color.White,
        shape = RoundedCornerShape(26.dp),
        border = BorderStroke(1.dp, CardBorder),
        shadowElevation = 2.dp,
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            // Styled location showcase card launching Google Maps directly
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10f)
                    .clip(RoundedCornerShape(18.dp))
                    .clickable(onClick = onGetDirections)
                    .testTag("contact_map_card"),
            ) {
                ClinicPhoto(
                    resId = R.drawable.img_clinic_exterior_1798614354662,
                    contentDescription = "Clinic building exterior and map location preview",
                    modifier = Modifier.fillMaxSize(),
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    MedicalBlueDark.copy(alpha = 0.25f),
                                    MedicalBlueDark.copy(alpha = 0.80f),
                                ),
                            ),
                        ),
                )
                Surface(
                    color = Color.White.copy(alpha = 0.94f),
                    shape = CircleShape,
                    shadowElevation = 6.dp,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(54.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Outlined.LocationOn,
                            contentDescription = "Google Maps location pin",
                            tint = MedicalBlue,
                            modifier = Modifier.size(30.dp),
                        )
                    }
                }
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp),
                ) {
                    Text(
                        text = "GOOGLE MAPS LOCATION",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF9AF3F7),
                    )
                    Text(
                        text = "Tap to open directions for ${profile.clinicName}",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = Color.White,
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Primary action buttons
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Button(
                    onClick = onGetDirections,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MedicalBlue,
                        contentColor = Color.White,
                    ),
                    shape = CircleShape,
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                    modifier = Modifier
                        .heightIn(min = 50.dp)
                        .testTag("contact_get_directions_button"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Directions,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.cta_get_directions),
                        style = MaterialTheme.typography.labelLarge,
                    )
                }

                Button(
                    onClick = onWhatsAppClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = WhatsAppGreen,
                        contentColor = Color.White,
                    ),
                    shape = CircleShape,
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                    modifier = Modifier
                        .heightIn(min = 50.dp)
                        .testTag("contact_whatsapp_us_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Chat,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.cta_whatsapp_us),
                        style = MaterialTheme.typography.labelLarge,
                    )
                }

                OutlinedButton(
                    onClick = onCallClick,
                    border = BorderStroke(1.5.dp, MedicalBlue),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MedicalBlue),
                    shape = CircleShape,
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                    modifier = Modifier
                        .heightIn(min = 50.dp)
                        .testTag("contact_call_now_button"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Phone,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.cta_call_now),
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FooterSection(
    profile: ClinicProfile,
    isWide: Boolean,
    onNavigate: (ClinicSection) -> Unit,
    onWhatsAppClick: () -> Unit,
    onCallClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(MedicalBlueDark, Color(0xFF05223C)),
                ),
            )
            .navigationBarsPadding()
            .padding(
                start = if (isWide) 36.dp else 20.dp,
                end = if (isWide) 36.dp else 20.dp,
                top = 48.dp,
                bottom = 96.dp, // keeps clear of floating WhatsApp button
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.widthIn(max = 1140.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Top brand row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                ClinicLogoMark(size = 44.dp, inverted = true)
                Column {
                    Text(
                        text = profile.clinicName,
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                    )
                    Text(
                        text = profile.brandTagline,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF9AF3F7),
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = profile.shortDescription,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.78f),
                textAlign = TextAlign.Center,
                modifier = Modifier.widthIn(max = 600.dp),
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Quick navigation links
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                val quickLinks = listOf(
                    ClinicSection.HOME,
                    ClinicSection.ABOUT,
                    ClinicSection.DOCTORS,
                    ClinicSection.SERVICES,
                    ClinicSection.PRICING,
                    ClinicSection.AI_ASSISTANT,
                    ClinicSection.FACILITIES,
                    ClinicSection.GALLERY,
                    ClinicSection.REVIEWS,
                    ClinicSection.CONTACT,
                )
                quickLinks.forEach { section ->
                    Surface(
                        onClick = { onNavigate(section) },
                        color = Color.White.copy(alpha = 0.08f),
                        shape = CircleShape,
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("footer_link_${section.name.lowercase()}"),
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = section.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White.copy(alpha = 0.90f),
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            HorizontalDivider(color = Color.White.copy(alpha = 0.14f))
            Spacer(modifier = Modifier.height(20.dp))

            // Direct Contact Strip
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onWhatsAppClick)
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Chat,
                        contentDescription = null,
                        tint = SoftGreenBright,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = profile.whatsappNumberDisplay,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = Color.White,
                    )
                }

                Row(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onCallClick)
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Phone,
                        contentDescription = null,
                        tint = CyanAccent,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = profile.phoneNumberDisplay,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = Color.White,
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = profile.address,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.68f),
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = stringResource(R.string.footer_message),
                fontFamily = CormorantGaramond,
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Medium,
                fontSize = 22.sp,
                color = Color(0xFFCCF2F4),
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "© ${profile.copyrightYear} ${profile.clinicName}. All demo content is editable and placeholder-based.",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.56f),
                textAlign = TextAlign.Center,
            )
        }
    }
}
