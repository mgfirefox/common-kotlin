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
import io.mgfirefox.`object`.accessor.ReadOnlyAccessor
import io.mgfirefox.`object`.countable.Countable
import io.mgfirefox.`object`.countable.isEmpty
import io.mgfirefox.utility.validation.validateFalse

interface ReadOnlyIndexAccessor<out ValueT> : ReadOnlyAccessor<Integer32, ValueT> {
    override fun get(@Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") index: Integer32): ValueT
}

val <ElementT, AccessorT> AccessorT.firstIndex: Integer32
// @formatter:off
    where AccessorT : ReadOnlyIndexAccessor<ElementT>, AccessorT : Countable // @formatter:on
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

        val firstIndex = Integer32.U0

        return firstIndex
    }

val <ElementT, AccessorT> AccessorT.lastIndex: Integer32
// @formatter:off
    where AccessorT : ReadOnlyIndexAccessor<ElementT>, AccessorT : Countable // @formatter:on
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
    where AccessorT : ReadOnlyIndexAccessor<ElementT>, AccessorT : Countable // @formatter:on
    get() {
        val indexes =
            if (isEmpty == Boolean.TRUE) Integer32.U0 rorng Integer32.U0 else firstIndex rorng lastIndex

        return indexes
    }

val <ElementT, AccessorT> AccessorT.reversedIndexes: RightOpenRange<Integer32>
// @formatter:off
        where AccessorT : ReadOnlyIndexAccessor<ElementT>, AccessorT : Countable // @formatter:on
    get() {
        val indexes =
            if (isEmpty == Boolean.TRUE) Integer32.U0 rorng Integer32.U0 else lastIndex rorng firstIndex

        return indexes
    }