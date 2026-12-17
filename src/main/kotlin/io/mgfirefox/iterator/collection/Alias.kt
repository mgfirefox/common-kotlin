package io.mgfirefox.iterator.collection

import io.mgfirefox.iterator.KCReadOnlyIterator

typealias KCReadOnlyCollectionIterator<ElementT> = KCReadOnlyIterator<ElementT>
typealias KCWriteOnlyCollectionIterator<ElementT> = KCCollectionIterator<*>
typealias KCCollectionIterator<ElementT> = MutableIterator<ElementT>