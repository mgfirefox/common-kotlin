package io.mgfirefox.collection.array

import io.mgfirefox.collection.list.KCArrayList
import io.mgfirefox.collection.list.KCList
import io.mgfirefox.collection.list.KCReadOnlyList
import io.mgfirefox.collection.list.KCWriteOnlyList

typealias KCReadOnlyArray<ElementT> = KCReadOnlyList<ElementT>
typealias KCWriteOnlyArray<ElementT> = KCWriteOnlyList<ElementT>
typealias KCArray<ElementT> = KCList<ElementT>

typealias KCFixedArray<ElementT> = KCArrayList<ElementT>