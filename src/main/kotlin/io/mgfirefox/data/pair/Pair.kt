package io.mgfirefox.data.pair

import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.`object`.convertible.string.utf.Utf16StringConvertible
import io.mgfirefox.`object`.equatable.Equatable

class Pair<out FirstT, out SecondT>(val first: FirstT, val second: SecondT) : Equatable,
    Utf16StringConvertible {
    constructor(pair: KPair<FirstT, SecondT>) : this(pair.first, pair.second)

    override fun equals(other: Any?): KBoolean {
        if (this === other) {
            return true
        }
        if (other !is Pair<*, *>) {
            return false
        }

        if (first != other.first) {
            return false
        }
        if (second != other.second) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        var result = first.hashCode()
        result = 31 * result + second.hashCode()

        return result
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