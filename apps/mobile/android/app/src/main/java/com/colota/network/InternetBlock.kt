/**
 * Copyright (C) 2026 Max Dietrich
 * Licensed under the GNU AGPLv3. See LICENSE in the project root for details.
 */

package com.Colota.network

import android.content.Context
import com.Colota.data.DatabaseHelper

/**
 * The "Internet sperren" switch. While it is on, the app sees no network at all,
 * exactly as if the phone were offline: nothing is sent and every point stays queued.
 */
object InternetBlock {
    const val SETTING_KEY = "blockInternet"

    @Volatile var blocked: Boolean = false

    fun load(context: Context) {
        blocked = try {
            DatabaseHelper.getInstance(context).getSetting(SETTING_KEY, "false") == "true"
        } catch (_: Exception) {
            false
        }
    }
}
