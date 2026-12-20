package io.mgfirefox.`object`.iterator

import kotlin.collections.Iterator

typealias KCReadOnlyIterator<ElementT> = Iterator<ElementT>
typealias KCWriteOnlyIterator<ElementT> = KCIterator<*>
typealias KCIterator<ElementT> = KCReadOnlyIterator<ElementT>