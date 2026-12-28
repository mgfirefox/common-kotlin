@file:JvmName("CountableUtility")

package io.mgfirefox.`object`.countable

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32

interface Countable {
    val count: Integer32
}

@get:JvmName("getIsEmpty")
val Countable.isEmpty: Boolean
    get() = Boolean.of(count <= Integer32.U0)