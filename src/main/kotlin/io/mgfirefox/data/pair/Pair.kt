@file:JvmName("PairUtility")

package io.mgfirefox.data.pair

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible
import io.mgfirefox.`object`.equatable.Equatable
import io.mgfirefox.utility.hash.HashCodeBuilder

class Pair<out FirstT, out SecondT>(val first: FirstT, val second: SecondT) : Equatable,
    Utf16StringConvertible {
    constructor(pair: KPair<FirstT, SecondT>) : this(pair.first, pair.second)

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is Pair<*, *>) {
            return Boolean.FALSE
        }

        if (first != other.first) {
            return Boolean.FALSE
        }
        if (second != other.second) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val builder = HashCodeBuilder()

        buildHashCode(builder)

        val hashCode = builder.build()

        return hashCode
    }

    private fun buildHashCode(builder: HashCodeBuilder) {
        builder.add(first).add(second)
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    fun unwrapPair(): KPair<FirstT, SecondT> {
        return KPair(first, second)
    }

    override fun toUtf16String(): Utf16String {
        return Utf16String.of("($first, $second)")
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
    }

    companion object
}

infix fun <FirstT, SecondT> FirstT.with(second: SecondT): Pair<FirstT, SecondT> {
    return Pair(this, second)
}