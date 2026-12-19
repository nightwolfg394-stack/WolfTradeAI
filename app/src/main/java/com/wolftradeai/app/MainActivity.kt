package com.wolftradeai.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView

class MainActivity : Activity() {
    private val bg = Color.rgb(12, 17, 30)
    private val panel = Color.rgb(25, 34, 54)
    private val accent = Color.rgb(65, 170, 255)
    private val white = Color.WHITE
    private val muted = Color.rgb(175, 190, 210)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 28, 20, 20)
            setBackgroundColor(bg)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        content.addView(text("🐺 WOLF TRADE AI", 26f, white, true))
        content.addView(text("Market analysis dashboard • Version 1.0", 14f, muted, false).withTop(6))
        content.addView(card(
            "WELCOME",
            "Your trading-analysis workspace is ready. This starter version is an educational dashboard; it does not connect to live NSE data or place trades."
        ))

        content.addView(text("INDICATOR MODULES", 16f, accent, true).withTop(22))
        content.addView(card("EMA 9 / EMA 21", "Compare short-term and medium-term trend direction. Live calculation will be added after a trusted data source is connected."))
        content.addView(card("RSI", "Momentum indicator module. Default reference levels: 30 and 70."))
        content.addView(card("VWAP", "Intraday volume-weighted average price module."))
        content.addView(card("VOLUME", "Volume expansion and contraction analysis module."))
        content.addView(card("OPTIONS DATA", "Call OI, Put OI, PCR and Greeks modules are planned. No live option-chain data is shown in this starter build."))

        content.addView(text("IMPORTANT", 16f, accent, true).withTop(22))
        content.addView(card(
            "Risk & data note",
            "Indicators can be wrong and are not guaranteed predictions. Verify data independently. This app is for learning and analysis only, not financial advice."
        ))

        content.addView(text("WOLF TRADE AI • Built step by step", 12f, muted, false).withTop(18))
        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
        }

    private fun card(title: String, body: String): LinearLayout {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 14, 16, 14)
            setBackgroundColor(panel)
        }
        box.addView(text(title, 16f, white, true))
        box.addView(text(body, 13f, muted, false).withTop(7))
        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply { topMargin = 12 }
        box.layoutParams = params
        return box
    }

    private fun TextView.withTop(dp: Int): TextView {
        val p = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        p.topMargin = (dp * resources.displayMetrics.density).toInt()
        layoutParams = p
        return this
    }
}
