package com.imr.reqestra.ads

import android.app.Activity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.google.android.gms.ads.MobileAds
import com.google.android.ump.ConsentInformation
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.UserMessagingPlatform

/** Only the SDK's consent state is used. Never receives workspace or request data. */
internal class AdConsentController(private val activity: Activity) {
    private val consent = UserMessagingPlatform.getConsentInformation(activity)
    private var initializing = false
    private var initialized = false
    private var formOpen = false
    var adsReady by mutableStateOf(false)
        private set
    var privacyOptionsRequired by mutableStateOf(false)
        private set

    private fun active() = !activity.isFinishing && !activity.isDestroyed

    fun start() {
        consent.requestConsentInfoUpdate(
            activity, ConsentRequestParameters.Builder().build(),
            {
                if (active()) {
                    privacyOptionsRequired = consent.privacyOptionsRequirementStatus ==
                        ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED
                    formOpen = true
                    UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity) {
                        formOpen = false
                        refresh()
                    }
                }
            },
            { refresh() },
        )
    }

    fun showPrivacyOptions() {
        if (!active() || !privacyOptionsRequired || formOpen) return
        formOpen = true
        adsReady = false
        UserMessagingPlatform.showPrivacyOptionsForm(activity) {
            formOpen = false
            refresh()
        }
    }

    private fun refresh() {
        if (!active()) return
        privacyOptionsRequired = consent.privacyOptionsRequirementStatus ==
            ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED
        if (!consent.canRequestAds() || formOpen) {
            adsReady = false
            return
        }
        if (initialized) {
            adsReady = true
            return
        }
        if (initializing) return
        initializing = true
        Thread {
            try {
                MobileAds.initialize(activity.applicationContext) {
                    activity.runOnUiThread {
                        initializing = false
                        initialized = true
                        if (active()) refresh()
                    }
                }
            } catch (_: Exception) {
                activity.runOnUiThread { initializing = false; adsReady = false }
            }
        }.start()
    }
}
