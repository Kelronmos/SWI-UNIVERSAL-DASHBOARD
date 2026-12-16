package org.swi.universal

import android.Manifest
import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.content.pm.PackageManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color

class MainActivity : Activity() {
    override fun onCreate(state: Bundle?) {
        super.onCreate(state)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 28)
            setBackgroundColor(Color.rgb(16, 25, 35))
        }

        root.addView(TextView(this).apply {
            text = "SWI UNIVERSAL"
            textSize = 27f
            setTextColor(Color.WHITE)
        })

        root.addView(TextView(this).apply {
            text = """
                |Human-centred device and workflow dashboard
                |
                |Boot diagnosis: notification summary
                |Sentinel: NOT CONNECTED
                |JOE: NOT CONNECTED
                |Firefly: NOT CONNECTED
                |ALITA: NOT CONNECTED
                |CEK: NOT CONNECTED
                |QR enrolment: NOT IMPLEMENTED
                |
                |This prototype does not claim active protection.
            """.trimMargin()
            textSize = 16f
            setTextColor(Color.rgb(175, 194, 210))
        })

        root.addView(Button(this).apply {
            text = "RUN DIAGNOSIS"
            setOnClickListener {
                startActivity(
                    android.content.Intent(
                        this@MainActivity,
                        DiagnosisActivity::class.java
                    )
                )
            }
        })

        setContentView(root)

        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                4709
            )
        }
    }
}
