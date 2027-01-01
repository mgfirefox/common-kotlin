@file:JvmName("MapperUtility")

package io.mgfirefox.function.mapper

typealias Mapper<ElementT, ResultT> = (ElementT) -> ResultT

fun <ElementT, ResultT, MapperT> wrapMapper(mapper: MapperT): Mapper<ElementT, ResultT>
// @formatter:off
    where MapperT : KMapper<ElementT, ResultT> { // @formatter:on
    return mapper
}

private fun <ElementT, ResultT, MapperT> wrapMapper(mapper: MapperT): Mapper<ElementT, ResultT>
// @formatter:off
        where MapperT : JUFMapper<ElementT, ResultT> { // @formatter:on
    return wrapMapper(mapper.toMapper())
}

fun <ElementT, ResultT, MapperT> MapperT.unwrapMapper(): KMapper<ElementT, ResultT>
// @formatter:off
    where MapperT : Mapper<ElementT, ResultT> { // @formatter:on
    return this
}

fun <ElementT, ResultT, MapperT> MapperT.unwrapJavaMapper(): JUFMapper<ElementT, ResultT>
// @formatter:off
        where MapperT : Mapper<ElementT, ResultT> { // @formatter:on
    return unwrapMapper().toJavaMapper()
}

private fun <ElementT, ResultT, MapperT> MapperT.toMapper(): KMapper<ElementT, ResultT>
// @formatter:off
    where MapperT : JUFMapper<ElementT, ResultT> { // @formatter:on
    return { element -> apply(element) }
}

private fun <ElementT, ResultT, MapperT> MapperT.toJavaMapper(): JUFMapper<ElementT, ResultT>
// @formatter:off
    where MapperT : KMapper<ElementT, ResultT> { // @formatter:on
    return { element -> this(element) }
}