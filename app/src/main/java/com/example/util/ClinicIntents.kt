package com.example.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import com.example.model.ClinicProfile
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

/**
 * Launches external apps (WhatsApp, Phone Dialer, Google Maps, Email) safely without extra permissions.
 */
object ClinicIntents {

    fun openWhatsApp(
        context: Context,
        profile: ClinicProfile,
        message: String,
        onStatus: (String) -> Unit,
    ) {
        val encoded = URLEncoder.encode(message, StandardCharsets.UTF_8.toString())
        val digits = profile.whatsappDialDigits.filter { it.isDigit() }
        val url = if (digits.isNotEmpty()) {
            "https://wa.me/$digits?text=$encoded"
        } else {
            // Opens WhatsApp directly with pre-filled message even when demo placeholder number isn't replaced yet
            "https://wa.me/?text=$encoded"
        }
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
            if (digits.isEmpty()) {
                onStatus("Demo mode: set your clinic WhatsApp number in ClinicData.kt")
            }
        } catch (_: ActivityNotFoundException) {
            onStatus("WhatsApp or browser not available on this device.")
        }
    }

    fun openDialer(
        context: Context,
        profile: ClinicProfile,
        onStatus: (String) -> Unit,
    ) {
        val target = profile.phoneDialTarget.ifBlank { "" }
        val uri = if (target.isNotBlank()) Uri.parse("tel:$target") else Uri.parse("tel:")
        val intent = Intent(Intent.ACTION_DIAL, uri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
            if (target.isBlank()) {
                onStatus("Demo mode: replace [CLINIC PHONE NUMBER] in ClinicData.kt")
            }
        } catch (_: ActivityNotFoundException) {
            onStatus("Phone dialer not available on this device.")
        }
    }

    fun openMaps(
        context: Context,
        profile: ClinicProfile,
        onStatus: (String) -> Unit,
    ) {
        val encoded = URLEncoder.encode(profile.mapsQuery, StandardCharsets.UTF_8.toString())
        val geoIntent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=$encoded")).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(geoIntent)
        } catch (_: ActivityNotFoundException) {
            val webIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com/maps/search/?api=1&query=$encoded"),
            ).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            try {
                context.startActivity(webIntent)
            } catch (_: ActivityNotFoundException) {
                onStatus("Maps app not available on this device.")
            }
        }
    }

    fun openEmail(
        context: Context,
        profile: ClinicProfile,
        onStatus: (String) -> Unit,
    ) {
        val email = profile.emailAddress.trim('[', ']')
        val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$email")).apply {
            putExtra(Intent.EXTRA_SUBJECT, "Consultation Enquiry — ${profile.clinicName}")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            onStatus("Email app not available on this device.")
        }
    }
}
