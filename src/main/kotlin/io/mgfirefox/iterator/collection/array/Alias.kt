package io.mgfirefox.iterator.collection.array

import io.mgfirefox.iterator.collection.list.KCListIterator
import io.mgfirefox.iterator.collection.list.KCReadOnlyListIterator
import io.mgfirefox.iterator.collection.list.KCWriteOnlyListIterator

typealias KCReadOnlyArrayIterator<ElementT> = KCReadOnlyListIterator<ElementT>
typealias KCWriteOnlyArrayIterator<ElementT> = KCWriteOnlyListIterator<ElementT>
typealias KCArrayIterator<ElementT> = KCListIterator<ElementT>