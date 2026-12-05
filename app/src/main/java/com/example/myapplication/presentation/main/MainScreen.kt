package com.example.myapplication.presentation.main

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import kotlinx.coroutines.launch
import com.example.myapplication.presentation.assistant.ShareWithAi
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import com.example.myapplication.presentation.assistant.AssistantFlow
import com.example.myapplication.presentation.care.CareJourneyScreen
import com.example.myapplication.presentation.symptoms.SymptomTrackerScreen
import com.example.myapplication.presentation.education.EducationHubScreen
import com.example.myapplication.presentation.home.HomeScreen
import com.example.myapplication.presentation.myhealth.MyHealthScreen
import com.example.myapplication.presentation.profile.ProfileScreen
import com.example.myapplication.presentation.questions.DoctorQuestionsScreen
import com.example.myapplication.presentation.risk.RiskAssessmentScreen
import com.example.myapplication.presentation.vision.VisionLabScreen

sealed class MainTab(
    val index: Int,
    val titleRes: Int,
    val icon: ImageVector
) {
    data object Home : MainTab(
        index = 0,
        titleRes = R.string.nav_home,
        icon = Icons.Default.Home
    )

    data object Health : MainTab(
        index = 1,
        titleRes = R.string.nav_health,
        icon = Icons.Default.Favorite
    )

    /**
     * تاب المساعد بيفضل في الـ Bottom Bar، بس الضغط عليه مبيغيّرش التاب:
     * بيفتح شاشة الشات كـ Overlay كاملة من غير الـ Navbar (OverlayScreen.ASSISTANT).
     */
    data object Assistant : MainTab(
        index = 2,
        titleRes = R.string.nav_assistant,
        icon = Icons.Default.AutoAwesome
    )

    data object Care : MainTab(
        index = 3,
        titleRes = R.string.nav_care,
        icon = Icons.Default.MedicalServices
    )

    data object Profile : MainTab(
        index = 4,
        titleRes = R.string.nav_profile,
        icon = Icons.Default.Person
    )
}

enum class OverlayScreen {
    NONE,
    VISION_LAB,
    RISK_ASSESSMENT,
    DOCTOR_QUESTIONS,
    EDUCATION_HUB,
    SYMPTOMS_TRACKER,
    RECORDS,
    ASSISTANT,
    PRIVACY_POLICY,
    HOW_TO_USE
}

private val mainTabs = listOf(
    MainTab.Home,
    MainTab.Health,
    MainTab.Assistant,
    MainTab.Care,
    MainTab.Profile
)

@Composable
fun MainScreen(
    onToggleTheme: () -> Unit = {},
    onToggleLanguage: () -> Unit = {},
    onSignOut: () -> Unit = {}
) {
    // Save simple values instead of the MainTab objects.
    var selectedTabIndex by rememberSaveable {
        mutableStateOf(MainTab.Home.index)
    }

    var activeOverlayName by rememberSaveable {
        mutableStateOf(OverlayScreen.NONE.name)
    }

    val selectedTab = mainTabs.firstOrNull {
        it.index == selectedTabIndex
    } ?: MainTab.Home

    val activeOverlay = OverlayScreen.entries.firstOrNull {
        it.name == activeOverlayName
    } ?: OverlayScreen.NONE

    val stateHolder = rememberSaveableStateHolder()

    val closeOverlay: () -> Unit = {
        activeOverlayName = OverlayScreen.NONE.name
    }

    val openOverlay: (OverlayScreen) -> Unit = { screen ->
        activeOverlayName = screen.name
    }

    val widgetTarget = com.example.myapplication.LaunchTarget.overlay
    androidx.compose.runtime.LaunchedEffect(widgetTarget) {
        val t = com.example.myapplication.LaunchTarget.overlay
        if (t != null) {
            com.example.myapplication.LaunchTarget.overlay = null
            runCatching { OverlayScreen.valueOf(t) }.getOrNull()?.let { openOverlay(it) }
        }
    }

    BackHandler(
        enabled = activeOverlay != OverlayScreen.NONE ||
                selectedTab != MainTab.Home
    ) {
        if (activeOverlay != OverlayScreen.NONE) {
            closeOverlay()
        } else {
            selectedTabIndex = MainTab.Home.index
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        if (activeOverlay == OverlayScreen.NONE) {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    com.example.myapplication.presentation.home.GlowBottomBar(
                        selectedIndex = selectedTabIndex,
                        onSelect = { index ->
                            if (index == MainTab.Assistant.index) {
                                // الشات شاشة كاملة من غير Navbar، والتاب الحالي يفضل زي ما هو
                                // عشان الرجوع يودّي المستخدم لنفس المكان.
                                openOverlay(OverlayScreen.ASSISTANT)
                            } else {
                                selectedTabIndex = index
                            }
                        }
                    )
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .consumeWindowInsets(innerPadding)
                ) {
                    stateHolder.SaveableStateProvider(
                        key = "main_tab_${selectedTab.index}"
                    ) {
                        MainTabContent(
                            selectedTab = selectedTab,
                            onOpenOverlay = openOverlay,
                            onOpenHealth = {
                                selectedTabIndex = MainTab.Health.index
                            },
                            onOpenCare = {
                                selectedTabIndex = MainTab.Care.index
                            },
                            onToggleTheme = onToggleTheme,
                            onToggleLanguage = onToggleLanguage,
                            onSignOut = onSignOut
                        )
                    }
                }
            }
        } else {
            stateHolder.SaveableStateProvider(
                key = "overlay_${activeOverlay.name}"
            ) {
                val shareScope = androidx.compose.runtime.rememberCoroutineScope()
                val shareContext = androidx.compose.ui.platform.LocalContext.current
                Box(Modifier.fillMaxSize()) {
                    // Keep overlay screens below the status bar (clock/battery). The assistant handles its own insets.
                    Box(
                        if (activeOverlay == OverlayScreen.ASSISTANT) Modifier.fillMaxSize()
                        else Modifier.fillMaxSize().statusBarsPadding().consumeWindowInsets(androidx.compose.foundation.layout.WindowInsets.statusBars)
                    ) {
                        OverlayContent(
                            screen = activeOverlay,
                            onBack = closeOverlay,
                            onOpenOverlayFromInfo = openOverlay,
                            onAskAssistant = { text ->
                                ShareWithAi.pending = text
                                openOverlay(OverlayScreen.ASSISTANT)
                            }
                        )
                    }
                    val kind = activeOverlay
                    if (kind == OverlayScreen.SYMPTOMS_TRACKER || kind == OverlayScreen.RISK_ASSESSMENT ||
                        kind == OverlayScreen.DOCTOR_QUESTIONS || kind == OverlayScreen.RECORDS
                    ) {
                        com.example.myapplication.core.ui.ShareWithAssistantButton(
                            bubble = when (kind) {
                                OverlayScreen.SYMPTOMS_TRACKER -> com.example.myapplication.core.ui.loc("Send me your symptoms and ask me about them", "ابعتلي أعراضك واسألني عنها")
                                OverlayScreen.RISK_ASSESSMENT -> com.example.myapplication.core.ui.loc("Send me your risk result and ask me about it", "ابعتلي نتيجة تقييم المخاطر واسألني عنها")
                                OverlayScreen.DOCTOR_QUESTIONS -> com.example.myapplication.core.ui.loc("Send me your questions and I will help you prepare", "ابعتلي أسئلتك وأنا أساعدك تجهز لزيارة الدكتور")
                                else -> com.example.myapplication.core.ui.loc("Send me your records and ask me about them", "ابعتلي سجلاتك واسألني عنها")
                            },
                            onClick = {
                                shareScope.launch {
                                    val text = when (kind) {
                                        OverlayScreen.SYMPTOMS_TRACKER -> ShareWithAi.symptoms()
                                        OverlayScreen.RISK_ASSESSMENT -> ShareWithAi.risk()
                                        OverlayScreen.DOCTOR_QUESTIONS -> ShareWithAi.questions()
                                        else -> ShareWithAi.records()
                                    }
                                    if (text == null) {
                                        android.widget.Toast.makeText(
                                            shareContext,
                                            shareContext.getString(R.string.share_ai_nothing),
                                            android.widget.Toast.LENGTH_LONG
                                        ).show()
                                    } else {
                                        ShareWithAi.pending = text
                                        openOverlay(OverlayScreen.ASSISTANT)
                                    }
                                }
                            },
                            modifier = Modifier
                                .align(androidx.compose.ui.Alignment.BottomEnd)
                                .navigationBarsPadding()
                                .padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StellarisBottomBar(
    selectedTab: MainTab,
    onTabSelected: (MainTab) -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(
                start = 12.dp,
                end = 12.dp,
                top = 8.dp,
                bottom = 10.dp
            )
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = colors.surface,
            tonalElevation = 3.dp,
            shadowElevation = 8.dp,
            border = BorderStroke(
                width = 1.dp,
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        colors.primary.copy(alpha = 0.30f),
                        colors.onSurface.copy(alpha = 0.08f),
                        colors.secondary.copy(alpha = 0.25f)
                    )
                )
            )
        ) {
            NavigationBar(
                containerColor = Color.Transparent,
                contentColor = colors.onSurface,
                tonalElevation = 0.dp,

                // The outer container handles system navigation insets.
                windowInsets = WindowInsets(0, 0, 0, 0)
            ) {
                mainTabs.forEach { tab ->
                    val isSelected = selectedTab == tab
                    val title = stringResource(tab.titleRes)

                    val accentColor =
                        if (tab == MainTab.Assistant) {
                            colors.secondary
                        } else {
                            colors.primary
                        }

                    val iconScale by animateFloatAsState(
                        targetValue = if (isSelected) 1.12f else 1f,
                        animationSpec = tween(durationMillis = 180)
                    )

                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            if (!isSelected) {
                                onTabSelected(tab)
                            }
                        },
                        alwaysShowLabel = true,
                        icon = {
                            Box(
                                modifier = Modifier.size(28.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                if (tab == MainTab.Assistant) {
                                    com.example.myapplication.core.ui.RobotFace(Modifier.size(30.dp))
                                } else
                                Icon(
                                    imageVector = tab.icon,

                                    // The label already provides the tab name.
                                    contentDescription = null,

                                    modifier = Modifier
                                        .size(23.dp)
                                        .graphicsLayer {
                                            scaleX = iconScale
                                            scaleY = iconScale
                                        }
                                )
                            }
                        },
                        label = {
                            Text(
                                text = title,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) {
                                    FontWeight.SemiBold
                                } else {
                                    FontWeight.Normal
                                },
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = accentColor,
                            selectedTextColor = accentColor,
                            unselectedIconColor = colors.onSurfaceVariant,
                            unselectedTextColor = colors.onSurfaceVariant,
                            indicatorColor = accentColor.copy(alpha = 0.14f)
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun MainTabContent(
    selectedTab: MainTab,
    onOpenOverlay: (OverlayScreen) -> Unit,
    onOpenHealth: () -> Unit,
    onOpenCare: () -> Unit,
    onToggleTheme: () -> Unit,
    onToggleLanguage: () -> Unit,
    onSignOut: () -> Unit
) {
    when (selectedTab) {
        MainTab.Home -> {
            HomeScreen(
                onNavigateToVisionLab = {
                    onOpenOverlay(OverlayScreen.VISION_LAB)
                },
                onNavigateToSymptoms = {
                    onOpenOverlay(OverlayScreen.SYMPTOMS_TRACKER)
                },
                onNavigateToRecords = { onOpenOverlay(OverlayScreen.RECORDS) },
                onNavigateToQuestions = {
                    onOpenOverlay(OverlayScreen.DOCTOR_QUESTIONS)
                },
                onNavigateToScreeningGuide = {
                    onOpenOverlay(OverlayScreen.RISK_ASSESSMENT)
                },
                onToggleTheme = onToggleTheme,
                onToggleLanguage = onToggleLanguage,
                onOpenNotifications = onOpenCare
            )
        }

        MainTab.Health -> {
            MyHealthScreen(
                onNavigateToRecords = { onOpenOverlay(OverlayScreen.RECORDS) },
                onNavigateToSymptoms = {
                    onOpenOverlay(OverlayScreen.SYMPTOMS_TRACKER)
                },
                onNavigateToRiskAssessment = {
                    onOpenOverlay(OverlayScreen.RISK_ASSESSMENT)
                },
                onNavigateToScreening = {
                    onOpenOverlay(OverlayScreen.RISK_ASSESSMENT)
                },
                onNavigateToQuestions = {
                    onOpenOverlay(OverlayScreen.DOCTOR_QUESTIONS)
                },
                onNavigateToEducation = {
                    onOpenOverlay(OverlayScreen.EDUCATION_HUB)
                },
                onNavigateToMedications = onOpenCare,
                onNavigateToSideEffects = onOpenCare,
                onNavigateToAppointments = onOpenCare,
                onNavigateToTimeline = onOpenCare
            )
        }

        // مبيتعرضش هنا: الضغط على التاب بيفتح OverlayScreen.ASSISTANT بدل ما يغيّر التاب
        MainTab.Assistant -> Unit

        MainTab.Care -> {
            val shareScope = androidx.compose.runtime.rememberCoroutineScope()
            val shareCtx = androidx.compose.ui.platform.LocalContext.current
            CareJourneyScreen(
                onOpenQuestions = { onOpenOverlay(OverlayScreen.DOCTOR_QUESTIONS) },
                onOpenRecords = { onOpenOverlay(OverlayScreen.RECORDS) },
                onOpenEducation = { onOpenOverlay(OverlayScreen.EDUCATION_HUB) },
                onShareSummary = {
                    shareScope.launch {
                        val text = ShareWithAi.careSummary()
                        if (text == null) {
                            android.widget.Toast.makeText(shareCtx, shareCtx.getString(R.string.share_ai_nothing), android.widget.Toast.LENGTH_LONG).show()
                        } else {
                            val i = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                                type = "text/plain"; putExtra(android.content.Intent.EXTRA_TEXT, text)
                            }
                            shareCtx.startActivity(android.content.Intent.createChooser(i, null).addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK))
                        }
                    }
                }
            )
        }

        MainTab.Profile -> {
            val profile = remember { com.example.myapplication.data.model.currentUserProfile() }
            val ctx = androidx.compose.ui.platform.LocalContext.current
            var shownName by remember { mutableStateOf(profile.name) }
            var editing by remember { mutableStateOf(false) }
            var draftName by remember { mutableStateOf(profile.name) }
            ProfileScreen(
                userName = shownName,
                userEmail = profile.email,
                onSignOut = onSignOut,
                onToggleTheme = onToggleTheme,
                onToggleLanguage = onToggleLanguage,
                onEditProfile = { draftName = shownName; editing = true },
                onOpenSettings = {
                    ctx.startActivity(
                        android.content.Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
                            .setData(android.net.Uri.fromParts("package", ctx.packageName, null))
                            .addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
                    )
                },
                onNavigateToDesignPreview = {
                    onOpenOverlay(OverlayScreen.RECORDS)
                },
                onPrivacy = { onOpenOverlay(OverlayScreen.PRIVACY_POLICY) },
                onHelp = { onOpenOverlay(OverlayScreen.HOW_TO_USE) }
            )
            if (editing) {
                com.example.myapplication.core.ui.FullScreenForm(
                    title = com.example.myapplication.core.ui.loc("Edit profile", "تعديل الحساب"),
                    onClose = { editing = false }
                ) {
                    com.example.myapplication.core.ui.AppField(draftName, { draftName = it }, singleLine = true,
                        label = com.example.myapplication.core.ui.loc("Display name", "الاسم"))
                    com.example.myapplication.core.ui.AppPrimaryButton(
                        text = com.example.myapplication.core.ui.loc("Save", "حفظ"),
                        enabled = draftName.isNotBlank(),
                        onClick = {
                            val n = draftName.trim()
                            val u = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser
                            u?.updateProfile(com.google.firebase.auth.userProfileChangeRequest { displayName = n })
                            shownName = n
                            editing = false
                        }
                    )
                    com.example.myapplication.core.ui.AppSecondaryButton(
                        com.example.myapplication.core.ui.loc("Cancel", "إلغاء"), { editing = false })
                }
            }
        }
    }
}

@Composable
private fun OverlayContent(
    screen: OverlayScreen,
    onBack: () -> Unit,
    onOpenOverlayFromInfo: (OverlayScreen) -> Unit = {},
    onAskAssistant: (String) -> Unit = {}
) {
    when (screen) {
        OverlayScreen.VISION_LAB -> {
            VisionLabScreen(onBack = onBack)
        }

        OverlayScreen.RISK_ASSESSMENT -> {
            RiskAssessmentScreen(onBack = onBack, onAskAssistant = onAskAssistant)
        }

        OverlayScreen.DOCTOR_QUESTIONS -> {
            DoctorQuestionsScreen(onBack = onBack)
        }

        OverlayScreen.EDUCATION_HUB -> {
            EducationHubScreen(onBack = onBack)
        }

        OverlayScreen.SYMPTOMS_TRACKER -> {
            SymptomTrackerScreen(onBack = onBack)
        }

        OverlayScreen.RECORDS -> {
            com.example.myapplication.presentation.records.MedicalRecordsScreen(onNavigateBack = onBack)
        }

        OverlayScreen.ASSISTANT -> {
            AssistantFlow(onBack = onBack)
        }

        OverlayScreen.PRIVACY_POLICY -> com.example.myapplication.presentation.info.PrivacyPolicyScreen(onBack = onBack)
        OverlayScreen.HOW_TO_USE -> com.example.myapplication.presentation.info.HowToUseScreen(onBack = onBack, onOpen = onOpenOverlayFromInfo)
        OverlayScreen.NONE -> Unit
    }
}