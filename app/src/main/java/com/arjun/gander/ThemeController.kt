package com.arjun.gander

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.material.color.DynamicColors

/**
 * Applies Vellum's Material You dynamic color palette, night mode, and optional pure-black AMOLED
 * overlay without any extra permissions or dependencies.
 */
internal object ThemeController {

    fun applyNightMode(context: Context) {
        val mode = when (Settings.themeMode(context)) {
            Settings.ThemeMode.SYSTEM -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            Settings.ThemeMode.LIGHT -> AppCompatDelegate.MODE_NIGHT_NO
            Settings.ThemeMode.DARK -> AppCompatDelegate.MODE_NIGHT_YES
        }
        if (AppCompatDelegate.getDefaultNightMode() != mode) {
            AppCompatDelegate.setDefaultNightMode(mode)
        }
    }

    fun applyToActivity(activity: Activity) {
        applyNightMode(activity)
        if (Settings.dynamicColor(activity)) {
            DynamicColors.applyToActivityIfAvailable(activity)
        }
        if (Settings.amoledDark(activity) && isNight(activity)) {
            activity.theme.applyStyle(R.style.ThemeOverlay_Vellum_Amoled, true)
        }
    }

    private fun isNight(context: Context): Boolean {
        val mask = context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        return mask == Configuration.UI_MODE_NIGHT_YES
    }
}
