package io.switstack.switcloud.switcloudl2.helpers

enum class CardStatus(val value: Int) {

    CARD_STATUS_UNKNOWN(0),
    CARD_STATUS_INSERTED(1),
    CARD_STATUS_POWERED(2),
    CARD_STATUS_REMOVED(3),
    CARD_STATUS_MUTE(4);

    companion object {
        /**
         * Converts an integer value to a [CardStatus].
         *
         * @param value The integer value representing the card status.
         * @return The corresponding [CardStatus].
         * @throws NoSuchElementException if no matching [CardStatus]
         *        is found.
         */
        @JvmStatic
        fun fromInt(value: Int) = entries.first {
            it.value == value
        }
    }
}
