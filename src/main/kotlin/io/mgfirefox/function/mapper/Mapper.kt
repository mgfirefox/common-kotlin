@file:JvmName("MapperUtility")

package io.mgfirefox.function.mapper

typealias Mapper<ElementT, ResultT> = (ElementT) -> ResultT

fun <ElementT, ResultT> KMapper<ElementT, ResultT>.wrapMapper(): Mapper<ElementT, ResultT> {
    return this
}

fun <ElementT, ResultT> Mapper<ElementT, ResultT>.unwrapMapper(): KMapper<ElementT, ResultT> {
    return this
}