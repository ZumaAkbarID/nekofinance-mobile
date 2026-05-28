package id.my.rwa.nekofinance.ui.theme

import androidx.compose.ui.graphics.Color

val BgScreen = Color(0xFFFEFAE0)
val BgCanvas = Color(0xFFF5A83E)
val Primary = Color(0xFFE89A0B)
val PrimaryShadow = Color(0xFFC97D00)
val TextPrimary = Color(0xFF2D1A00)
val TextSecondary = Color(0xFF6B4A1A)
val TextLink = Color(0xFFE89A0B)
val Surface = Color(0xFFFFF8DC)
val InputBg = Color(0xFFFFFFFF)
val InputBorder = Color(0xFFE8D5A0)
val NavActive = Color(0xFFE89A0B)
val NavInactive = Color(0xFF9E8060)
val ChipBg = Color(0xFFFFF3C0)
val Positive = Color(0xFF4CAF50)
val Negative = Color(0xFFF44336)
val Neutral = Color(0xFF9E8060)
val Transfer = Color(0xFF2196F3)
val Shared = Color(0xFF7B61FF)
val SharedBg = Color(0xFFEDE9FF)
val Warning = Color(0xFFFF9800)

fun transactionIconBg(type: String) = when (type) {
    "income" -> Positive.copy(alpha = 0.12f)
    "expense" -> Negative.copy(alpha = 0.12f)
    "transfer" -> Transfer.copy(alpha = 0.12f)
    "saving" -> Shared.copy(alpha = 0.12f)
    else -> Neutral.copy(alpha = 0.12f)
}

fun transactionIconColor(type: String) = when (type) {
    "income" -> Positive
    "expense" -> Negative
    "transfer" -> Transfer
    "saving" -> Shared
    else -> Neutral
}