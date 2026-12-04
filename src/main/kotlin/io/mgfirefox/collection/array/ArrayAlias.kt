package io.mgfirefox.collection.array

import io.mgfirefox.collection.list.KCArrayList
import io.mgfirefox.collection.list.KCList
import io.mgfirefox.collection.list.KCReadOnlyList
import io.mgfirefox.collection.list.KCWriteOnlyList

typealias KReadOnlyArray<ElementT> = KCReadOnlyList<ElementT>
typealias KWriteOnlyArray<ElementT> = KCWriteOnlyList<ElementT>
typealias KArray<ElementT> = KCList<ElementT>

typealias KFixedArray<ElementT> = KCArrayList<ElementT>