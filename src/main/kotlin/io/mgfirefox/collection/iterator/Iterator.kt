package io.mgfirefox.collection.iterator

interface Iterator<ElementT> : ReadOnlyIterator<ElementT>, WriteOnlyIterator<ElementT> {
    fun unwrapIterator(): KCIterator<ElementT>
}