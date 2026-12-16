package io.mgfirefox.utility.hash

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.equatable.Equatable

class HashCodeBuilder {
    private var hashCode: Integer32 = Integer32.of(29)

    fun add(any: Any?): HashCodeBuilder {
        val hashCode = Integer32.of(any.hashCode())

        return add(hashCode)
    }

    fun add(equatable: Equatable): HashCodeBuilder {
        val hashCode = equatable.getHashCode()

        return add(hashCode)
    }

    private fun add(hashCode: Integer32): HashCodeBuilder {
        this.hashCode *= MULTIPLIER
        this.hashCode += hashCode

        return this
    }

    fun build(): Integer32 {
        return hashCode
    }

    companion object {
        @JvmField
        val MULTIPLIER: Integer32 = Integer32.of(31)
    }
}