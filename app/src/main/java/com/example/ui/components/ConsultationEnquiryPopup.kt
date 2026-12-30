package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ClinicProfile
import com.example.model.EnquiryPayload
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.MedicalBlue
import com.example.ui.theme.MedicalBlueLight
import com.example.ui.theme.PopupScrim
import com.example.ui.theme.SoftGreenBright
import com.example.ui.theme.WhatsAppGreen

/**
 * Full-screen glassmorphism consultation enquiry popup.
 * Displays doctor details, prominent fee, direct WhatsApp & Call buttons, and clear non-booking disclaimer.
 */
@Composable
fun ConsultationEnquiryPopup(
    enquiry: EnquiryPayload?,
    profile: ClinicProfile,
    onWhatsApp: (String) -> Unit,
    onCall: () -> Unit,
    onDismiss: () -> Unit,
) {
    if (enquiry != null) {
        BackHandler(onBack = onDismiss)
    }

    AnimatedVisibility(
        visible = enquiry != null,
        enter = fadeIn() + scaleIn(initialScale = 0.96f),
        exit = fadeOut() + scaleOut(targetScale = 0.96f),
    ) {
        val data = enquiry ?: return@AnimatedVisibility
        Box(
            modifier = Modifier
                .fillMaxSize()
                .testTag("consultation_enquiry_popup"),
        ) {
            // Premium doctor consulting patient background photograph
            ClinicPhoto(
                resId = R.drawable.img_doctor_consultation_1798614353755,
                contentDescription = "Doctor consulting a patient background",
                modifier = Modifier.fillMaxSize(),
            )

            // Dark transparent medical sapphire overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colorStops = arrayOf(
                                0.0f to Color(0xD904182B),
                                0.5f to PopupScrim,
                                1.0f to Color(0xEB04182B),
                            ),
                        ),
                    ),
            )

            // Top-right accessible Close button
            IconButton(
                onClick = onDismiss,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .padding(12.dp)
                    .background(Color.White.copy(alpha = 0.14f), CircleShape)
                    .testTag("popup_close_icon_button"),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Close,
                    contentDescription = stringResource(R.string.cd_close_popup),
                    tint = Color.White,
                )
            }

            // Centered glassmorphism panel
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .navigationBarsPadding()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 62.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                GlassPanel(
                    containerColor = Color.White.copy(alpha = 0.14f),
                    borderColor = Color.White.copy(alpha = 0.34f),
                    shape = RoundedCornerShape(30.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 560.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        // Accent header badge
                        Surface(
                            color = SoftGreenBright.copy(alpha = 0.22f),
                            shape = CircleShape,
                            border = BorderStroke(1.dp, SoftGreenBright.copy(alpha = 0.55f)),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.CheckCircle,
                                    contentDescription = null,
                                    tint = SoftGreenBright,
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = "CONSULTATION ENQUIRY ONLY",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = stringResource(R.string.popup_heading),
                            style = MaterialTheme.typography.displayMedium.copy(fontSize = 30.sp),
                            color = Color.White,
                            textAlign = TextAlign.Center,
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        // Consultation Details glass sub-panel
                        Surface(
                            color = Color(0xFF072847).copy(alpha = 0.62f),
                            shape = RoundedCornerShape(22.dp),
                            border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.40f)),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                if (data.doctorPhotoRes != null) {
                                    ClinicPhoto(
                                        resId = data.doctorPhotoRes,
                                        contentDescription = data.doctorName,
                                        modifier = Modifier
                                            .size(72.dp)
                                            .clip(CircleShape),
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.MedicalServices,
                                        contentDescription = null,
                                        tint = Color(0xFF7CE8EF),
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Text(
                                        text = data.doctorName,
                                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                        color = Color.White,
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "${data.specialization} • ${data.consultationType}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFFCCF2F4),
                                    textAlign = TextAlign.Center,
                                )
                                if (!data.doctorExperience.isNullOrBlank()) {
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = data.doctorExperience,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.White.copy(alpha = 0.80f),
                                        textAlign = TextAlign.Center,
                                    )
                                }

                                Spacer(modifier = Modifier.height(14.dp))
                                HorizontalDivider(color = Color.White.copy(alpha = 0.16f))
                                Spacer(modifier = Modifier.height(14.dp))

                                Text(
                                    text = data.displayedFee,
                                    style = MaterialTheme.typography.displayLarge.copy(
                                        fontSize = 54.sp,
                                        lineHeight = 58.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                    ),
                                    color = SoftGreenBright,
                                    modifier = Modifier.testTag("popup_displayed_fee"),
                                )
                                Text(
                                    text = stringResource(R.string.popup_fee_label),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White.copy(alpha = 0.88f),
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        Text(
                            text = stringResource(R.string.popup_message),
                            style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp),
                            color = Color.White.copy(alpha = 0.90f),
                            textAlign = TextAlign.Center,
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Clear non-booking disclaimer
                        Surface(
                            color = Color.White.copy(alpha = 0.10f),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.22f)),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Info,
                                    contentDescription = null,
                                    tint = Color(0xFF7CE8EF),
                                    modifier = Modifier.size(16.dp),
                                )
                                Text(
                                    text = "Note: This enquiry does not confirm an appointment or guarantee doctor availability.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.86f),
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(22.dp))

                        // Large WhatsApp Clinic CTA
                        Button(
                            onClick = { onWhatsApp(data.whatsappMessage) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = WhatsAppGreen,
                                contentColor = Color.White,
                            ),
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 56.dp)
                                .testTag("popup_whatsapp_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Chat,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.cta_whatsapp_clinic),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "WhatsApp: ${profile.whatsappNumberDisplay}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.72f),
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Large Call Clinic CTA
                        Button(
                            onClick = onCall,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MedicalBlueLight,
                                contentColor = Color.White,
                            ),
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 56.dp)
                                .testTag("popup_call_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Phone,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.cta_call_clinic),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Phone: ${profile.phoneNumberDisplay}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.72f),
                        )

                        Spacer(modifier = Modifier.height(22.dp))
                        HorizontalDivider(color = Color.White.copy(alpha = 0.22f))
                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = stringResource(R.string.popup_final_banner),
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.5.sp,
                            ),
                            color = Color(0xFF9AF3F7),
                            textAlign = TextAlign.Center,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = stringResource(R.string.popup_closing),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        // Large Close button
                        OutlinedButton(
                            onClick = onDismiss,
                            border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.65f)),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = MedicalBlue.copy(alpha = 0.25f),
                                contentColor = Color.White,
                            ),
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 52.dp)
                                .testTag("popup_close_button"),
                        ) {
                            Text(
                                text = stringResource(R.string.cta_close),
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            )
                        }
                    }
                }
            }
        }
    }
}
