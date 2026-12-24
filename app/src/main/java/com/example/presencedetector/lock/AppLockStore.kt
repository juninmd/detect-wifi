package com.example.presencedetector.lock

/** Persistence contract for the app lock, so the logic stays free of Android classes. */
interface AppLockStore {
  var enabled: Boolean
  var pin: PinHasher.Hashed?
  var protectedApps: Set<String>
  var failedAttempts: Int

  /** Time since boot when the current lockout began; only meaningful while [lockoutMs] is not 0. */
  var lockedAtMs: Long

  /** Length of the current lockout, or 0 when there is none. */
  var lockoutMs: Long
}
