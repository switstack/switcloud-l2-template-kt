package io.switstack.switcloud.switcloudl2

/**
 * Interface class for RNG callback services
 */
interface IRngCallback {

    /**
     * Retrieves a [len] bytes random with each byte in the range 0-[range]
     */
    fun getRandom(len: Int, range: Int): ByteArray
}
