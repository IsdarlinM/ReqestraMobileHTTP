package com.imr.reqestra.ads

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.imr.reqestra.BuildConfig
import com.imr.reqestra.presentation.i18n.tr

/** A single adaptive banner, separated from request editors and navigation. */
@Composable
internal fun AdaptiveAdBanner() {
    val context = LocalContext.current
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    BoxWithConstraints(Modifier.fillMaxWidth().padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center) {
        val width = maxWidth.value.toInt().coerceAtMost(728)
        if (width >= 200) {
            key(context, width) {
                var loaded by remember { mutableStateOf(false) }
                val ad = remember {
                    AdView(context).apply {
                        adUnitId = BuildConfig.ADMOB_BANNER_ID
                        setAdSize(AdSize.getLargeAnchoredAdaptiveBannerAdSize(context, width))
                        adListener = object : AdListener() {
                            override fun onAdLoaded() { loaded = true }
                            override fun onAdFailedToLoad(error: LoadAdError) { loaded = false }
                        }
                    }
                }
                DisposableEffect(ad, lifecycle) {
                    val observer = LifecycleEventObserver { _, event ->
                        when (event) {
                            Lifecycle.Event.ON_RESUME -> ad.resume()
                            Lifecycle.Event.ON_PAUSE -> ad.pause()
                            else -> Unit
                        }
                    }
                    lifecycle.addObserver(observer)
                    ad.loadAd(AdRequest.Builder().build())
                    onDispose {
                        lifecycle.removeObserver(observer)
                        ad.destroy()
                    }
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    if (loaded) Text(tr("Publicidad"), style = MaterialTheme.typography.labelSmall)
                    AndroidView(factory = { ad })
                }
            }
        }
    }
}
