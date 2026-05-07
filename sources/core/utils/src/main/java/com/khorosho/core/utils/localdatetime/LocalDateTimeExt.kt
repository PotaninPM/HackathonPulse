package com.khorosho.core.utils.localdatetime

import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

/** Преобразует [LocalDateTime] в секунды эпохи, используя системный часовой пояс по умолчанию. */
fun LocalDateTime.localDateTimeToEpochSeconds(): Long =
    this.atZone(ZoneId.systemDefault()).toEpochSecond()

/** Преобразует секунды эпохи в [LocalDateTime], используя системный часовой пояс по умолчанию. */
fun Long.epochSecondsToLocalDateTime(): LocalDateTime =
    Instant.ofEpochSecond(this).atZone(ZoneId.systemDefault()).toLocalDateTime()
