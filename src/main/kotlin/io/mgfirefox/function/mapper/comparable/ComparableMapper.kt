@file:JvmName("ComparableMapperUtility")

package io.mgfirefox.function.mapper.comparable

import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.function.mapper.Mapper
import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.comparable.KComparable

typealias ComparableMapper<ElementT, KeyT> = Mapper<ElementT, Comparable<KeyT>?>

fun <ElementT, ResultT, MapperT> wrapComparableMapper(
    comparableMapper: MapperT
): ComparableMapper<ElementT, ResultT>
// @formatter:off
    where MapperT : KComparableMapper<ElementT, ResultT> { // @formatter:on
    return { element -> comparableMapper(element)?.let { result -> Result(result) } }
}

fun <ElementT, ResultT, MapperT> MapperT.unwrapComparableMapper(
): KComparableMapper<ElementT, ResultT>
// @formatter:off
    where MapperT : ComparableMapper<ElementT, ResultT> { // @formatter:on
    return { element -> this(element)?.unwrapComparable() }
}

private class Result<ResultT>(val result: KComparable<ResultT>) : Comparable<ResultT> {
    override fun equals(other: Any?): KBoolean {
        if (this === other) {
            return true
        }

        if (other !is Result<*>) {
            return false
        }

        if (result != other.result) {
            return false
        }

        return true
    }

    override fun hashCode(): KInteger32 {
        return result.hashCode()
    }

    override fun compareWith(other: ResultT): Integer32 {
        return Integer32.of(result.compareTo(other))
    }

    override fun unwrapComparable(): KComparable<ResultT> {
        return Wrapper()
    }

    override fun toString(): KUtf16String {
        return result.toString()
    }

    private inner class Wrapper : KComparable<ResultT> {
        override fun equals(other: Any?): KBoolean {
            if (this === other) {
                return true
            }

            if (other !is KComparable<*>) {
                return false
            }

            if (this@Result.result != other) {
                return false
            }

            return true
        }

        override fun hashCode(): KInteger32 {
            return this@Result.hashCode()
        }

        override fun compareTo(other: ResultT): KInteger32 {
            return this@Result.compareWith(other).unwrapInteger32()
        }

        override fun toString(): KUtf16String {
            return this@Result.toString()
        }
    }
}