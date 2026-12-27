package io.mgfirefox.`object`.accessor.key

import io.mgfirefox.`object`.accessor.Accessor

interface KeyAccessor<in KeyT, ValueT> : Accessor<KeyT, ValueT>, ReadOnlyKeyAccessor<KeyT, ValueT>,
    WriteOnlyKeyAccessor<KeyT, ValueT> {
    override fun set(key: KeyT, @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") value: ValueT)
}