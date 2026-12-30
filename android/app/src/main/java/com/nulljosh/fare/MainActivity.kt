package com.nulljosh.fare

import android.annotation.SuppressLint
import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import android.webkit.CookieManager
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

private const val HOME = "https://www.compasscard.ca/ManageCards"

class MainActivity : Activity() {
    private lateinit var web: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        val prefs = getPreferences(MODE_PRIVATE)
        val banner = TextView(this).apply {
            gravity = Gravity.CENTER
            textSize = 40f
            typeface = Typeface.DEFAULT_BOLD
            fontFeatureSettings = "tnum"
            setTextColor(Color.WHITE)
            setPadding(0, 48, 0, 48)
        }
        // One blue card: the balance, then the button. It turns orange when the balance is low.
        val head = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(0xff005daa.toInt())
        }

        fun show(value: String) {
            val amount = value.toDoubleOrNull()
            banner.text = when {
                amount == null -> "Sign in to see your balance"
                value.startsWith("-") -> "-$" + value.drop(1)
                else -> "$$value"
            }
            head.setBackgroundColor(if (amount != null && amount < 5) 0xffb85400.toInt() else 0xff005daa.toInt())
            if (amount != null && amount < 5) banner.append(" · under $5")
        }
        show(prefs.getString("balance", "")!!)

        val script = assets.open("balance.js").bufferedReader().readText()
        web = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            webViewClient = object : WebViewClient() {
                override fun onPageFinished(view: WebView, url: String) {
                    CookieManager.getInstance().flush()
                    if (Uri.parse(url).host != "www.compasscard.ca") return
                    view.evaluateJavascript("($script\n)(document.body.innerText)") { result ->
                        val value = result.trim('"')
                        if (value.toDoubleOrNull() != null) {
                            prefs.edit().putString("balance", value).apply()
                            show(value)
                        }
                    }
                }
            }
        }

        // `--ez fixture true` on a debug build: the balance path on a local page, for screenshots.
        val debuggable = applicationInfo.flags and android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE != 0
        if (debuggable && intent.getBooleanExtra("fixture", false)) {
            web.loadDataWithBaseURL(HOME, "<meta name=viewport content='width=device-width'><h2>Stored Value</h2><p>$12.40</p>", "text/html", "utf-8", HOME)
        } else {
            web.loadUrl(HOME)
        }

        val dp = resources.displayMetrics.density
        head.addView(banner, LinearLayout.LayoutParams(MATCH_PARENT, -2))
        head.addView(Button(this).apply {
            text = "Add value"
            isAllCaps = false
            textSize = 17f
            setTextColor(0xff005daa.toInt())
            background = GradientDrawable().apply { setColor(Color.WHITE); cornerRadius = 8 * dp }
            minHeight = (48 * dp).toInt()
            typeface = Typeface.DEFAULT_BOLD
            setOnClickListener { web.evaluateJavascript("document.querySelector('[id$=btnAddValue]')?.click()", null) }
        }, LinearLayout.LayoutParams(MATCH_PARENT, -2).apply { setMargins((16 * dp).toInt(), 0, (16 * dp).toInt(), (16 * dp).toInt()) })

        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
            fitsSystemWindows = true
            addView(head, LinearLayout.LayoutParams(MATCH_PARENT, -2))
            addView(android.view.View(context).apply { setBackgroundColor(0xfffcf042.toInt()) },
                LinearLayout.LayoutParams(MATCH_PARENT, (6 * dp).toInt()))
            addView(web, LinearLayout.LayoutParams(MATCH_PARENT, 0, 1f))
        })
    }

    @Deprecated("Back walks the site first")
    @Suppress("DEPRECATION")
    override fun onBackPressed() {
        if (web.canGoBack()) web.goBack() else super.onBackPressed()
    }
}
