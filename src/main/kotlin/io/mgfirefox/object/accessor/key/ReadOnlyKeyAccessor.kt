package io.mgfirefox.`object`.accessor.key

import io.mgfirefox.`object`.accessor.ReadOnlyAccessor

interface ReadOnlyKeyAccessor<in KeyT, out ValueT> : ReadOnlyAccessor<KeyT, ValueT> {
    override fun get(key: KeyT): ValueT
}