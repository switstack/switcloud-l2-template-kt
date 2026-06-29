package io.switstack.switcloud.switcloudl2

import io.switstack.switcloud.switcloudl2.helpers.CardStatus
import io.switstack.switcloud.switcloudl2.helpers.CardInterfaceOrErrorType

/**
 * Interface class for NFC callback services
 *
 * @since 1.5.0
 */
interface IRdrCallback {

    /**
     * Performs card detection (swipe, instert & tap) on all supported interfaces until timeout.
     *
     * On a typical COST device that would be performed by enabling the reader mode of the
     * NfcAdapter and wait until the onTagDiscovered callback is called. If a contactless card is
     * presented before the timeout, the function should return
     * [CardInterfaceOrErrorType.CARD_INTERFACE_OR_ERROR_TYPE_CONTACTLESS].
     *
     * It's the implementer's responsibility to handle timeout exhaustion as well user cancellation.
     * In case either of those scenarios happen, the functions should respectively return
     * [CardInterfaceOrErrorType.CARD_INTERFACE_OR_ERROR_TYPE_TIMEOUT] or
     * [CardInterfaceOrErrorType.CARD_INTERFACE_OR_ERROR_TYPE_CANCELLED].
     *
     * @note Mandatory
     *
     * @param supportedInterfaces Contact and/or Contactless and/or Magstripe. This parameter is a
     * mask composed of any value among
     * [CardInterfaceOrErrorType.CARD_INTERFACE_OR_ERROR_TYPE_MAGSTRIPE] and/or
     * [CardInterfaceOrErrorType.CARD_INTERFACE_OR_ERROR_TYPE_CONTACT] and/or
     * [CardInterfaceOrErrorType.CARD_INTERFACE_OR_ERROR_TYPE_CONTACTLESS].
     * @param timeout Timeout value in seconds.
     *
     * @return The detected [CardInterfaceOrErrorType] value (Int)
     */
    fun detectCardInterface(supportedInterface: Int, timeout: Int): Int

    /**
     * Sends an APDU command to the card and waits for a response.
     *
     * @note Mandatory.
     *
     * @param command APDU command.
     *
     * @return The APDU response.
     */
    fun exchangeApdu(command: ByteArray): ByteArray

    /**
     * Detection potential contactless card collision (EMV Level 1).
     *
     * @note Contactless only. Can be bundled with detectCardInterface. RFU for now.
     *
     * Throws if collision detected.
     */
    fun detectCollision()

    /**
     * Activate contactless card (EMV Level 1).
     *
     * @note Contactless only. Can be bundled with detectCardInterface. RFU for now.
     *
     * Throws if activation failed.
     */
    fun activate()

    /**
     * Switch antenna on or off.
     *
     * @note Contactless only. Can be bundled with detectCardInterface. RFU for now.
     *
     * @param onOff On or off.
     *
     * Throws if something goes wrong.
     */
    fun switchAntenna(onOff: Boolean)

    /**
     * Performs contactless card removal (EMV Level 1).
     *
     * @note Contactless only. Can be bundled with detectCardInterface. RFU for now.
     *
     * @param holdTime Time to hold carrier down.
     *
     * Throws if something goes wrong.
     */
    fun remove(holdTime: Int)

    /**
     * Reset contactless card antenna (EMV Level 1).
     *
     * @note Contactless only. Can be bundled with detectCardInterface. RFU for now.
     *
     * Throws if something goes wrong.
     */
    fun resetAntenna()

    /**
     * Powers card on.
     *
     * @note Contact only.
     *
     * @return A pair containing the [CardStatus] Int value and the ATR as a ByteArray if available.
     */
    fun powerOn(): Pair<Int, ByteArray?>

    /**
     * Powers card off.
     *
     * @note Contact only.
     *
     * Throws is something goes wrong;
     */
    fun powerOff()

    /**
     * Returns the current card status.
     *
     * @note Contact only.
     *
     * @return The [CardStatus] Int value
     */
    fun getCardStatus(): Int

    /**
     * @brief Returns card insertion state.
     *
     * @note Contact only.
     *
     * @return 1 if card is inserted, 0 otherwise.
     */
    fun isCardInserted(): Boolean
}
