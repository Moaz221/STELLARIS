package com.example.myapplication.core.icon

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager

/**
 * Switches the launcher icon to match the health-journey status by enabling exactly one activity-alias.
 *
 * مهم: ممنوع نعطّل الـalias اللي التطبيق فاتح بيه دلوقتي. لو عطّلناه، أندرويد بيقفل الـActivity
 * فورًا (التطبيق "بيقفل" في وش المستخدم). عشان كده بنسيب الـalias الحالي مفتوح وننضّفه أول
 * ما التطبيق يفتح تاني من الأيقونة الجديدة.
 */
object AppIconSwitcher {
    private val aliases = mapOf(
        "EARLY_DETECTION" to ".IconEarly",
        "UNDER_EVALUATION" to ".IconEvaluation",
        "DIAGNOSED" to ".IconDiagnosed"
    )
    private const val DEFAULT = ".IconDefault"
    private const val PKG = "com.example.myapplication"

    /** [keepEnabled] is the alias the app is currently running under; it is never disabled. */
    fun apply(context: Context, journey: String?, keepEnabled: String? = null) {
        try {
            val target = aliases[journey] ?: DEFAULT
            val pm = context.packageManager
            val all = aliases.values + DEFAULT
            val keep = keepEnabled?.substringAfterLast('.')

            // 1) enable the target first, so a launcher entry always exists
            setState(pm, context, target, PackageManager.COMPONENT_ENABLED_STATE_ENABLED)

            // 2) disable the others, except the alias this process is running under
            all.filter { it != target && it.substringAfterLast('.') != keep }.forEach { name ->
                setState(pm, context, name, PackageManager.COMPONENT_ENABLED_STATE_DISABLED)
            }
        } catch (_: Exception) {
        }
    }

    private fun setState(pm: PackageManager, context: Context, alias: String, state: Int) {
        val cn = ComponentName(PKG, PKG + alias)
        if (pm.getComponentEnabledSetting(cn) != state) {
            pm.setComponentEnabledSetting(cn, state, PackageManager.DONT_KILL_APP)
        }
    }
}
