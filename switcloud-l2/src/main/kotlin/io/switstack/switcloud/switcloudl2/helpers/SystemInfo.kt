package io.switstack.switcloud.switcloudl2.helpers

class SystemInfo(val firmware: String, val platform: Platform, val kernels: Array<EmvKernelInfo>) {

    class EmvKernelInfo(
        /** ID */
        val id: Int,
        /** Version */
        val version: String,
        /** Checksum */
        val checksum: String
    )

    class Platform(
        /** Vendor name */
        val vendorName: String,
        /** Model name */
        val modelName: String,
        /** Serial number */
        val serialNumber: String,
        /** Part number */
        val partNumber: String,
        /** Hardware version */
        val hardwareVersion: String,
        /** Software version */
        val softwareVersion: String
    )
}
