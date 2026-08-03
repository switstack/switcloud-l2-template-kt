package io.switstack.switcloud.samplel2

import android.app.Activity
import io.switstack.switcloud.switcloudl2.IGla
import io.switstack.switcloud.switcloudl2.IRdrCallback
import io.switstack.switcloud.switcloudl2.IReader
import io.switstack.switcloud.switcloudl2.IRngCallback
import io.switstack.switcloud.switcloudl2.ISwitcloudL2Android
import io.switstack.switcloud.switcloudl2.ISwitcloudL2Test
import io.switstack.switcloud.switcloudl2.IVirtualCard
import io.switstack.switcloud.switcloudl2.helpers.SystemInfo
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class SampleL2 : ISwitcloudL2Android, ISwitcloudL2Test {

    //region ISwitcloudL2
    private val _userInfo = MutableSharedFlow<ByteArray>(10) // replay cache of 10 previous values

    override val userInfo: SharedFlow<ByteArray> = _userInfo.asSharedFlow()

    override fun getSystemInfo(): SystemInfo {
        return SystemInfo(
            firmware = "sample-firmware",
            platform = SystemInfo.Platform(
                vendorName = "sampleVendorName",
                modelName = "sampleModelName",
                serialNumber = "sampleSerialNumber",
                partNumber = "samplePartNumber",
                hardwareVersion = "sampleHardwareVersion",
                softwareVersion = "sampleSoftwareVersion"
            ),
            kernels = arrayOf<SystemInfo.EmvKernelInfo>(
                SystemInfo.EmvKernelInfo(
                    id = 0,
                    version = "sampleEmvKernelInfoVersion0",
                    checksum = "sampleChecksum"
                ),
                SystemInfo.EmvKernelInfo(
                    id = 1,
                    version = "sampleEmvKernelInfoVersion1",
                    checksum = "sampleChecksum1"
                )
            )
        )
    }

    override fun initializeServices() {
        // called by SwitcloudClt.initialize()
    }

    override fun cleanupServices() {
        // called by SwitcloudClt.cleanup()
    }

    override fun gla(): IGla {
        // retrieve instance of IGla
        TODO("Not yet implemented")
    }

    override fun reader(): IReader {
        // retrieve instance of IReader
        TODO("Not yet implemented")
    }

    override fun vcard(): IVirtualCard? {
        // retrieve instance of IVirtualCard
        TODO("Not yet implemented")
    }

    override fun setPollingCancelled(cancelled: Boolean) {
        // called by SwitcloudClt.setPollingCancelled(cancel)
    }

    override fun registerCallbacks(rdrCallback: IRdrCallback, rngCallback: IRngCallback) {
        // registers the callbacks for delegated security
    }
    //endregion

    //region ISwitcloudL2Test
    override fun setActivity(activity: Activity, vibrateOnTagDetection: Boolean) {
        // set the activity to get android application context and optional parameter vibrateOnTagDetection
    }
    //endregion

    //region ISwitcloudL2Test
    override fun setTestConfigName(testConfigName: String) {
        // called on each batch test start to pass the configuration file name to the L2 layer
    }
    //endregion
}