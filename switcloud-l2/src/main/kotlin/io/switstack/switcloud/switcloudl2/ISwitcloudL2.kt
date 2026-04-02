package io.switstack.switcloud.switcloudl2

import android.app.Activity
import io.switstack.switcloud.switcloudl2.helpers.SystemInfo
import kotlinx.coroutines.flow.SharedFlow

/**
 * Interface class for L2 SDKs access.
 */
interface ISwitcloudL2 {

    /**
     * User info raised by moka
     */
    val userInfo: SharedFlow<ByteArray>

    /**
     * Set activity to allow access to NFC adapter
     *
     */
    fun setActivity(activity: Activity)

    /**
     * Gets system information.
     *
     * @return System information.
     */
    fun getSystemInfo(): SystemInfo

    /**
     * Initialize services.
     * Also calls setPollingCancelled(false) before initialize services
     */
    fun initializeServices()

    /**
     * Clean up services.
     */
    fun cleanupServices()

    /**
     * Gets the GLA service.
     *
     * @return Service instance.
     */
    fun gla(): IGla

    /**
     * Gets the Reader service.
     *
     * @return Service instance.
     */
    fun reader(): IReader

    /**
     * Gets the Virtual Card service.
     *
     * @return Service instance or null if no such service available.
     */
    fun vcard(): IVirtualCard?

    /**
     * Performs a cancellation of card detection.
     *
     * Warning : this function is only available in following flavors :
     *  - mokaStd
     *  - mokaFsec
     *  - mokaVepl
     * 
     * For mokaDsec flavor, if this behavior is required, integrators have to
     * implement their own cancellation detection method.
     *
     */
    fun cancelCardDetection()

    /**
     * Register delegated security callbacks for JNI access.
     */
    fun registerCallbacks(rdrCallback: IRdrCallback, rngCallback: IRngCallback, odaCallback: IOdaCallback)
}
