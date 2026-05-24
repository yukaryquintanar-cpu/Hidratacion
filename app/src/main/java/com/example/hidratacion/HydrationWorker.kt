package com.example.hidratacion


import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.Worker
import androidx.work.WorkerParameters

class HydrationWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    override fun doWork(): Result {
        mostrarNotificacion()
        return Result.success()
    }

    private fun mostrarNotificacion() {
        val canalId = "canal_hidratacion"
        val notificationManager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Configuración obligatoria para Android 8.0 en adelante
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val canal = NotificationChannel(
                canalId,
                "Recordatorio de Hidratación",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            notificationManager.createNotificationChannel(canal)
        }

        // Armar la notificación
        val notificacion = NotificationCompat.Builder(applicationContext, canalId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("¡Atención!")
            .setContentText("¡Es hora de beber agua!") // El texto exacto de tu tarea
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(1, notificacion)
    }
}
