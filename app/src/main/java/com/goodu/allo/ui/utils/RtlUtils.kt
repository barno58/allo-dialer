package com.goodu.allo.ui.utils

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.goodu.allo.utils.LocaleHelper

/**
 * دالة تعدل الحشوات حسب اتجاه اللغة
 */
@Composable
fun Modifier.rtlPadding(
    start: Dp = 0.dp,
    top: Dp = 0.dp,
    end: Dp = 0.dp,
    bottom: Dp = 0.dp
): Modifier {
    val isRtl = LocaleHelper.isRtl(LocalContext.current)
    return this.padding(
        start = if (isRtl) end else start,
        top = top,
        end = if (isRtl) start else end,
        bottom = bottom
    )
}

/**
 * دالة تعدل الحشوات الجانبية حسب اتجاه اللغة
 */
@Composable
fun horizontalPadding(
    start: Dp = 0.dp,
    end: Dp = 0.dp
): PaddingValues {
    val isRtl = LocaleHelper.isRtl(LocalContext.current)
    return PaddingValues(
        start = if (isRtl) end else start,
        end = if (isRtl) start else end
    )
}

/**
 * دالة تعدل اتجاه التخطيط حسب اللغة
 */
@Composable
fun getLayoutDirection(): LayoutDirection {
    return if (LocaleHelper.isRtl(LocalContext.current)) {
        LayoutDirection.Rtl
    } else {
        LayoutDirection.Ltr
    }
}

/**
 * دالة تعدل محاذاة النص حسب اللغة
 */
@Composable
fun getTextAlignment() = if (LocaleHelper.isRtl(LocalContext.current)) {
    TextAlign.Start
} else {
    TextAlign.End
}