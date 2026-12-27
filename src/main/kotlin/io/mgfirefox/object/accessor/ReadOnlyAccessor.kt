package io.mgfirefox.`object`.accessor

interface ReadOnlyAccessor<in KeyT, out ValueT> {
    operator fun get(key: KeyT): ValueT
}