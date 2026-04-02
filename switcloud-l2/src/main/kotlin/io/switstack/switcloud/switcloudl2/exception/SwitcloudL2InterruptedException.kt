package io.switstack.switcloud.switcloudl2.exception

/**
 * SwitcloudL2 interrupted exception class.
 *
 * @constructor Creates a SwitcloudL2 transaction interrupted exception. Can be
 * raised throughout the whole transaction, including polling.
 */
class SwitcloudL2InterruptedException(message: String) :
    SwitcloudL2Exception(message)
