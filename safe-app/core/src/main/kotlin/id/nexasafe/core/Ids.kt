package id.nexasafe.core

import java.util.UUID

/** New ids in the upper-case UUID form CapCut writes. */
object Ids {
    fun newId(): String = UUID.randomUUID().toString().uppercase()
}
