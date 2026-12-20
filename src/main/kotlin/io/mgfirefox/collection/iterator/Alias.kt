package io.mgfirefox.collection.iterator

import io.mgfirefox.`object`.iterator.KCReadOnlyIterator

typealias KCReadOnlyCollectionIterator<ElementT> = KCReadOnlyIterator<ElementT>
typealias KCWriteOnlyCollectionIterator<ElementT> = KCCollectionIterator<*>
typealias KCCollectionIterator<ElementT> = MutableIterator<ElementT>