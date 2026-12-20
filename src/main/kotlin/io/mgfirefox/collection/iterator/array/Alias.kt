package io.mgfirefox.collection.iterator.array

import io.mgfirefox.collection.iterator.list.KCListIterator
import io.mgfirefox.collection.iterator.list.KCReadOnlyListIterator
import io.mgfirefox.collection.iterator.list.KCWriteOnlyListIterator

typealias KCReadOnlyArrayIterator<ElementT> = KCReadOnlyListIterator<ElementT>
typealias KCWriteOnlyArrayIterator<ElementT> = KCWriteOnlyListIterator<ElementT>
typealias KCArrayIterator<ElementT> = KCListIterator<ElementT>