package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ClinicProfile
import com.example.model.ClinicSection
import com.example.ui.theme.CardBorder
import com.example.ui.theme.MedicalBlue
import com.example.ui.theme.MedicalBlueDark
import com.example.ui.theme.MedicalSky
import com.example.ui.theme.SoftGreen
import com.example.ui.theme.WhatsAppGreen

/**
 * Sticky frosted medical navigation bar. Adapts between compact mobile bar and wide desktop/tablet links.
 */
@Composable
fun StickyClinicTopBar(
    profile: ClinicProfile,
    isCompact: Boolean,
    isScrolled: Boolean,
    onNavigate: (ClinicSection) -> Unit,
    onContactClick: () -> Unit,
    onOpenMenu: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bgAlpha = if (isScrolled) 0.96f else 0.90f
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = if (isScrolled) 6.dp else 0.dp),
        color = Color.White.copy(alpha = bgAlpha),
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .padding(horizontal = if (isCompact) 14.dp else 24.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                // Logo + Clinic Name
                Row(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .heightIn(min = 48.dp)
                        .clickable { onNavigate(ClinicSection.HOME) }
                        .padding(end = 8.dp)
                        .testTag("nav_brand_home"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    ClinicLogoMark(size = 36.dp)
                    Column {
                        Text(
                            text = profile.clinicName,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MedicalBlueDark,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = "Clinic Showcase Demo",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                // Inline links on tablets / wide screens
                if (!isCompact) {
                    val navSections = listOf(
                        ClinicSection.HOME,
                        ClinicSection.ABOUT,
                        ClinicSection.DOCTORS,
                        ClinicSection.SERVICES,
                        ClinicSection.AI_ASSISTANT,
                        ClinicSection.FACILITIES,
                        ClinicSection.GALLERY,
                        ClinicSection.REVIEWS,
                        ClinicSection.CONTACT,
                    )
                    Row(
                        modifier = Modifier
                            .weight(1.6f)
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        navSections.forEach { section ->
                            TextButton(
                                onClick = { onNavigate(section) },
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("nav_link_${section.name.lowercase()}"),
                            ) {
                                Text(
                                    text = section.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 1,
                                )
                            }
                        }
                    }
                }

                // Right CTA + mobile menu toggle
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Button(
                        onClick = onContactClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MedicalBlue,
                            contentColor = Color.White,
                        ),
                        shape = CircleShape,
                        contentPadding = PaddingValues(
                            horizontal = if (isCompact) 14.dp else 18.dp,
                            vertical = 10.dp,
                        ),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("nav_contact_clinic_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Phone,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isCompact) "Contact" else stringResource(R.string.cta_contact_clinic),
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1,
                        )
                    }

                    if (isCompact) {
                        IconButton(
                            onClick = onOpenMenu,
                            modifier = Modifier.testTag("nav_menu_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Menu,
                                contentDescription = stringResource(R.string.cd_open_menu),
                                tint = MedicalBlueDark,
                            )
                        }
                    }
                }
            }
            HorizontalDivider(color = CardBorder.copy(alpha = 0.8f), thickness = 1.dp)
        }
    }
}

/**
 * Clean navigation drawer bottom sheet for compact screens with all 8 website links.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigationMenuSheet(
    profile: ClinicProfile,
    onDismiss: () -> Unit,
    onNavigate: (ClinicSection) -> Unit,
    onContactClick: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    ClinicLogoMark(size = 40.dp)
                    Column {
                        Text(
                            text = profile.clinicName,
                            style = MaterialTheme.typography.titleMedium,
                            color = MedicalBlueDark,
                        )
                        Text(
                            text = profile.brandTagline,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("menu_close_button"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Close,
                        contentDescription = stringResource(R.string.cd_close_popup),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = CardBorder)
            Spacer(modifier = Modifier.height(8.dp))

            val menuSections = listOf(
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
            menuSections.forEach { section ->
                Surface(
                    onClick = {
                        onDismiss()
                        onNavigate(section)
                    },
                    shape = RoundedCornerShape(14.dp),
                    color = Color.Transparent,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("sheet_nav_${section.name.lowercase()}"),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = section.label,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(MedicalSky, CircleShape),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    onDismiss()
                    onContactClick()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MedicalBlue,
                    contentColor = Color.White,
                ),
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 52.dp)
                    .testTag("sheet_contact_clinic_button"),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Phone,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.cta_contact_clinic),
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }
    }
}

/**
 * Stacked floating actions (Ask AI pill + WhatsApp pill) anchored at bottom-right with safe navigation bar padding.
 */
@Composable
fun FloatingWhatsAppButton(
    visible: Boolean,
    onAskAiClick: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + scaleIn(initialScale = 0.8f),
        exit = fadeOut() + scaleOut(targetScale = 0.8f),
        modifier = modifier.navigationBarsPadding(),
    ) {
        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Surface(
                onClick = onAskAiClick,
                shape = CircleShape,
                color = MedicalBlueDark,
                contentColor = Color.White,
                shadowElevation = 7.dp,
                border = BorderStroke(1.2.dp, Color(0xFF7CE8EF).copy(alpha = 0.65f)),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("floating_ai_button"),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 11.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = "Ask AI Clinic Assistant",
                        tint = Color(0xFF9AF3F7),
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = "Ask AI",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color.White,
                    )
                }
            }

            Surface(
                onClick = onClick,
                shape = CircleShape,
                color = WhatsAppGreen,
                contentColor = Color.White,
                shadowElevation = 8.dp,
                border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.45f)),
                modifier = Modifier
                    .heightIn(min = 56.dp)
                    .testTag("floating_whatsapp_button"),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .background(Color.White.copy(alpha = 0.18f), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Chat,
                            contentDescription = stringResource(R.string.cd_whatsapp_floating),
                            tint = Color.White,
                            modifier = Modifier.size(17.dp),
                        )
                    }
                    Text(
                        text = "WhatsApp",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color.White,
                    )
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(Color(0xFFDCFCE7), CircleShape),
                    )
                }
            }
        }
    }
}
