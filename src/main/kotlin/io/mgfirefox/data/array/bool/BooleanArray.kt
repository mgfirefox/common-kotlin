package io.mgfirefox.data.array.bool

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.exception.valid.argument.index.IndexNotValidException
import io.mgfirefox.function.initializer.Initializer
import io.mgfirefox.`object`.accessor.index.IndexAccessor
import io.mgfirefox.`object`.container.Container
import io.mgfirefox.`object`.convertible.StringConvertible
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.equatable.Equatable

class BooleanArray(private val array: KBooleanArray) : Countable, Equatable, IndexAccessor<Boolean>,
    Container<Boolean>, StringConvertible {
    override val count: Int
        get() = array.size

    constructor(count: Int, initializer: Initializer<Boolean>) : this(
        KBooleanArray(count) { index -> initializer(index).unwrapBoolean() })

    override fun equals(other: Any?): KBoolean {
        if (this === other) {
            return true
        }
        if (other !is BooleanArray) {
            return false
        }

        if (!array.contentEquals(other.array)) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        return array.contentHashCode()
    }

    override fun get(index: Int): Boolean {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        return Boolean.of(array[index])
    }

    override fun set(index: Int, element: Boolean) {
        if (!isIndexValid(index)) {
            throw IndexNotValidException(index, count)
        }

        array[index] = element.unwrapBoolean()
    }

    override fun contains(element: Boolean): KBoolean {
        return element.unwrapBoolean() in array
    }

    private fun isIndexValid(index: Int): KBoolean {
        return index in array.indices
    }

    fun unwrapBooleanArray(): KBooleanArray {
        return array
    }

    override fun toString(): String {
        return array.contentToString()
    }

    companion object {
        @JvmStatic
        fun of(vararg elements: Boolean): BooleanArray {
            return BooleanArray(elements.size) { index -> elements[index] }
        }
    }
}