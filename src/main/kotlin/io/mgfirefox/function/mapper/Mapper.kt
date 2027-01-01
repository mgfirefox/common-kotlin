@file:JvmName("MapperUtility")

package io.mgfirefox.function.mapper

typealias Mapper<ElementT, ResultT> = (ElementT) -> ResultT

fun <ElementT, ResultT, MapperT> wrapMapper(mapper: MapperT): Mapper<ElementT, ResultT>
// @formatter:off
    where MapperT : KMapper<ElementT, ResultT> { // @formatter:on
    return mapper
}

fun <ElementT, ResultT, MapperT> MapperT.unwrapMapper(): KMapper<ElementT, ResultT>
// @formatter:off
    where MapperT : Mapper<ElementT, ResultT> { // @formatter:on
    return this
}