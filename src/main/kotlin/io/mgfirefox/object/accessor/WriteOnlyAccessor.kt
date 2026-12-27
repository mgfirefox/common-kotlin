package io.mgfirefox.`object`.accessor

interface WriteOnlyAccessor<in KeyT, in ElementT> {
    operator fun set(key: KeyT, element: ElementT)
}