package io.switstack.switcloud.switcloudl2

import android.app.Activity

/**
 * Interface class for L2 SDKs access specific for Android
 */
interface ISwitcloudL2Android: ISwitcloudL2 {

    /**
     * Set activity to allow access to NFC adapter
     *
     */
    fun setActivity(activity: Activity, vibrateOnTagDetection: Boolean = false)
}