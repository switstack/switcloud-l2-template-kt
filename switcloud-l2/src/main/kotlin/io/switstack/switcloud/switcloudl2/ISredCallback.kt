package io.switstack.switcloud.switcloudl2

interface ISredCallback {

    /**
     * Issuer key request.
     *
     * @param inbound
     *
     * @return Issuer key
     */
    fun getIssuerKey(inbound: ByteArray): ByteArray

    /**
     * ICC key request.
     *
     * @param inbound
     *
     * @return Issuer key
     */
    fun getIccKey(inbound: ByteArray): ByteArray

    /**
     * Sets signed record.
     *
     * @param inbound
     */
    fun setSignedRecord(inbound: ByteArray)

    /**
     * Checks CAPK index presence.
     *
     * @param inbound
     *
     * @return true if present, false otherwise.
     */
    fun getCapkIndexPresenceStatus(inbound: ByteArray)

    /**
     * Compute SSD SHA.
     *
     * @note: Works on the following data:
     *  - Data to signed
     *  - Signed records encapsulated by the reader
     *
     * @param inbound
     *
     * @return The generated SSD hash.
     */
    fun computeSsdSha(inbound: ByteArray): ByteArray

    /**
     * Extract PAN and Expiration date.
     *
     * @return Expiration date ('5F24') and obfuscated PAN ('5A') in a TLV
     * stream.
     */
    fun extractPanAndExpirationDate(): ByteArray

    /**
     * Retrieves DD from Track1 data.
     *
     * @return TLV encoding tag 9F1F.
     */
    fun getDdFromTrack1Data(): ByteArray

    /**
     * Retrieves DD from Track2 data.
     *
     * @return TLV encoding tag 9F20.
     */
    fun getDdFromTrack2Data(): ByteArray
}