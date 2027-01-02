package io.mgfirefox.`object`.comparator

import kotlin.Comparator

typealias KWriteOnlyComparator<ElementT> = Comparator<in ElementT>
typealias KComparator<ElementT> = Comparator<ElementT>