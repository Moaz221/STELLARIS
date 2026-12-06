package com.example.myapplication.core.icon

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager

/**
 * أيقونة التطبيق: بقت أيقونة واحدة ثابتة.
 *
 * قبل كده كنا بنبدّل أيقونة الـlauncher مع حالة المريض عن طريق activity-alias، وده كان بيعمل
 * مشكلتين: كل تغيير حالة كان بيسيب أيقونة زيادة على الشاشة، وتعطيل الـalias اللي التطبيق شغال
 * منه كان بيقفل التطبيق في وش المستخدم. عشان كده بقى فيه أيقونة واحدة بس، والكود هنا دوره
 * إنه ينضّف أي أيقونات زيادة اتعملت قبل كده.
 */
object AppIconSwitcher {
    private val aliases = mapOf(
        "EARLY_DETECTION" to ".IconEarly",
        "UNDER_EVALUATION" to ".IconEvaluation",
        "DIAGNOSED" to ".IconDiagnosed"
    )
    private const val DEFAULT = ".IconDefault"
    private const val PKG = "com.example.myapplication"

    /**
     * Leaves exactly one enabled launcher entry.
     *
     * [runningAlias] is the component the app was launched from. It is never disabled while the
     * app is running, because Android finishes the activity whose component gets disabled. If it
     * is an old journey alias, the default icon is enabled next to it for this session only, and
     * the old one disappears the next time the app is opened from the default icon.
     */
    fun cleanup(context: Context, runningAlias: String?) {
        try {
            val pm = context.packageManager
            val keep = runningAlias?.substringAfterLast('.')
            val runningIsDefault = keep == null || keep == DEFAULT.substring(1)

            setState(pm, DEFAULT, PackageManager.COMPONENT_ENABLED_STATE_ENABLED)

            aliases.values.forEach { alias ->
                val aliasSimple = alias.substringAfterLast('.')
                val shouldDisable = if (runningIsDefault) true else aliasSimple != keep
                if (shouldDisable) {
                    setState(pm, alias, PackageManager.COMPONENT_ENABLED_STATE_DISABLED)
                }
            }
        } catch (_: Exception) {
        }
    }

    private fun setState(pm: PackageManager, alias: String, state: Int) {
        val cn = ComponentName(PKG, PKG + alias)
        if (pm.getComponentEnabledSetting(cn) != state) {
            pm.setComponentEnabledSetting(cn, state, PackageManager.DONT_KILL_APP)
        }
    }
}
