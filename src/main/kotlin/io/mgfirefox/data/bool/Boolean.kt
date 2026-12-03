package io.mgfirefox.data.bool

import io.mgfirefox.`object`.comparable.Comparable
import io.mgfirefox.`object`.convertible.StringConvertible
import io.mgfirefox.`object`.equatable.Equatable

class Boolean private constructor(private val boolean: KBoolean) : Equatable, Comparable<Boolean>,
    StringConvertible {
    override fun equals(other: Any?): KBoolean {
        if (this === other) {
            return true
        }
        if (other !is Boolean) {
            return false
        }

        if (boolean != other.boolean) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return boolean.hashCode()
    }

    override fun compareTo(other: Boolean): Int {
        return boolean.compareTo(other.boolean)
    }

    operator fun not(): Boolean {
        return of(boolean.not())
    }

    fun unwrapBoolean(): KBoolean {
        return boolean
    }

    override fun toString(): String {
        return boolean.toString()
    }

    companion object {
        @JvmStatic
        val FALSE = Boolean(false)
        @JvmStatic
        val TRUE = Boolean(true)

        @JvmStatic
        fun of(boolean: KBoolean): Boolean {
            if (boolean) {
                return TRUE
            }

            return FALSE
        }
    }
}