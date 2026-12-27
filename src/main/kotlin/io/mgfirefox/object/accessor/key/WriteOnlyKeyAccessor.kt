package io.mgfirefox.`object`.accessor.key

import io.mgfirefox.`object`.accessor.WriteOnlyAccessor

interface WriteOnlyKeyAccessor<in KeyT, in ValueT> : WriteOnlyAccessor<KeyT, ValueT> {
    override fun set(key: KeyT, value: ValueT)
}