package io.mgfirefox.utility.hash

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.equatable.Equatable

class HashBuilder {
    private var hashCode: Integer32 = Integer32.of(29)

    fun add(any: Any?): HashBuilder {
        val integer32 = Integer32.of(any.hashCode())

        return add(integer32)
    }

    fun add(equatable: Equatable): HashBuilder {
        val integer32 = equatable.getHashCode()

        return add(integer32)
    }

    private fun add(integer32: Integer32): HashBuilder {
        hashCode *= MULTIPLIER
        hashCode += integer32

        return this
    }

    fun build(): Integer32 {
        return hashCode
    }

    companion object {
        @JvmField
        val MULTIPLIER = Integer32.of(31)
    }
}