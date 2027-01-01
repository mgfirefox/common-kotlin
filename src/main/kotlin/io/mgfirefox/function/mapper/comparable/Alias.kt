package io.mgfirefox.function.mapper.comparable

import io.mgfirefox.function.mapper.KMapper
import io.mgfirefox.`object`.comparable.KComparable

typealias KComparableMapper<ElementT, ResultT> = KMapper<ElementT, KComparable<ResultT>?>