package io.switstack.switcloud.switcloudl2

import io.switstack.switcloud.switcloudl2.exception.SwitcloudL2Exception
import io.switstack.switcloud.switcloudl2.helpers.CardInterfaceOrErrorType

/**
 * Interface class for Virtual Card service
 */
interface IVirtualCard {

    /**
     * Loads card data.
     *
     * @param data Card data to be loaded.
     * @throws [SwitcloudL2Exception]
     */
    fun load(data: String)

    /**
     * Unloads card data.
     *
     * @throws [SwitcloudL2Exception]
     */
    fun unload()

    /**
     * Presents the card.
     *
     * @throws [SwitcloudL2Exception]
     */
    fun present()

    /**
     * Gets the card interface.
     *
     * @throws [SwitcloudL2Exception]
     */
    fun getInterface(): CardInterfaceOrErrorType

    /**
     * Removes the card.
     *
     * @throws [SwitcloudL2Exception]
     */
    fun remove()
}
