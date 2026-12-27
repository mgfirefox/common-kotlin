package io.mgfirefox.`object`.accessor

interface ReadOnlyAccessor<in KeyT, out ElementT> {
    operator fun get(key: KeyT): ElementT
}