package io.mgfirefox.collection.set

import io.mgfirefox.collection.iterator.KCCollectionIterator
import io.mgfirefox.collection.iterator.set.SetIterator
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.generic.element.DefaultElementStream

class LinkedHashSet<ElementT>(private val linkedHashSet: KCLinkedHashSet<ElementT>) :
    AbstractSet<ElementT>() {
    override val count: Integer32
        get() = Integer32.of(linkedHashSet.size)

    constructor(capacity: Integer32) : this(KCLinkedHashSet(capacity.unwrapInteger32()))

    constructor(set: KCReadOnlySet<ElementT>) : this(KCLinkedHashSet(set))

    override fun isContaining(element: ElementT): Boolean {
        return Boolean.of(element in linkedHashSet)
    }

    override fun getIterator(): SetIterator<ElementT> {
        val iterator = Iterator(linkedHashSet.iterator())

        return iterator
    }

    override fun insert(element: ElementT): Boolean {
        val isElementInserted = Boolean.of(linkedHashSet.add(element))

        return isElementInserted
    }

    override fun remove(element: ElementT): Boolean {
        return Boolean.of(linkedHashSet.remove(element))
    }

    override fun unwrapSet(): KCSet<ElementT> {
        return Wrapper()
    }

    companion object {
        @JvmStatic
        fun <ElementT> of(vararg elements: ElementT): LinkedHashSet<ElementT> {
            val linkedHashSet = LinkedHashSet(linkedSetOf(*elements))

            return linkedHashSet
        }

        @JvmStatic
        fun <ElementT> from(iterable: ReadOnlyIterable<ElementT>): LinkedHashSet<ElementT> {
            val linkedHashSet = DefaultElementStream.fromIterable(iterable)

            return linkedHashSet.toLinkedHashSet()
        }
    }

    private inner class Iterator(private val iterator: KCCollectionIterator<ElementT>) :
        AbstractSet<ElementT>.Iterator() {
        override fun unwrapCollectionIterator(): KCCollectionIterator<ElementT> {
            return Wrapper()
        }

        override fun onNextRetrieved(): Optional<ElementT> {
            super.onNextRetrieved()

            val nextElement: ElementT = iterator.next()

            return Optional.of(nextElement)
        }

        override fun onCurrentRemoved() {
            super.onCurrentRemoved()

            iterator.remove()
        }

        private inner class Wrapper : AbstractSet<ElementT>.Iterator.Wrapper()
    }

    private inner class Wrapper : AbstractSet<ElementT>.Wrapper()
}