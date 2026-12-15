package io.mgfirefox.iterator.collection.array

typealias KCReadOnlyArrayIterator<ElementT> = ListIterator<ElementT>
typealias KCWriteOnlyArrayIterator<ElementT> = KCArrayIterator<in ElementT>
typealias KCArrayIterator<ElementT> = MutableListIterator<ElementT>