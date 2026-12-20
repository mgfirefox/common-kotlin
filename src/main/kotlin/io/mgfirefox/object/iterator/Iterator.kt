package io.mgfirefox.`object`.iterator

interface Iterator<ElementT> : ReadOnlyIterator<ElementT>, WriteOnlyIterator<ElementT> {
    fun unwrapIterator(): KCIterator<ElementT>
}