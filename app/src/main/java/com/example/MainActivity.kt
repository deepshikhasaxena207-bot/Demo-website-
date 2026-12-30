package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.ClinicSection
import com.example.model.DemoClinicRepository
import com.example.model.EnquiryPayload
import com.example.model.MedicalService
import com.example.ui.components.ClinicAiAssistantOverlay
import com.example.ui.components.ConsultationEnquiryPopup
import com.example.ui.components.FloatingWhatsAppButton
import com.example.ui.components.GalleryLightbox
import com.example.ui.components.NavigationMenuSheet
import com.example.ui.components.ServiceDetailSheet
import com.example.ui.components.StickyClinicTopBar
import com.example.ui.sections.AboutSection
import com.example.ui.sections.AiAssistantSection
import com.example.ui.sections.ContactSection
import com.example.ui.sections.DemoDisclaimerStrip
import com.example.ui.sections.DoctorsSection
import com.example.ui.sections.FacilitiesSection
import com.example.ui.sections.FooterSection
import com.example.ui.sections.GallerySection
import com.example.ui.sections.HeroSection
import com.example.ui.sections.PricingSection
import com.example.ui.sections.ReviewsSection
import com.example.ui.sections.ServicesSection
import com.example.ui.theme.SereneCareTheme
import com.example.util.ClinicIntents
import com.example.util.configureAppCheck
import com.example.viewmodel.ClinicAiViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure Firebase App Check with launch intent BEFORE Compose UI, ViewModels, or AI calls
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            SereneCareTheme {
                ClinicWebsiteDemoApp()
            }
        }
    }
}

@Composable
fun ClinicWebsiteDemoApp(
    aiViewModel: ClinicAiViewModel = viewModel(),
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    val snackbarHostState = remember { SnackbarHostState() }
    val profile = remember { DemoClinicRepository.profile }
    val aiUiState by aiViewModel.uiState.collectAsStateWithLifecycle()

    var showMenuSheet by remember { mutableStateOf(false) }
    var showAiOverlay by remember { mutableStateOf(false) }
    var activeEnquiry by remember { mutableStateOf<EnquiryPayload?>(null) }
    var activeService by remember { mutableStateOf<MedicalService?>(null) }
    var lightboxIndex by remember { mutableStateOf<Int?>(null) }

    val isScrolled by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 24
        }
    }

    val showStatus: (String) -> Unit = { msg ->
        scope.launch {
            snackbarHostState.showSnackbar(msg)
        }
    }

    val openAiWithOptionalPrompt: (String?) -> Unit = { prompt ->
        showAiOverlay = true
        if (!prompt.isNullOrBlank()) {
            aiViewModel.sendMessage(prompt)
        }
    }

    // Maps navigation sections to LazyColumn item indices
    val scrollToSection: (ClinicSection) -> Unit = { section ->
        val index = when (section) {
            ClinicSection.HOME -> 0
            ClinicSection.ABOUT -> 2
            ClinicSection.DOCTORS -> 3
            ClinicSection.SERVICES -> 4
            ClinicSection.PRICING -> 5
            ClinicSection.AI_ASSISTANT -> 6
            ClinicSection.FACILITIES -> 7
            ClinicSection.GALLERY -> 8
            ClinicSection.REVIEWS -> 9
            ClinicSection.CONTACT -> 10
        }
        scope.launch {
            listState.animateScrollToItem(index)
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth >= 760.dp
        val isCompactNav = maxWidth < 1020.dp

        Scaffold(
            containerColor = Color.White,
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.padding(bottom = 136.dp),
                )
            },
        ) { _ ->
            Box(modifier = Modifier.fillMaxSize()) {
                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize(),
                ) {
                    item(key = "hero") {
                        HeroSection(
                            profile = profile,
                            isWide = isWide,
                            onExploreClinic = { scrollToSection(ClinicSection.ABOUT) },
                            onMeetDoctors = { scrollToSection(ClinicSection.DOCTORS) },
                            onContactUs = { scrollToSection(ClinicSection.CONTACT) },
                        )
                    }

                    item(key = "demo_notice") {
                        DemoDisclaimerStrip()
                    }

                    item(key = "about") {
                        AboutSection(
                            profile = profile,
                            isWide = isWide,
                        )
                    }

                    item(key = "doctors") {
                        DoctorsSection(
                            isWide = isWide,
                            onContactDoctor = { doctor ->
                                activeEnquiry = DemoClinicRepository.enquiryForDoctor(doctor)
                            },
                        )
                    }

                    item(key = "services") {
                        ServicesSection(
                            isWide = isWide,
                            onLearnMore = { service ->
                                activeService = service
                            },
                        )
                    }

                    item(key = "pricing") {
                        PricingSection(
                            isWide = isWide,
                            onEnquireTier = { tier ->
                                activeEnquiry = DemoClinicRepository.enquiryForTier(tier)
                            },
                        )
                    }

                    item(key = "ai_assistant") {
                        AiAssistantSection(
                            isWide = isWide,
                            onOpenAi = openAiWithOptionalPrompt,
                        )
                    }

                    item(key = "facilities") {
                        FacilitiesSection(isWide = isWide)
                    }

                    item(key = "gallery") {
                        GallerySection(
                            isWide = isWide,
                            onOpenLightbox = { idx -> lightboxIndex = idx },
                        )
                    }

                    item(key = "reviews") {
                        ReviewsSection(isWide = isWide)
                    }

                    item(key = "contact") {
                        ContactSection(
                            profile = profile,
                            isWide = isWide,
                            onGetDirections = {
                                ClinicIntents.openMaps(context, profile, showStatus)
                            },
                            onWhatsAppClick = {
                                ClinicIntents.openWhatsApp(
                                    context = context,
                                    profile = profile,
                                    message = DemoClinicRepository.GENERAL_WHATSAPP_MESSAGE,
                                    onStatus = showStatus,
                                )
                            },
                            onCallClick = {
                                ClinicIntents.openDialer(context, profile, showStatus)
                            },
                            onEmailClick = {
                                ClinicIntents.openEmail(context, profile, showStatus)
                            },
                        )
                    }

                    item(key = "footer") {
                        FooterSection(
                            profile = profile,
                            isWide = isWide,
                            onNavigate = scrollToSection,
                            onWhatsAppClick = {
                                ClinicIntents.openWhatsApp(
                                    context = context,
                                    profile = profile,
                                    message = DemoClinicRepository.GENERAL_WHATSAPP_MESSAGE,
                                    onStatus = showStatus,
                                )
                            },
                            onCallClick = {
                                ClinicIntents.openDialer(context, profile, showStatus)
                            },
                        )
                    }
                }

                // Sticky frosted navigation bar
                StickyClinicTopBar(
                    profile = profile,
                    isCompact = isCompactNav,
                    isScrolled = isScrolled,
                    onNavigate = scrollToSection,
                    onContactClick = {
                        activeEnquiry = DemoClinicRepository.generalEnquiry()
                    },
                    onOpenMenu = { showMenuSheet = true },
                    modifier = Modifier.align(Alignment.TopCenter),
                )

                // Floating Ask AI + WhatsApp stack (hidden during full-screen overlays)
                FloatingWhatsAppButton(
                    visible = activeEnquiry == null && lightboxIndex == null && !showAiOverlay,
                    onAskAiClick = { openAiWithOptionalPrompt(null) },
                    onClick = {
                        ClinicIntents.openWhatsApp(
                            context = context,
                            profile = profile,
                            message = DemoClinicRepository.GENERAL_WHATSAPP_MESSAGE,
                            onStatus = showStatus,
                        )
                    },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 18.dp, bottom = 18.dp),
                )
            }
        }

        if (showMenuSheet) {
            NavigationMenuSheet(
                profile = profile,
                onDismiss = { showMenuSheet = false },
                onNavigate = scrollToSection,
                onContactClick = {
                    activeEnquiry = DemoClinicRepository.generalEnquiry()
                },
            )
        }

        activeService?.let { service ->
            ServiceDetailSheet(
                service = service,
                onDismiss = { activeService = null },
                onEnquireNow = { srv ->
                    activeEnquiry = DemoClinicRepository.enquiryForService(srv)
                },
            )
        }

        GalleryLightbox(
            items = DemoClinicRepository.galleryItems,
            selectedIndex = lightboxIndex,
            onSelectIndex = { lightboxIndex = it },
            onDismiss = { lightboxIndex = null },
        )

        ConsultationEnquiryPopup(
            enquiry = activeEnquiry,
            profile = profile,
            onWhatsApp = { msg ->
                ClinicIntents.openWhatsApp(
                    context = context,
                    profile = profile,
                    message = msg,
                    onStatus = showStatus,
                )
            },
            onCall = {
                ClinicIntents.openDialer(context, profile, showStatus)
            },
            onDismiss = { activeEnquiry = null },
        )

        ClinicAiAssistantOverlay(
            visible = showAiOverlay,
            uiState = aiUiState,
            profile = profile,
            onSendMessage = { aiViewModel.sendMessage(it) },
            onRetry = { aiViewModel.retryLast() },
            onClearChat = { aiViewModel.clearChat() },
            onCallClinic = {
                ClinicIntents.openDialer(context, profile, showStatus)
            },
            onWhatsAppClinic = {
                ClinicIntents.openWhatsApp(
                    context = context,
                    profile = profile,
                    message = DemoClinicRepository.GENERAL_WHATSAPP_MESSAGE,
                    onStatus = showStatus,
                )
            },
            onDismiss = { showAiOverlay = false },
        )
    }
}
