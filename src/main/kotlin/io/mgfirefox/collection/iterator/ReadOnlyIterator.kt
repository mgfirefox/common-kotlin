package io.mgfirefox.collection.iterator

interface ReadOnlyIterator<out ElementT> {
    fun hasNext(): Boolean
    fun getNext(): ElementT

    fun unwrapReadOnlyIterator(): KCReadOnlyIterator<ElementT>
}