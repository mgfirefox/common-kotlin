// @formatter:off
@file:JvmName("KeyAccessorUtility")
@file:JvmMultifileClass
// @formatter:on

package io.mgfirefox.`object`.accessor.key

import io.mgfirefox.`object`.accessor.WriteOnlyAccessor
import io.mgfirefox.`object`.iterable.ReadOnlyIterable

interface WriteOnlyKeyAccessor<in KeyT, in ValueT> : WriteOnlyAccessor<KeyT, ValueT> {
    override fun set(key: KeyT, @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") value: ValueT)
}

fun <KeyT, ValueT, AccessorT> AccessorT.setAll(keys: ReadOnlyIterable<KeyT>, value: ValueT)
// @formatter:off
    where AccessorT : WriteOnlyKeyAccessor<KeyT, ValueT> { // @formatter:on
    for (key: KeyT in keys) {
        this[key] = value
    }
}