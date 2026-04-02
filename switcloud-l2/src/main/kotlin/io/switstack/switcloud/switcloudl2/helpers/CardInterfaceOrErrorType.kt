package io.switstack.switcloud.switcloudl2.helpers

enum class CardInterfaceOrErrorType(val value: Int) {

    CARD_INTERFACE_OR_ERROR_TYPE_NONE(0x00),
    CARD_INTERFACE_OR_ERROR_TYPE_MAGSTRIPE(0x01),
    CARD_INTERFACE_OR_ERROR_TYPE_CONTACT(0x02),
    CARD_INTERFACE_OR_ERROR_TYPE_CONTACTLESS(0x04),

    CARD_INTERFACE_OR_ERROR_TYPE_TIMEOUT(0x10),
    CARD_INTERFACE_OR_ERROR_TYPE_CANCELLED(0x20);

    companion object {
        /**
         * Converts an integer value to a [CardInterfaceOrErrorType].
         *
         * @param value The integer value representing the card interface type.
         * @return The corresponding [CardInterfaceOrErrorType].
         * @throws NoSuchElementException if no matching [CardInterfaceOrErrorType]
         *        is found.
         */
        @JvmStatic
        fun fromInt(value: Int) = entries.first {
            it.value == value
        }
    }
}
