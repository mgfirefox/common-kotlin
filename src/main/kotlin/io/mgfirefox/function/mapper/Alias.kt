package io.mgfirefox.function.mapper

import java.util.function.Function

typealias KMapper<ElementT, ResultT> = (ElementT) -> ResultT

typealias JUFMapper<ElementT, ResultT> = Function<in ElementT, out ResultT>