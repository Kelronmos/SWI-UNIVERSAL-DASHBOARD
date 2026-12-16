package org.swi.universal

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class DiagnosisActivity : Activity() {
    private fun line(
        root: LinearLayout,
        value: String,
        size: Float,
        bold: Boolean = false,
        color: Int = Color.WHITE
    ) {
        root.addView(TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
            setPadding(0, 9, 0, 9)
        })
    }

    override fun onCreate(state: Bundle?) {
        super.onCreate(state)

        val r = Diagnostics.run()
        val muted = Color.rgb(175, 194, 210)
        val blue = Color.rgb(101, 201, 255)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 32)
            setBackgroundColor(Color.rgb(16, 25, 35))
        }

        line(root, "SWI SENTINEL", 27f, true)
        line(root, "STARTUP DIAGNOSIS", 13f, true, blue)
        line(root, "OVERALL: ${r.overall}", 22f, true)
        line(root, "Device: ${r.device}", 16f)
        line(root, "Android: ${r.android}", 16f)
        line(root, "Architecture: ${r.abi}", 16f)
        line(root, "Sentinel: ${r.sentinel}", 14f, false, muted)
        line(root, "Evidence: ${r.evidence}", 14f, false, muted)
        line(root, "Human authority: ${r.authority}", 14f, false, muted)
        line(root, "Diagnostic duration: ${r.elapsedMs} ms", 16f, true)
        line(root, "4.7-second target: " +
            if (r.withinTarget) "WITHIN TARGET" else "EXCEEDED",
            14f, false, muted)
        line(root, "9.4-second limit: " +
            if (r.withinLimit) "WITHIN LIMIT" else "EXCEEDED",
            14f, false, muted)
        line(root,
            "UNKNOWN is not PASS. This APK has not authenticated " +
            "a connection to the Termux Sentinel.", 14f, false, muted)
        line(root, "Your device remains under your control.",
            15f, true, blue)

        setContentView(ScrollView(this).apply {
            addView(root)
        })
    }
}
