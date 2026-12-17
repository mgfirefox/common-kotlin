package io.mgfirefox.iterator.collection.list

import kotlin.collections.ListIterator

typealias KCReadOnlyListIterator<ElementT> = ListIterator<ElementT>
typealias KCWriteOnlyListIterator<ElementT> = KCListIterator<in ElementT>
typealias KCListIterator<ElementT> = MutableListIterator<ElementT>