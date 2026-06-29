package io.switstack.switcloud.switcloudl2

import io.switstack.switcloud.switcloudl2.exception.SwitcloudL2Exception
import io.switstack.switcloud.switcloudl2.helpers.CardInterfaceOrErrorType

/**
 * Interface class for GLA service
 */
interface IGla {

    /**
     * Configures entry point's data model.
     *
     * @param [config] config Entry point data model.
     *
     *     | Tag      | Description                                            |
     *     | :------- | :----------------------------------------------------- |
     *     | 0xDFA00B | Autorun. Fixed amount for contactless transactions     |
     *     | 0xDFA00C | Skip polling. Card polling not performed on first      |
     *     |          | start B                                                |
     *     | 0xDFA011 | RFU (dedicated to ASPRD)                               |
     *     | 0xDFA013 | RFU (dedicated to TIDAS)                               |
     *     | 0xDFA021 | Signal mode output                                     |
     *     | 0xDFA025 | Reference transaction type. Combination filter         |
     * @throws [SwitcloudL2Exception]
     */
    fun configureEntryPoint(config: ByteArray)

    /**
     * Adds a combination configuration.
     *
     * @param combination Combination data (TLV stream, see table below).
     *
     *     | Tag                      | Description                            |
     *     | :--- | :------- | :----- | :------------------------------------- |
     *     | 0xE1 |          |        | Combination (constructed)              |
     *     |      | 0xDF810C |        | Kernel identifier                      |
     *     |      | 0x9F06   |        | Application identifier                 |
     *     |      | 0x9C     |        | Transaction type                       |
     *     |      | 0xDFA010 |        | Partial selection                      |
     *     |      | 0xE2     |        | Configuration (constructed)            |
     *     |      |          | {TLV}* | See kernel identifier's specifications |
     * @throws [SwitcloudL2Exception]
     */
    fun addCombination(combination: ByteArray)

    /**
     * Performs pre-processing on the registered kernels (Entry Point Start A).
     *
     * @warning Kernel C-2, kernel C-8 and other kernels use different tags for
     *          same signals. moka's entry point integrates a mode so signals
     *          may be formatted depending on Level 3 requests.
     *
     * @param data Pre-processing data (TLV stream, see table below).
     *
     *     | Tag    | Description                   |
     *     | :----- | :---------------------------- |
     *     | 0x9A   | Transaction date              |
     *     | 0x9C   | Transaction type              |
     *     | 0x5F2A | Transaction currency code     |
     *     | 0x5F36 | Transaction currency exponent |
     *     | 0x9F02 | Amount, authorized            |
     *     | 0x9F03 | Amount, other                 |
     *
     * @return A pair containing the pre-processing result (TLV stream, see
     * tables below) and a boolean flag indicating whether the transaction
     * should continue.
     *
     *     Start A Outbound for C-2 kernel.
     *
     *     | Tag      | Description                        |
     *     | :------- | :--------------------------------- |
     *     | 0xDFA022 | Number of allowed applications     |
     *     | 0xDF8116 | User interface request data        |
     *     | 0xDF8129 | Outcome parameters set             |
     *
     *     Start A Outbound - Other Kernels.
     *
     *     | Tag      | Description                        |
     *     | :------- | :--------------------------------- |
     *     | 0xDFA022 | Number of allowed applications     |
     *     | 0x9F8205 | User interface request data        |
     *     | 0x9F8210 | Outcome parameters set             |
     * @throws [SwitcloudL2Exception]
     */
    fun preProcessing(data: ByteArray): Pair<ByteArray?, Boolean>

    /**
     * Performs protocol activation (Entry Point Start B).
     *
     * @param [data] data as following:
     *        <table>
     *        <caption id="issuer_data">Issuer Data</caption>
     *        <tr><th>Tag      <th>Description
     *        <tr><td>0x71     <td>Issuer script #1
     *        <tr><td>0x72     <td>Issuer script #2
     *        <tr><td>0x8A     <td>Authorization response code
     *        <tr><td>0x91     <td>Issuer authentication data
     *        </table>
     * @return Detected card type.
     * @throws [SwitcloudL2Exception]
     */
    fun protocolActivation(data: ByteArray?): CardInterfaceOrErrorType

    /**
     * Performs combination selection (Entry Point Start C).
     *
     * @param [out] continue_tx Indicates whether or not to continue the
     *        transaction.
     * @return A pair containing the combination selection result (TLV stream)
     *         as ByteArray and a boolean flag indicating whether the
     *         transaction should continue.
     * @throws [SwitcloudL2Exception]
     */
    fun combinationSelection(): Pair<ByteArray, Boolean>

    /**
     * @brief RFU.
     *
     * @return A list of candidates.
     * @throws [SwitcloudL2Exception]
     */
    fun buildContactlessCandidatesList(): ByteArray

    /**
     * Performs candidate selection.
     *
     * @param candidate Candidate index.
     * @throws [SwitcloudL2Exception]
     */
    fun selectContactlessCandidate(candidate: Byte)

    /**
     * Performs kernel activation (Entry Point Start D).
     *
     * @param [data] data DET signal as following:
     *        <table>
     *        <caption id="det_signal">DET Signal</caption>
     *        <tr><th>Tag      <th>Description
     *        <tr><td>0xED     <td>DET signal
     *        </table>
     *
     * @return Kernel activation result (TLV stream, see tables below).
     *
     *     Start D Outbound - C-2 kernel.
     *
     *     | Tag                 | Description                        |
     *     | :------- | :------- | :--------------------------------- |
     *     | 0xE7     |          | moka signal (constructed)          |
     *     |          | 0xDFA009 | ODA errors                         |
     *     |          | 0xDFA020 | Contactless transaction limit      |
     *     |          | 0xDFA028 | Kernel errors                      |
     *     | 0xDF8116 |          | User interface request data        |
     *     | 0xDF8129 |          | Outcome parameters set             |
     *     | 0xFF8105 |          | Data record (constructed)          |
     *     |          | {TLV}*   | See specifications                 |
     *     | 0xFF8106 |          | Discretionary data (constructed)   |
     *     |          | {TLV}*   | See specifications                 |
     *     |          | 0xDF8115 | Error indication                   |
     *
     *     Start D Outbound - Other kernels.
     *
     *     | Tag                 | Description                        |
     *     | :------- | :------- | :--------------------------------- |
     *     | 0xE7     |          | moka signal (constructed)          |
     *     |          | 0xDFA009 | ODA errors                         |
     *     |          | 0xDFA020 | Contactless transaction limit      |
     *     |          | 0xDFA028 | Kernel errors                      |
     *     | 0x9F8205 |          | User interface request data        |
     *     | 0x9F8210 |          | Outcome parameters set             |
     *     | 0xBF8102 |          | Data record (constructed)          |
     *     |          | {TLV}*   | See specifications                 |
     *     | 0xBF8103 |          | Discretionary data (constructed)   |
     *     |          | {TLV}*   | See specifications                 |
     *     |          | 0x9F8204 | Error indication                   |
     * @throws [SwitcloudL2Exception]
     */
    fun kernelActivation(data: ByteArray?): ByteArray

    /**
     * Initiates **contact** card processing.
     *
     * Do not use for a contactless transaction. Instead use
     * [protocolActivation], [combinationSelection] and [kernelActivation].
     *
     * @param data Transaction related data as following:
     *     | Tag      | Description                        |
     *     | :------- | :--------------------------------- |
     *     | 0x9A     | Transaction date                   |
     *     | 0x9C     | Transaction type                   |
     *     | 0x5F2A   | Transaction currency code          |
     *     | 0x5F36   | Transaction currency exponent.     |
     *     | 0x9F02   | Amount, authorized                 |
     *     | 0x9F03   | Amount, other                      |
     *     | 0x9F21   | Time                               |
     *     | 0x9F41   | Transaction sequence counter       |
     *     | 0xDFA56  | Forced online                      |
     * @return Initiation data (TBD).
     * @throws [SwitcloudL2Exception]
     */
    fun initiateCardProcessing(data: ByteArray): ByteArray

    /**
     * Completes card processing.
     *
     * Do not use for a contactless transaction. Instead use
     * [protocolActivation], [combinationSelection] and [kernelActivation].
     *
     * @param data Completion data (TLV stream). The completion data are:
     *        | Tag      | Description                                                   |
     *        | :------- | :------------------------------------------------------------ |
     *        | 0x71     | Issuer script #1 (optional)                                   |
     *        | 0x72     | Issuer script #2 (optional)                                   |
     *        | 0x8A     | Authorization response code (absent if unable to go online)   |
     *        | 0x91     | Issuer authentication data (absent if unable to go online)    |
     *        | 0xDF8114 | Reference control parameter (AAC if declined; TC if approved) |
     * @return Completion data (TBD).
     * @throws [SwitcloudL2Exception]
     */
    fun completeCardProcessing(data: ByteArray): ByteArray

    /**
     * Flushes all CAPKs from the system.
     *
     * @throws [SwitcloudL2Exception]
     */
    fun flushCAKeys()

    /**
     * Add a CAPK (Certificate Authority Public Key).
     *
     * @param capk CAPK.
     *     | Tag      | Description                           |
     *     | :------- | :------------------------------------ |
     *     | 0xDFA023 | moka certificate authority public key |
     *
     *     The moka certificate authority structure contains the following data:
     *
     *     | Data            | Length       | Description                      |
     *     | :-------------- | :------      | :------------------------------- |
     *     | RID             | 5 bytes      | Application brand identifier     |
     *     | Index           | 1 byte       | Key index                        |
     *     | Hash indicator  | 1 byte       | RFU                              |
     *     | Algo. indicator | 1 byte       | RFU                              |
     *     | Modulus length  | 2 bytes      | Key modulus length               |
     *     | Modulus         | 256 bytes    | Key modulus (padded to 256 bytes |
     *     |                 |              | with zeros                       |
     *     | Exponent length | 1 byte       | Public exponent length           |
     *     | Exponent        | 1 or 3 bytes | Public exponent                  |
     *     | Hash            | 20 bytes     | RFU                              |
     * @throws [SwitcloudL2Exception]
     */
    fun addCAKey(capk: ByteArray)

    /**
     * Flushes all CRLs from the system.
     *
     * @throws [SwitcloudL2Exception]
     */
    fun flushRevokedCertificates()

    /**
     * Adds a revoked certificate into the system.
     *
     * @param certificate Certificate.
     *
     *     | Tag      | Descript                 |
     *     | :------- | :----------------------- |
     *     | 0xDFA024 | moka revoked certificate |
     *
     *     The moka revoked certificate structure contains the following data:
     *
     *     | Data            | Length       | Description                  |
     *     | :-------------- | :------      | :--------------------------- |
     *     | RID             | 5 bytes      | Application brand identifier |
     *     | Index           | 1 byte       | Key index                    |
     *     | Serial number   | 3 bytes      | Key serial number            |
     * @throws [SwitcloudL2Exception]
     */
    fun addRevokedCertificate(certificate: ByteArray)

    /**
     * Fetches a tag from the kernel database used to process card.
     *
     * @param tags Tag to fetch.
     * @return Tag with its corresponding value (TLV stream).
     */
    fun getTag(tags: ByteArray): ByteArray?
}
