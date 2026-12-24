package com.example.presencedetector.lock

import android.content.Context
import android.os.SystemClock

/** Process-wide holder so the accessibility service and the PIN screen share one controller. */
object AppLockModule {
  @Volatile private var instance: AppLockController? = null

  fun controller(context: Context): AppLockController =
    instance
      ?: synchronized(this) {
        instance
          ?: AppLockController(
              AppLockPreferences(context.applicationContext),
              clock = SystemClock::elapsedRealtime,
            )
            .also { instance = it }
      }
}
