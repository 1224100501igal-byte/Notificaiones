package com.rafael.notificaciones.utils

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.rafael.notificaciones.MainActivity
import com.rafael.notificaciones.data.NotificationRepository
import com.rafael.notificaciones.domain.models.NotificationCategory
import com.rafael.notificaciones.domain.models.NotificationMessage
import com.rafael.notificaciones.R


/**
 * 🚀 NotificationManager - El Cartero Digital Profesional
 *
 * Esta clase se encarga de ENVIAR notificaciones motivadoras usando un repositorio.
 * ¡Ahora con mensajes organizados y más poder! 📮📊
 */
class AppNotificationManager(private val context: Context) {

    // 🏪 Repositorio de mensajes
    private val repository = NotificationRepository()

    /**
     * 💌 Envía una notificación usando un objeto NotificationMessage
     */
    fun sendNotification(notificationMessage: NotificationMessage) {
        if (!checkNotificationPermission()) {
            println("⚠️ No hay permiso para enviar notificaciones")
            return
        }

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra("notification_id", notificationMessage.id)
            putExtra("category", notificationMessage.category.name)
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            notificationMessage.id,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val notification = NotificationCompat.Builder(context, NotificationHelper.CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(notificationMessage.title)
            .setContentText(notificationMessage.message)
            .setPriority(notificationMessage.priority)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText(notificationMessage.message)
            )
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setLights(0xFF6200EE.toInt(), 1000, 500)
            .build()

        try {
            NotificationManagerCompat.from(context).notify(
                notificationMessage.id,
                notification
            )
            println("✅ Notificación enviada: ${notificationMessage.title}")
        } catch (e: SecurityException) {
            println("❌ Error: ${e.message}")
        }
    }

    /**
     * 🎲 Envía una notificación aleatoria desde el repositorio
     */
    fun sendRandomNotification() {
        val message = repository.getRandomMessage()
        sendNotification(message)
    }

    /**
     * 🏷️ Envía una notificación de una categoría específica
     */
    fun sendNotificationByCategory(category: NotificationCategory) {
        val messages = repository.getMessagesByCategory(category)
        if (messages.isNotEmpty()) {
            val message = messages.random()
            sendNotification(message)
        } else {
            println("⚠️ No hay mensajes en la categoría: $category")
        }
    }

    /**
     * 💌 Envía una notificación motivadora personalizada (modo clásico)
     */
    fun sendMotivationalNotification(
        title: String,
        message: String,
        priority: Int = NotificationCompat.PRIORITY_HIGH
    ) {
        if (!checkNotificationPermission()) {
            println("⚠️ No hay permiso para enviar notificaciones")
            return
        }

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val notification = NotificationCompat.Builder(context, NotificationHelper.CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(priority)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText(message)
            )
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .build()

        try {
            NotificationManagerCompat.from(context).notify(
                NotificationHelper.NOTIFICATION_ID,
                notification
            )
            println("✅ ¡Notificación enviada exitosamente!")
        } catch (e: SecurityException) {
            println("❌ Error: No se pudo enviar la notificación - ${e.message}")
        }
    }

    /**
     * 🔍 Verifica si tenemos permiso para notificar
     */
    private fun checkNotificationPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    /**
     * 🎲 Generador de mensajes motivadores aleatorios (modo clásico)
     */
    fun getRandomMotivationalMessage(): Pair<String, String> {
        val messages = listOf(
            "¡Hora de brillar! 🌟" to "Tu cerebro está listo para absorber conocimiento. ¡Dale una oportunidad! 🧠📚",
            "¿Olvidaste tu estudio? 🤔" to "¡Tu cerebro te está pidiendo ayuda! No lo dejes esperando 🧠📖",
            "¡Pausa para el éxito! ⏸️" to "Unos minutos de estudio hoy = Un futuro brillante mañana ✨",
            "¡Alerta de genio! 🚨" to "Tu yo del futuro te agradecerá este momento de estudio 🙏📘",
            "Momento de superación 🦸‍♂️" to "Cada página que lees te acerca más a tus metas. ¡Vamos! 🎯",
            "¡Tu mente tiene hambre! 🍔" to "Aliméntala con algo de conocimiento delicioso 🧠🍎",
            "Checkpoint alcanzado 🏁" to "¡Es hora de subir de nivel! Abre ese libro y evoluciona 📚⬆️",
            "Notificación épica ⚔️" to "Los héroes también estudian. ¡Demuestra tu valentía! 🛡️📖"
        )

        return messages.random()
    }

    /**
     * 📊 Obtiene estadísticas (útil para mostrar al usuario)
     */
    fun getAvailableMessagesCount(): Int {
        return repository.getAllMessages().size
    }
}
