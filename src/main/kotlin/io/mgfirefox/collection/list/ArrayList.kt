package io.mgfirefox.collection.list

import io.mgfirefox.collection.iterator.list.KCListIterator
import io.mgfirefox.collection.iterator.list.ListIterator
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.`object`.accessor.index.indexes
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.generic.element.DefaultElementStream
import io.mgfirefox.utility.validation.validateIndex
import io.mgfirefox.utility.validation.validateIndexForInsert

class ArrayList<ElementT>(private val arrayList: KCArrayList<ElementT>) :
    AbstractRandomAccessList<ElementT>() {
    override val count: Integer32
        get() = Integer32.of(arrayList.size)

    constructor(capacity: Integer32) : this(KCArrayList(capacity.unwrapInteger32()))

    constructor(list: KCReadOnlyList<ElementT>) : this(KCArrayList(list))

    override fun get(index: Integer32): ElementT {
        validateIndex(index, indexes)

        return arrayList[index.unwrapInteger32()]
    }

    override fun set(index: Integer32, element: ElementT) {
        validateIndex(index, indexes)

        arrayList[index.unwrapInteger32()] = element
    }

    override fun getIterator(): ListIterator<ElementT> {
        return Iterator()
    }

    override fun getIterator(index: Integer32): ListIterator<ElementT> {
        validateIndexForInsert(index, indexes)

        return Iterator(index)
    }

    override fun insertAt(index: Integer32, element: ElementT) {
        validateIndexForInsert(index, indexes)

        arrayList.add(index.unwrapInteger32(), element)
    }

    override fun removeAt(index: Integer32): ElementT {
        validateIndex(index, indexes)

        return arrayList.removeAt(index.unwrapInteger32())
    }

    override fun unwrapList(): KCList<ElementT> {
        return Wrapper()
    }

    companion object {
        @JvmStatic
        fun <ElementT> of(vararg elements: ElementT): ArrayList<ElementT> {
            val arrayList = ArrayList(arrayListOf(*elements))

            return arrayList
        }

        @JvmStatic
        fun <ElementT> from(iterable: ReadOnlyIterable<ElementT>): ArrayList<ElementT> {
            val arrayList = DefaultElementStream.fromIterable(iterable).toArrayList()

            return arrayList
        }
    }

    private inner class Iterator : AbstractRandomAccessList<ElementT>.Iterator {
        constructor() : super()

        constructor(index: Integer32) : super(index)

        override fun unwrapListIterator(): KCListIterator<ElementT> {
            return Wrapper()
        }

        private inner class Wrapper : AbstractRandomAccessList<ElementT>.Iterator.Wrapper()
    }

    private inner class Wrapper : AbstractRandomAccessList<ElementT>.Wrapper()
}