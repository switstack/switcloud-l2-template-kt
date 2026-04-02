package io.switstack.switcloud.switcloudl2.exception

/**
 * SwitcloudL2 reader exception class.
 *
 * @constructor Creates a SwitcloudL2 reader exception.
 */
class SwitcloudL2ReaderException(val errorCode: Int) : RuntimeException("Error Code: $errorCode")
