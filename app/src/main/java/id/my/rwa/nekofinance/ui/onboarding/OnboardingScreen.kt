package id.my.rwa.nekofinance.ui.onboarding

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import id.my.rwa.nekofinance.R
import id.my.rwa.nekofinance.ui.components.KawaiiButton
import id.my.rwa.nekofinance.ui.components.SparkleDecor
import id.my.rwa.nekofinance.ui.theme.BgScreen
import id.my.rwa.nekofinance.ui.theme.InputBorder
import id.my.rwa.nekofinance.ui.theme.Primary
import id.my.rwa.nekofinance.ui.theme.TextLink
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(navController: NavController) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val context = LocalContext.current
    val viewModel: OnboardingViewModel = viewModel(
        factory = OnboardingViewModelFactory(context.applicationContext),
    )
    val scope = rememberCoroutineScope()

    Scaffold(containerColor = BgScreen) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
            ) { page ->
                OnboardingPage(page = page)
            }

            OnboardingBottomSection(
                pagerState = pagerState,
                onLoginClick = {
                    scope.launch {
                        viewModel.markOnboardingDone()
                        navController.navigate("login") {
                            popUpTo("onboarding") { inclusive = true }
                        }
                    }
                },
            )
        }
    }
}

@Composable
fun OnboardingPage(page: Int) {
    val (mascotRes, title, subtitle) = when (page) {
        0 -> Triple(
            R.drawable.neko_happy,
            "Selamat Datang di NekoFinance",
            "Catat keuanganmu dengan mudah dan menyenangkan bersama Neko!",
        )
        1 -> Triple(
            R.drawable.neko_curious,
            "Catat Setiap Pengeluaran",
            "Pantau ke mana uangmu pergi setiap hari. Kategorikan, analisis, dan ambil kendali.",
        )
        else -> Triple(
            R.drawable.neko_celebrate,
            "Kumpulkan Poin & Naik Level",
            "Setiap transaksi yang kamu catat memberikan poin. Capai streak dan raih milestone!",
        )
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        if (page == 2) {
            SparkleDecor(modifier = Modifier.fillMaxSize())
        }

        val scale by animateFloatAsState(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow,
            ),
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Image(
                painter = painterResource(mascotRes),
                contentDescription = null,
                modifier = Modifier
                    .height(190.dp)
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                    },
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                title,
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                subtitle,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
fun PagerDotIndicator(pagerState: PagerState) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        repeat(3) { index ->
            val isActive = pagerState.currentPage == index
            Box(
                modifier = Modifier
                    .size(if (isActive) 8.dp else 6.dp)
                    .clip(CircleShape)
                    .background(if (isActive) Primary else InputBorder)
                    .animateContentSize(),
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingBottomSection(
    pagerState: PagerState,
    onLoginClick: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val ctaLabel = when (pagerState.currentPage) {
        2 -> "Mulai Sekarang"
        1 -> "Lanjut"
        else -> "Mulai"
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
            .padding(horizontal = 28.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        PagerDotIndicator(pagerState = pagerState)

        KawaiiButton(
            text = ctaLabel,
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                if (pagerState.currentPage < 2) {
                    scope.launch {
                        pagerState.animateScrollToPage(pagerState.currentPage + 1)
                    }
                } else {
                    onLoginClick()
                }
            },
        )

        Row {
            Text("Sudah punya akun? ", style = MaterialTheme.typography.labelSmall)
            Text(
                "Login",
                style = MaterialTheme.typography.labelMedium.copy(color = TextLink),
                modifier = Modifier.clickable { onLoginClick() },
            )
        }
    }
}
