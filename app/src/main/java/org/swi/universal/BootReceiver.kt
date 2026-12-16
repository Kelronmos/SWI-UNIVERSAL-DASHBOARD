package org.swi.universal

import android.Manifest
import android.app.BroadcastReceiver
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build

class BootReceiver : BroadcastReceiver() {
    companion object {
        const val CHANNEL = "swi_boot_diagnosis"
        const val NOTIFICATION_ID = 4709
    }

    override fun onReceive(context: Context, intent: Intent?) {
        val action = intent?.action ?: return

        if (action != Intent.ACTION_BOOT_COMPLETED &&
            action != Intent.ACTION_MY_PACKAGE_REPLACED) return

        // Never launch the dashboard or another application.
        val result = Diagnostics.run()
        publish(context, result)
    }

    private fun publish(
        context: Context,
        result: Diagnostics.Result
    ) {
        val manager = context.getSystemService(
            Context.NOTIFICATION_SERVICE
        ) as? NotificationManager ?: return

        if (Build.VERSION.SDK_INT >= 26) {
            manager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL,
                    "SWI startup diagnosis",
                    NotificationManager.IMPORTANCE_DEFAULT
                ).apply {
                    description = "Single startup diagnosis summary"
                    setShowBadge(false)
                }
            )
        }

        if (Build.VERSION.SDK_INT >= 33 &&
            context.checkSelfPermission(
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED) return

        val open = Intent(context, DiagnosisActivity::class.java)
        val pending = PendingIntent.getActivity(
            context,
            NOTIFICATION_ID,
            open,
            PendingIntent.FLAG_UPDATE_CURRENT or
                PendingIntent.FLAG_IMMUTABLE
        )

        val detail =
            "Device observed. Sentinel and evidence are UNKNOWN " +
            "until an authenticated integration exists."

        val builder = if (Build.VERSION.SDK_INT >= 26) {
            Notification.Builder(context, CHANNEL)
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(context)
        }

        val notification = builder
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("SWI diagnosis: ${result.overall}")
            .setContentText(detail)
            .setStyle(Notification.BigTextStyle().bigText(
                "$detail Diagnostic: ${result.elapsedMs} ms."
            ))
            .setContentIntent(pending)
            .setAutoCancel(true)
            .setOnlyAlertOnce(true)
            .setCategory(Notification.CATEGORY_STATUS)
            .build()

        // Same ID replaces the previous summary, avoiding duplicates.
        manager.notify(NOTIFICATION_ID, notification)
    }
}
