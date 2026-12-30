package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Accessible
import androidx.compose.material.icons.outlined.Biotech
import androidx.compose.material.icons.outlined.Bloodtype
import androidx.compose.material.icons.outlined.CleanHands
import androidx.compose.material.icons.outlined.Desk
import androidx.compose.material.icons.outlined.Diversity1
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.LocalHospital
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.MeetingRoom
import androidx.compose.material.icons.outlined.MonitorHeart
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material.icons.outlined.Weekend
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R

/**
 * Navigation sections for the clinic showcase.
 */
enum class ClinicSection(val label: String) {
    HOME("Home"),
    ABOUT("About Us"),
    DOCTORS("Our Doctors"),
    SERVICES("Services"),
    PRICING("Pricing"),
    AI_ASSISTANT("AI Assistant"),
    FACILITIES("Facilities"),
    GALLERY("Gallery"),
    REVIEWS("Reviews"),
    CONTACT("Contact Us"),
}

/**
 * Single source of truth for all editable clinic details.
 * Demo showcase details can be updated here before launching for a real clinic.
 */
data class ClinicProfile(
    val clinicName: String = "SereneCare Clinic",
    val brandTagline: String = "Multi-Speciality Medical Care • Est. 2012",
    val shortDescription: String = "A modern, patient-focused medical clinic delivering attentive primary care, internal medicine, preventive screenings, and senior specialist consultations in a calm, hygienic environment.",
    val establishedYear: String = "2012",
    val yearsServing: String = "14+ Years of Care",
    val address: String = "42 Harmony Avenue, Indiranagar, Bengaluru, Karnataka 560038",
    val phoneNumberDisplay: String = "+91 98765 43210",
    val whatsappNumberDisplay: String = "+91 98765 43210",
    val whatsappDialDigits: String = "919876543210",
    val phoneDialTarget: String = "+919876543210",
    val emailAddress: String = "care@serenecareclinic.demo",
    val openingHours: List<Pair<String, String>> = listOf(
        "Monday – Saturday" to "09:00 AM – 01:30 PM & 04:30 PM – 08:30 PM",
        "Sunday" to "10:00 AM – 01:00 PM (Enquiry Recommended)",
        "Emergency Note" to "For life-threatening emergencies, please proceed to the nearest hospital emergency department or call 108 / 112.",
    ),
    val mapsQuery: String = "Indiranagar, Bengaluru, Karnataka 560038",
    val copyrightYear: String = "2026",
)

data class DoctorProfile(
    val id: String,
    val name: String,
    val initials: String,
    @DrawableRes val photoRes: Int,
    val qualification: String,
    val specialization: String,
    val experience: String,
    val education: String,
    val languages: String,
    val consultationTimings: String,
    val registrationNote: String,
    val consultationType: String,
    val feeRupees: String,
    val accentIndex: Int,
    val expertiseTags: List<String>,
    val summary: String,
)

data class MedicalService(
    val id: String,
    val name: String,
    val shortDescription: String,
    val detailDescription: String,
    val icon: ImageVector,
    val suggestedTier: String,
    val suggestedFee: String,
    @DrawableRes val imageRes: Int? = null,
    val highlights: List<String>,
)

data class ConsultationTier(
    val id: String,
    val title: String,
    val subtitle: String,
    val feeRupees: String,
    val badge: String? = null,
    val inclusions: List<String>,
    val doctorReference: String,
    val isHighlighted: Boolean = false,
)

data class FacilityItem(
    val id: String,
    val title: String,
    val description: String,
    val icon: ImageVector,
    @DrawableRes val imageRes: Int? = null,
)

data class GalleryItem(
    val id: String,
    val title: String,
    val category: String,
    val caption: String,
    @DrawableRes val imageRes: Int,
)

data class SampleReview(
    val id: String,
    val patientName: String,
    val rating: Int,
    val text: String,
    val visitTag: String,
)

data class EnquiryPayload(
    val doctorName: String,
    val specialization: String,
    val consultationType: String,
    val displayedFee: String,
    val whatsappMessage: String,
    @DrawableRes val doctorPhotoRes: Int? = null,
    val doctorExperience: String? = null,
)

/**
 * Editable showcase dataset for presenting SereneCare Clinic with complete doctor photos,
 * rich experience details, direct phone/WhatsApp contact (+91 98765 43210), and AI guidance.
 */
object DemoClinicRepository {

    val profile = ClinicProfile()

    val heroHighlights = listOf(
        "Experienced Medical Professionals",
        "Patient-Focused Care",
        "Modern Medical Facilities",
    )

    val clinicStats = listOf(
        "14+" to "Years Serving\nFamilies",
        "3" to "Dedicated\nPhysicians",
        "8" to "Core Medical\nServices",
        "24/7" to "AI Clinic\nInfo Guide",
    )

    val aboutPillars = listOf(
        "Healthcare Philosophy" to "Respectful, evidence-informed care focused on clear communication, prevention, and unhurried consultations.",
        "Medical Expertise" to "Led by experienced clinicians across family medicine, diabetes & metabolic care, and senior internal medicine.",
        "Patient Care Approach" to "Transparent consultation fees (₹500 / ₹700 / ₹800) with simple direct contact via WhatsApp or phone.",
        "Clinic Environment" to "Bright, sunlit, accessible interiors designed with strict hygiene standards and comfortable waiting lounges.",
    )

    val doctors = listOf(
        DoctorProfile(
            id = "doc_arjun",
            name = "Dr. Arjun Sharma",
            initials = "AS",
            photoRes = R.drawable.img_doctor_arjun_1798614814035,
            qualification = "MBBS, MD (General Medicine)",
            specialization = "General Physician",
            experience = "14 Years Experience",
            education = "AIIMS New Delhi (Demo Profile)",
            languages = "English, Hindi, Kannada",
            consultationTimings = "Mon – Sat • 09:30 AM – 01:30 PM",
            registrationNote = "Demo Reg. No. KMC-DEMO-4821",
            consultationType = "General Consultation",
            feeRupees = "₹500",
            accentIndex = 0,
            expertiseTags = listOf("Fever & Infections", "Preventive Care", "Family Health"),
            summary = "Known for calm, thorough primary care consultations covering acute illnesses, blood pressure checks, seasonal infections, and long-term family wellness planning.",
        ),
        DoctorProfile(
            id = "doc_meera",
            name = "Dr. Meera Nair",
            initials = "MN",
            photoRes = R.drawable.img_doctor_meera_1798614815509,
            qualification = "MBBS, MS (Internal Care Specialist)",
            specialization = "Specialist — Diabetes & Diagnostics",
            experience = "11 Years Experience",
            education = "CMC Vellore (Demo Profile)",
            languages = "English, Hindi, Malayalam",
            consultationTimings = "Mon – Sat • 04:30 PM – 08:30 PM",
            registrationNote = "Demo Reg. No. KMC-DEMO-6194",
            consultationType = "Specialist Consultation",
            feeRupees = "₹700",
            accentIndex = 1,
            expertiseTags = listOf("Diabetes Care", "Hypertension", "Lab Review"),
            summary = "Specialises in metabolic health, thyroid and diabetes management, structured health checkups, and personalised lifestyle-focused care plans.",
        ),
        DoctorProfile(
            id = "doc_rajesh",
            name = "Dr. Rajesh Kulkarni",
            initials = "RK",
            photoRes = R.drawable.img_doctor_rajesh_1798614814875,
            qualification = "MBBS, DNB (Internal Medicine)",
            specialization = "Senior Consultant Physician",
            experience = "26 Years Experience",
            education = "KEM Hospital Mumbai (Demo Profile)",
            languages = "English, Hindi, Marathi",
            consultationTimings = "Mon, Wed, Fri • 10:30 AM – 01:00 PM",
            registrationNote = "Demo Reg. No. KMC-DEMO-2017",
            consultationType = "Senior Doctor Consultation",
            feeRupees = "₹800",
            accentIndex = 2,
            expertiseTags = listOf("Second Opinions", "Senior Care", "Complex Cases"),
            summary = "Trusted senior clinician offering detailed second-opinion reviews, multi-condition care coordination, and geriatric wellness guidance for adults and elders.",
        ),
    )

    val services = listOf(
        MedicalService(
            id = "srv_general",
            name = "General Consultation",
            shortDescription = "Comprehensive everyday medical evaluations for acute symptoms and ongoing wellness questions.",
            detailDescription = "Routine outpatient consultations with Dr. Arjun Sharma covering fever, infections, fatigue, coughs, headaches, and everyday primary care concerns.",
            icon = Icons.Outlined.MedicalServices,
            suggestedTier = "General Consultation",
            suggestedFee = "₹500",
            imageRes = R.drawable.img_doctor_consultation_1798614353755,
            highlights = listOf("Thorough symptom review", "Clear guidance & next steps", "Direct WhatsApp follow-up info"),
        ),
        MedicalService(
            id = "srv_checkup",
            name = "Health Checkups",
            shortDescription = "Structured routine health evaluations tailored for adults, seniors, and preventive wellness.",
            detailDescription = "Personalised wellness checkup reviews covering vitals, risk factors, lifestyle habits, and recommended preventive lab panels.",
            icon = Icons.Outlined.HealthAndSafety,
            suggestedTier = "General Consultation",
            suggestedFee = "₹500",
            imageRes = R.drawable.img_medical_equipment_1798614354249,
            highlights = listOf("Age-appropriate screening review", "Lifestyle & nutrition discussion", "Report interpretation"),
        ),
        MedicalService(
            id = "srv_bp",
            name = "Blood Pressure Checkup",
            shortDescription = "Dedicated blood pressure monitoring, cardiovascular risk discussion, and management planning.",
            detailDescription = "Hypertension screening, routine monitoring visits, and medication review consultations to help protect long-term heart health.",
            icon = Icons.Outlined.MonitorHeart,
            suggestedTier = "General Consultation",
            suggestedFee = "₹500",
            highlights = listOf("Accurate clinical vitals check", "Long-term tracking guidance", "Diet & exercise counselling"),
        ),
        MedicalService(
            id = "srv_diabetes",
            name = "Diabetes Consultation",
            shortDescription = "Ongoing blood sugar management support, HbA1c review, and preventive wellness guidance.",
            detailDescription = "Focused metabolic consultations with Dr. Meera Nair for blood sugar evaluation, HbA1c tracking, meal awareness, and preventive care.",
            icon = Icons.Outlined.Bloodtype,
            suggestedTier = "Specialist Consultation",
            suggestedFee = "₹700",
            highlights = listOf("Blood sugar & lab review", "Meal planning awareness", "Follow-up consultation enquiries"),
        ),
        MedicalService(
            id = "srv_diagnostics",
            name = "Diagnostic Services",
            shortDescription = "Modern in-clinic or partnered diagnostic coordination with timely physician report review.",
            detailDescription = "Streamlined diagnostic coordination paired with clear physician walkthroughs of blood panels, ECGs, and wellness screening reports.",
            icon = Icons.Outlined.Biotech,
            suggestedTier = "Specialist Consultation",
            suggestedFee = "₹700",
            imageRes = R.drawable.img_medical_equipment_1798614354249,
            highlights = listOf("Hygienic sample handling", "Physician-guided test selection", "Clear result walkthrough"),
        ),
        MedicalService(
            id = "srv_preventive",
            name = "Preventive Healthcare",
            shortDescription = "Proactive wellness planning focused on early risk identification and long-term vitality.",
            detailDescription = "Annual checkup planning, immunization awareness, sleep health, and stress-management guidance tailored to each life stage.",
            icon = Icons.Outlined.FavoriteBorder,
            suggestedTier = "General Consultation",
            suggestedFee = "₹500",
            highlights = listOf("Preventive risk assessment", "Habit & wellness goals", "Seasonal care advice"),
        ),
        MedicalService(
            id = "srv_specialist",
            name = "Specialist Consultation",
            shortDescription = "Focused consultations with experienced specialists for targeted medical concerns.",
            detailDescription = "Detailed specialist evaluations for chronic symptoms, metabolic concerns, blood report interpretations, and targeted care planning.",
            icon = Icons.Outlined.LocalHospital,
            suggestedTier = "Specialist Consultation",
            suggestedFee = "₹700",
            highlights = listOf("Detailed clinical assessment", "Case history evaluation", "Second-opinion enquiries"),
        ),
        MedicalService(
            id = "srv_family",
            name = "Family Healthcare",
            shortDescription = "Continuity of care designed for multi-generational households under one trusted roof.",
            detailDescription = "Support for working adults, parents, and elders with calm, accessible care and senior consultant oversight when needed.",
            icon = Icons.Outlined.Diversity1,
            suggestedTier = "Senior Doctor Consultation",
            suggestedFee = "₹800",
            highlights = listOf("Continuity across ages", "Coordinated family wellness", "Accessible clinic layout"),
        ),
    )

    val pricingTiers = listOf(
        ConsultationTier(
            id = "tier_general",
            title = "General Consultation",
            subtitle = "General Physician — Dr. Arjun Sharma",
            feeRupees = "₹500",
            badge = "PRIMARY CARE",
            doctorReference = "Dr. Arjun Sharma",
            inclusions = listOf(
                "One-on-one outpatient consultation",
                "Basic vitals & symptom discussion",
                "Guidance on further tests if advised",
                "Direct enquiry for timings & availability",
            ),
        ),
        ConsultationTier(
            id = "tier_specialist",
            title = "Specialist Consultation",
            subtitle = "Specialist — Dr. Meera Nair",
            feeRupees = "₹700",
            badge = "MOST POPULAR",
            doctorReference = "Dr. Meera Nair",
            isHighlighted = true,
            inclusions = listOf(
                "Focused specialist clinical evaluation",
                "Review of existing medical reports",
                "Structured care plan discussion",
                "Direct enquiry for timings & availability",
            ),
        ),
        ConsultationTier(
            id = "tier_senior",
            title = "Senior Doctor Consultation",
            subtitle = "Senior Consultant — Dr. Rajesh Kulkarni",
            feeRupees = "₹800",
            badge = "SENIOR CARE",
            doctorReference = "Dr. Rajesh Kulkarni",
            inclusions = listOf(
                "Comprehensive senior consultation",
                "Complex case & second-opinion review",
                "Long-term care roadmap discussion",
                "Direct enquiry for timings & availability",
            ),
        ),
    )

    val facilities = listOf(
        FacilityItem(
            id = "fac_waiting",
            title = "Comfortable Waiting Area",
            description = "Calm, sunlit seating designed for relaxed patient and family visits.",
            icon = Icons.Outlined.Weekend,
            imageRes = R.drawable.img_hero_clinic_1798614352718,
        ),
        FacilityItem(
            id = "fac_rooms",
            title = "Modern Consultation Rooms",
            description = "Private, well-lit consultation spaces prioritising dignity and clear conversation.",
            icon = Icons.Outlined.MeetingRoom,
            imageRes = R.drawable.img_doctor_consultation_1798614353755,
        ),
        FacilityItem(
            id = "fac_clean",
            title = "Clean Environment",
            description = "Maintained hygiene protocols across reception, corridors, and exam rooms.",
            icon = Icons.Outlined.CleanHands,
        ),
        FacilityItem(
            id = "fac_assist",
            title = "Patient Assistance",
            description = "Courteous front-desk team ready to guide visitors with enquiries and directions.",
            icon = Icons.Outlined.SupportAgent,
        ),
        FacilityItem(
            id = "fac_equip",
            title = "Medical Equipment",
            description = "Well-maintained clinical tools supporting routine vitals and examinations.",
            icon = Icons.Outlined.Biotech,
            imageRes = R.drawable.img_medical_equipment_1798614354249,
        ),
        FacilityItem(
            id = "fac_reception",
            title = "Reception Desk",
            description = "Welcoming check-in desk offering clear fee information and direct assistance.",
            icon = Icons.Outlined.Desk,
        ),
        FacilityItem(
            id = "fac_access",
            title = "Accessible Facilities",
            description = "Step-free ramp entry and easy corridor flow for seniors and mobility aids.",
            icon = Icons.Outlined.Accessible,
            imageRes = R.drawable.img_clinic_exterior_1798614354662,
        ),
    )

    val galleryItems = listOf(
        GalleryItem(
            id = "gal_exterior",
            title = "Clinic Exterior",
            category = "Exterior",
            caption = "Modern glass-and-limestone exterior with accessible step-free entry ramp.",
            imageRes = R.drawable.img_clinic_exterior_1798614354662,
        ),
        GalleryItem(
            id = "gal_reception",
            title = "Reception Area",
            category = "Reception",
            caption = "Bright, welcoming reception desk with calm natural lighting.",
            imageRes = R.drawable.img_hero_clinic_1798614352718,
        ),
        GalleryItem(
            id = "gal_waiting",
            title = "Waiting Area",
            category = "Waiting Lounge",
            caption = "Comfortable lounge seating overlooking lush greenery for relaxed visits.",
            imageRes = R.drawable.img_hero_clinic_1798614352718,
        ),
        GalleryItem(
            id = "gal_consult",
            title = "Doctor Consultation Room",
            category = "Consultation",
            caption = "Private, sunlit consultation suite built for unhurried doctor-patient conversations.",
            imageRes = R.drawable.img_doctor_consultation_1798614353755,
        ),
        GalleryItem(
            id = "gal_equip",
            title = "Medical Equipment",
            category = "Diagnostics",
            caption = "Spotless examination room equipped for vitals, blood pressure, and checkups.",
            imageRes = R.drawable.img_medical_equipment_1798614354249,
        ),
        GalleryItem(
            id = "gal_interior",
            title = "Clinic Interior",
            category = "Interior",
            caption = "Accessible walkways and clean architectural styling throughout.",
            imageRes = R.drawable.img_clinic_exterior_1798614354662,
        ),
    )

    val sampleReviews = listOf(
        SampleReview(
            id = "rev_1",
            patientName = "Ananya S. (Sample)",
            rating = 5,
            visitTag = "Sample Demo Review • General Consultation",
            text = "Demo review illustrating how verified patient feedback about Dr. Arjun Sharma's calm approach, clean lobby, and clear consultation fee communication appears here.",
        ),
        SampleReview(
            id = "rev_2",
            patientName = "Vikram M. (Sample)",
            rating = 5,
            visitTag = "Sample Demo Review • Diabetes Consultation",
            text = "Sample demo card showcasing how structured lab review visits and helpful WhatsApp reception enquiries are presented to prospective patients.",
        ),
        SampleReview(
            id = "rev_3",
            patientName = "Priya R. (Sample)",
            rating = 5,
            visitTag = "Sample Demo Review • Senior Consultation",
            text = "Sample entry — replace this card exclusively with genuine, verified patient reviews collected with permission before live launch.",
        ),
    )

    val aiQuickPrompts = listOf(
        "Which doctor should I enquire about for diabetes?",
        "Show consultation fees & doctor timings",
        "What is included in a general health checkup?",
        "Give me clinic address & phone number",
        "How should I prepare for a blood pressure visit?",
    )

    fun buildAiSystemInstruction(): String = buildString {
        appendLine("You are the friendly, concise, helpful AI Clinic Assistant for ${profile.clinicName} (established ${profile.establishedYear}).")
        appendLine("Answer strictly in a calm, trustworthy, easy-to-read tone suitable for patients visiting the clinic's mobile demo app.")
        appendLine()
        appendLine("CLINIC DETAILS (DEMO DATA):")
        appendLine("- Name: ${profile.clinicName}")
        appendLine("- Address: ${profile.address}")
        appendLine("- Phone & WhatsApp: ${profile.phoneNumberDisplay}")
        appendLine("- Email: ${profile.emailAddress}")
        appendLine("- Hours: Mon–Sat 09:00 AM – 01:30 PM & 04:30 PM – 08:30 PM; Sunday 10:00 AM – 01:00 PM (Enquiry Recommended)")
        appendLine()
        appendLine("OUR DOCTORS (DEMO PROFILES):")
        doctors.forEach { d ->
            appendLine("- ${d.name} | ${d.qualification} | ${d.specialization} | ${d.experience} | Fee: ${d.feeRupees} | Timings: ${d.consultationTimings} | Languages: ${d.languages} | Expertise: ${d.expertiseTags.joinToString(", ")}")
        }
        appendLine()
        appendLine("SERVICES:")
        appendLine(services.joinToString(", ") { it.name })
        appendLine()
        appendLine("IMPORTANT RULES:")
        appendLine("1. Never diagnose diseases, prescribe medications, or confirm appointments/doctor availability.")
        appendLine("2. Always encourage direct enquiries via Call or WhatsApp (${profile.phoneNumberDisplay}) for timings and consultations.")
        appendLine("3. For emergency symptoms (chest pain, breathing trouble, severe bleeding, stroke signs), immediately advise calling 108/112 or visiting the nearest hospital emergency department.")
        appendLine("4. Keep replies warm, well-structured, and under 140 words unless detailed info is requested.")
    }

    fun enquiryForDoctor(doctor: DoctorProfile): EnquiryPayload = EnquiryPayload(
        doctorName = doctor.name,
        specialization = doctor.specialization,
        consultationType = doctor.consultationType,
        displayedFee = doctor.feeRupees,
        doctorPhotoRes = doctor.photoRes,
        doctorExperience = "${doctor.qualification} • ${doctor.experience}",
        whatsappMessage = "Hello, I visited the ${profile.clinicName} app and would like to enquire about a consultation with ${doctor.name} (${doctor.specialization}). Please share the consultation timings and further details. Thank you.",
    )

    fun enquiryForTier(tier: ConsultationTier): EnquiryPayload {
        val matchingDoc = doctors.firstOrNull { it.name == tier.doctorReference }
        return EnquiryPayload(
            doctorName = tier.doctorReference,
            specialization = tier.subtitle.substringBefore(" —"),
            consultationType = tier.title,
            displayedFee = tier.feeRupees,
            doctorPhotoRes = matchingDoc?.photoRes,
            doctorExperience = matchingDoc?.let { "${it.qualification} • ${it.experience}" },
            whatsappMessage = "Hello, I visited the ${profile.clinicName} app and would like to enquire about a ${tier.title} with ${tier.doctorReference}. Please share the consultation timings and further details. Thank you.",
        )
    }

    fun enquiryForService(service: MedicalService): EnquiryPayload {
        val matchingDoc = when {
            service.suggestedFee == "₹700" -> doctors.getOrNull(1)
            service.suggestedFee == "₹800" -> doctors.getOrNull(2)
            else -> doctors.firstOrNull()
        }
        return EnquiryPayload(
            doctorName = matchingDoc?.name ?: "Dr. Arjun Sharma",
            specialization = service.name,
            consultationType = service.suggestedTier,
            displayedFee = service.suggestedFee,
            doctorPhotoRes = matchingDoc?.photoRes,
            doctorExperience = matchingDoc?.let { "${it.qualification} • ${it.experience}" },
            whatsappMessage = "Hello, I visited the ${profile.clinicName} app and would like to enquire about ${service.name} with ${matchingDoc?.name ?: "a doctor"}. Please share the consultation timings and further details. Thank you.",
        )
    }

    fun generalEnquiry(): EnquiryPayload {
        val lead = doctors.first()
        return EnquiryPayload(
            doctorName = lead.name,
            specialization = "General & Specialist Care",
            consultationType = "General Consultation",
            displayedFee = "₹500",
            doctorPhotoRes = lead.photoRes,
            doctorExperience = "${lead.qualification} • ${lead.experience}",
            whatsappMessage = "Hello, I visited the ${profile.clinicName} app and would like to enquire about consultation timings and further details. Thank you.",
        )
    }

    const val GENERAL_WHATSAPP_MESSAGE =
        "Hello, I visited the SereneCare Clinic app and would like to know more about your medical services."
}
