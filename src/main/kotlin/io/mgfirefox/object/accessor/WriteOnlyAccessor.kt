package io.mgfirefox.`object`.accessor

interface WriteOnlyAccessor<in KeyT, in ValueT> {
    operator fun set(key: KeyT, value: ValueT)
}