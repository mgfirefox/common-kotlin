// @formatter:off
@file:JvmName("IndexAccessorUtility")
@file:JvmMultifileClass
// @formatter:on

package io.mgfirefox.`object`.accessor.index

import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.range.open.RightOpenRange
import io.mgfirefox.data.range.rorng
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.ArgumentNotValidException
import io.mgfirefox.exception.valid.ArgumentPropertyNotValidException
import io.mgfirefox.`object`.accessor.WriteOnlyAccessor
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.countable.isEmpty
import io.mgfirefox.utility.validation.validateFalse

interface WriteOnlyIndexAccessor<in ElementT> : WriteOnlyAccessor<Integer32, ElementT> {
    override fun set(
        @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") index: Integer32, element: ElementT
    )
}

val <ElementT, AccessorT> AccessorT.firstIndex: Integer32
// @formatter:off
    where AccessorT : WriteOnlyIndexAccessor<ElementT>, AccessorT : Countable // @formatter:on
    get() {
        try {
            isEmpty.validateFalse(Utf16String.of("isEmpty"))
        } catch (e: ArgumentNotValidException) {
            when (e.argumentName) {
                Utf16String.of("isEmpty") -> {
                    throw ArgumentPropertyNotValidException(Utf16String.of("this"), e.argumentName,
                        isEmpty, e.reason)
                }
            }

            throw e
        }

        return Integer32.U0
    }

val <ElementT, AccessorT> AccessorT.lastIndex: Integer32
// @formatter:off
    where AccessorT : WriteOnlyIndexAccessor<ElementT>, AccessorT : Countable // @formatter:on
    get() {
        try {
            isEmpty.validateFalse(Utf16String.of("isEmpty"))
        } catch (e: ArgumentNotValidException) {
            when (e.argumentName) {
                Utf16String.of("isEmpty") -> {
                    throw ArgumentPropertyNotValidException(Utf16String.of("this"), e.argumentName,
                        isEmpty, e.reason)
                }
            }

            throw e
        }

        val lastIndex = count - Integer32.P1

        return lastIndex
    }

val <ElementT, AccessorT> AccessorT.indexes: RightOpenRange<Integer32>
// @formatter:off
    where AccessorT : WriteOnlyIndexAccessor<ElementT>, AccessorT : Countable // @formatter:on
    get() {
        val indexes =
            if (isEmpty == Boolean.TRUE) Integer32.U0 rorng Integer32.U0 else firstIndex rorng lastIndex

        return indexes
    }

val <ElementT, AccessorT> AccessorT.reversedIndexes: RightOpenRange<Integer32>
// @formatter:off
    where AccessorT : WriteOnlyIndexAccessor<ElementT>, AccessorT : Countable // @formatter:on
    get() {
        val indexes =
            if (isEmpty == Boolean.TRUE) Integer32.U0 rorng Integer32.U0 else lastIndex rorng firstIndex

        return indexes
    }

fun <ElementT, AccessorT> AccessorT.setAll(indexes: RightOpenRange<Integer32>, element: ElementT)
// @formatter:off
    where AccessorT : WriteOnlyIndexAccessor<ElementT> { // @formatter:on
    for (index: Integer32 in indexes) {
        this[index] = element
    }
}

fun <ElementT, AccessorT> AccessorT.setAll(element: ElementT)
// @formatter:off
    where AccessorT : WriteOnlyIndexAccessor<ElementT>, AccessorT : Countable { // @formatter:on
    setAll(indexes, element)
}