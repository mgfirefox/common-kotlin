package io.mgfirefox.`object`.accessor.index

import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.range.open.RightOpenRange
import io.mgfirefox.`object`.accessor.Accessor
import io.mgfirefox.`object`.countable.Countable

interface IndexAccessor<ValueT> : Accessor<Integer32, ValueT>, ReadOnlyIndexAccessor<ValueT>,
    WriteOnlyIndexAccessor<ValueT> {
    override fun get(@Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") index: Integer32): ValueT
    override fun set(
        @Suppress("PARAMETER_NAME_CHANGED_ON_OVERRIDE") index: Integer32, value: ValueT
    )
}

val <ElementT, AccessorT> AccessorT.firstIndex: Integer32
// @formatter:off
    where AccessorT : IndexAccessor<ElementT>, AccessorT : Countable // @formatter:on
    get() {
        val accessor: ReadOnlyIndexAccessor<*> = this
        if (accessor is Countable) {
            return accessor.firstIndex
        }

        throw UnknownError()
    }

val <ElementT, AccessorT> AccessorT.lastIndex: Integer32
// @formatter:off
    where AccessorT : IndexAccessor<ElementT>, AccessorT : Countable // @formatter:on
    get() {
        val accessor: ReadOnlyIndexAccessor<*> = this
        if (accessor is Countable) {
            return accessor.lastIndex
        }

        throw UnknownError()
    }

val <ElementT, AccessorT> AccessorT.indexes: RightOpenRange<Integer32>
// @formatter:off
    where AccessorT : IndexAccessor<ElementT>, AccessorT : Countable // @formatter:on
    get() {
        val accessor: ReadOnlyIndexAccessor<*> = this
        if (accessor is Countable) {
            return accessor.indexes
        }

        throw UnknownError()
    }

val <ElementT, AccessorT> AccessorT.reversedIndexes: RightOpenRange<Integer32>
// @formatter:off
        where AccessorT : IndexAccessor<ElementT>, AccessorT : Countable // @formatter:on
    get() {
        val accessor: ReadOnlyIndexAccessor<*> = this
        if (accessor is Countable) {
            return accessor.reversedIndexes
        }

        throw UnknownError()
    }