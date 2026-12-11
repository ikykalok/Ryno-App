/*
 * EchoMusic (2026)
 * © Chartreux Westia — github.com/koiverse
 * GPL-3.0 License | Contributors: see git history
 * Do not remove or alter this notice. - Per GPL-3.0 Section 4 & Section 5
 *
 * Adapted from Vivi Music (vivimusic Project (C) 2026, GPL-3.0)
 * https://github.com/vivizzz007/vivi-music
 */

package com.ikykalok.RynoMusic.ui.screens

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Message
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton as MaterialIconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.net.toUri
import androidx.navigation.NavController
import androidx.webkit.WebSettingsCompat
import androidx.webkit.WebViewFeature
import com.ikykalok.RynoMusic.LocalPlayerAwareWindowInsets
import com.ikykalok.RynoMusic.R
import com.ikykalok.RynoMusic.spotify.SpotifyAuth
import com.ikykalok.RynoMusic.ui.component.IconButton
import com.ikykalok.RynoMusic.ui.utils.backToMain

// Standard Chrome Mobile UA without `; wv` or `Version/x.x` so Google OAuth allows sign-in.
private const val SPOTIFY_LOGIN_USER_AGENT =
  "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Mobile Safari/537.36"

@SuppressLint("ClickableViewAccessibility", "SetJavaScriptEnabled")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SpotifyLoginScreen(
  navController: NavController,
  onCookiesCaptured: (spDc: String, spKey: String) -> Unit,
) {
  val context = LocalContext.current
  var containerRef by remember { mutableStateOf<FrameLayout?>(null) }
  var activeWebViewRef by remember { mutableStateOf<WebView?>(null) }
  var rootWebViewRef by remember { mutableStateOf<WebView?>(null) }
  var captured by remember { mutableStateOf(false) }

  DisposableEffect(Unit) {
    onDispose {
      containerRef?.let { container ->
        for (i in 0 until container.childCount) {
          (container.getChildAt(i) as? WebView)?.apply {
            stopLoading()
            loadUrl("about:blank")
            destroy()
          }
        }
        container.removeAllViews()
      }
      activeWebViewRef = null
      rootWebViewRef = null
      containerRef = null
    }
  }

  AndroidView(
    modifier = Modifier.windowInsetsPadding(LocalPlayerAwareWindowInsets.current).fillMaxSize(),
    factory = { ctx ->
      val cookieManager = CookieManager.getInstance()
      cookieManager.setAcceptCookie(true)
      cookieManager.removeAllCookies(null)
      cookieManager.flush()

      val container =
        FrameLayout(ctx).apply {
          layoutParams =
            ViewGroup.LayoutParams(
              ViewGroup.LayoutParams.MATCH_PARENT,
              ViewGroup.LayoutParams.MATCH_PARENT,
            )
        }
      containerRef = container

      fun tryCapture(): Boolean {
        if (captured) return false
        cookieManager.flush()
        val cookiesStr = cookieManager.getCookie("https://open.spotify.com") ?: ""
        val cookies =
          cookiesStr.split(";").associate {
            val parts = it.split("=")
            val key = parts.firstOrNull()?.trim().orEmpty()
            val value = parts.drop(1).joinToString("=").trim()
            key to value
          }
        val spDc = cookies["sp_dc"].orEmpty()
        if (spDc.isBlank()) return false
        captured = true
        onCookiesCaptured(spDc, cookies["sp_key"].orEmpty())
        navController.navigateUp()
        return true
      }

      fun configureWebView(wv: WebView) {
        wv.settings.apply {
          javaScriptEnabled = true
          domStorageEnabled = true
          javaScriptCanOpenWindowsAutomatically = true
          setSupportMultipleWindows(true)
          setSupportZoom(true)
          builtInZoomControls = true
          displayZoomControls = false
          mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
          userAgentString = SPOTIFY_LOGIN_USER_AGENT
        }
        // Strip X-Requested-With header so Google OAuth does not block embedded WebView sign-in.
        if (WebViewFeature.isFeatureSupported(WebViewFeature.REQUESTED_WITH_HEADER_ALLOW_LIST)) {
          WebSettingsCompat.setRequestedWithHeaderOriginAllowList(wv.settings, emptySet())
        }
        cookieManager.setAcceptThirdPartyCookies(wv, true)
        wv.setOnTouchListener { v, event ->
          when (event.action) {
            android.view.MotionEvent.ACTION_DOWN,
            android.view.MotionEvent.ACTION_MOVE -> {
              v.parent.requestDisallowInterceptTouchEvent(true)
            }
            android.view.MotionEvent.ACTION_UP,
            android.view.MotionEvent.ACTION_CANCEL -> {
              v.parent.requestDisallowInterceptTouchEvent(false)
            }
          }
          false
        }
      }

      fun createClient(): WebViewClient =
        object : WebViewClient() {
          override fun shouldOverrideUrlLoading(
            view: WebView,
            request: WebResourceRequest,
          ): Boolean {
            tryCapture()
            return false
          }

          @Deprecated("Deprecated in Java")
          override fun shouldOverrideUrlLoading(
            view: WebView,
            url: String?,
          ): Boolean {
            tryCapture()
            return false
          }

          override fun onPageStarted(
            view: WebView,
            url: String?,
            favicon: android.graphics.Bitmap?,
          ) {
            tryCapture()
          }

          override fun onPageFinished(
            view: WebView,
            url: String?,
          ) {
            tryCapture()
          }
        }

      val mainWebView =
        WebView(ctx).apply {
          layoutParams =
            FrameLayout.LayoutParams(
              FrameLayout.LayoutParams.MATCH_PARENT,
              FrameLayout.LayoutParams.MATCH_PARENT,
            )
          configureWebView(this)
          webViewClient = createClient()
          webChromeClient =
            object : WebChromeClient() {
              override fun onCreateWindow(
                view: WebView?,
                isDialog: Boolean,
                isUserGesture: Boolean,
                resultMsg: Message?,
              ): Boolean {
                val popup =
                  WebView(ctx).apply {
                    layoutParams =
                      FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.MATCH_PARENT,
                      )
                    configureWebView(this)
                    webViewClient = createClient()
                    webChromeClient =
                      object : WebChromeClient() {
                        override fun onCloseWindow(window: WebView?) {
                          window?.let {
                            container.removeView(it)
                            it.stopLoading()
                            it.loadUrl("about:blank")
                            it.destroy()
                          }
                          activeWebViewRef = rootWebViewRef
                        }
                      }
                  }
                container.addView(popup)
                popup.bringToFront()
                activeWebViewRef = popup
                (resultMsg?.obj as? WebView.WebViewTransport)?.webView = popup
                resultMsg?.sendToTarget()
                return true
              }

              override fun onCloseWindow(window: WebView?) {
                window?.let {
                  if (it !== rootWebViewRef) {
                    container.removeView(it)
                    it.stopLoading()
                    it.loadUrl("about:blank")
                    it.destroy()
                  }
                }
                activeWebViewRef = rootWebViewRef
              }
            }
          loadUrl(SpotifyAuth.LOGIN_URL)
        }

      rootWebViewRef = mainWebView
      activeWebViewRef = mainWebView
      container.addView(mainWebView)
      container
    },
  )

  TopAppBar(
    title = { Text(stringResource(R.string.spotify_login_title)) },
    navigationIcon = {
      IconButton(
        onClick = navController::navigateUp,
        onLongClick = navController::backToMain,
      ) {
        Icon(
          painterResource(R.drawable.arrow_back),
          contentDescription = null,
        )
      }
    },
    actions = {
      MaterialIconButton(
        onClick = {
          runCatching {
            val intent = Intent(Intent.ACTION_VIEW, SpotifyAuth.LOGIN_URL.toUri())
            context.startActivity(intent)
          }
        },
      ) {
        Icon(
          painter = painterResource(R.drawable.language),
          contentDescription = "Open in browser",
        )
      }
    },
  )

  BackHandler(enabled = activeWebViewRef?.canGoBack() == true) {
    activeWebViewRef?.goBack()
  }
}
