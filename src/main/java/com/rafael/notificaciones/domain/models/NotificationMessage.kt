package com.rafael.notificaciones.domain.models

import androidx.core.app.NotificationCompat

/**
 * 📋 Modelo de datos para mensajes de notificación
 *
 * Es como una "ficha técnica" que describe cómo debe verse una notificación
 */
data class NotificationMessage(
    val id: Int,
    val title: String,
    val message: String,
    val emoji: String,
    val priority: Int = NotificationCompat.PRIORITY_HIGH,
    val category: NotificationCategory = NotificationCategory.REMINDER
)

/**
 * 🏷️ Categorías de notificaciones
 *
 * Diferentes "sabores" de notificaciones, como los sabores de helado 🍦
 */
enum class NotificationCategory {
    REMINDER,      // Recordatorios gentiles
    MOTIVATION,    // Mensajes motivadores
    ACHIEVEMENT,   // Logros desbloqueados
    WARNING,       // Advertencias importantes
    TIP           // Consejos útiles
}
