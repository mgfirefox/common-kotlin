package io.mgfirefox.collection.map

import io.mgfirefox.collection.Collection
import io.mgfirefox.collection.KCCollection
import io.mgfirefox.collection.ReadOnlyCollection
import io.mgfirefox.collection.iterator.CollectionIterator
import io.mgfirefox.collection.iterator.KCCollectionIterator
import io.mgfirefox.collection.iterator.map.MapIterator
import io.mgfirefox.collection.iterator.set.SetIterator
import io.mgfirefox.collection.set.KCSet
import io.mgfirefox.collection.set.ReadOnlySet
import io.mgfirefox.collection.set.Set
import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.element.pair.DefaultPairStream
import io.mgfirefox.utility.validation.validateKey

class LinkedHashMap<KeyT, ValueT>(private val linkedHashMap: KCLinkedHashMap<KeyT, ValueT>) :
    AbstractMap<KeyT, ValueT>() {
    private val _entries = EntrySet()

    private val _keys: Set<KeyT> = KeySet()
    private val _values: Collection<ValueT> = ValueCollection()

    override val count: Integer32
        get() = Integer32.of(linkedHashMap.size)

    override val keys: ReadOnlySet<KeyT>
        get() = _keys
    override val values: ReadOnlyCollection<ValueT>
        get() = _values

    constructor(capacity: Integer32) : this(KCLinkedHashMap(capacity.unwrapInteger32()))

    constructor(map: KCReadOnlyMap<KeyT, ValueT>) : this(KCLinkedHashMap(map))

    override fun get(key: KeyT): ValueT {
        validateKey(key, keys)

        return linkedHashMap[key]!!
    }

    override fun set(key: KeyT, value: ValueT) {
        linkedHashMap[key] = value
    }

    override fun containsKey(key: KeyT): Boolean {
        return Boolean.of(linkedHashMap.containsKey(key))
    }

    override fun getIterator(): MapIterator<KeyT, ValueT> {
        val iterator = Iterator(linkedHashMap.iterator())

        return iterator
    }

    override fun removeBy(key: KeyT): Optional<ValueT> {
        if (!containsKey(key) == Boolean.TRUE) {
            return Optional.EMPTY
        }

        val removedValue: ValueT = linkedHashMap.remove(key)!!

        return Optional.of(removedValue)
    }

    override fun unwrapCollection(): KCCollection<Pair<KeyT, ValueT>> {
        return Wrapper()
    }

    override fun unwrapMap(): KCMap<KeyT, ValueT> {
        return Wrapper()
    }

    companion object {
        @JvmStatic
        fun <KeyT, ValueT> of(vararg elements: Pair<KeyT, ValueT>): LinkedHashMap<KeyT, ValueT> {
            if (elements.isEmpty()) {
                return LinkedHashMap(linkedMapOf())
            }

            val wrappedElements = Array(elements)
            val unwrappedElements =
                Array(wrappedElements.count) { index -> wrappedElements[index].unwrapPair() }

            val linkedHashMap = LinkedHashMap(linkedMapOf(*unwrappedElements.unwrapArray()))

            return linkedHashMap
        }

        @JvmStatic
        fun <KeyT, ValueT> from(
            iterable: ReadOnlyIterable<Pair<KeyT, ValueT>>
        ): LinkedHashMap<KeyT, ValueT> {
            val linkedHashMap = DefaultPairStream.fromIterable(iterable).toLinkedHashMap()

            return linkedHashMap
        }
    }

    private inner class Iterator(
        private val iterator: KCCollectionIterator<KCMapEntry<KeyT, ValueT>>
    ) : AbstractMap<KeyT, ValueT>.Iterator() {
        var entry: KCMapEntry<KeyT, ValueT>? = null

        var nextEntry: Optional<KCMapEntry<KeyT, ValueT>> = Optional.EMPTY

        override fun resetState() {
            super.resetState()

            if (nextEntry.hasValue == Boolean.TRUE) {
                entry = nextEntry.value

                nextEntry = Optional.EMPTY
            }
        }

        override fun onCurrentChanged(value: ValueT) {
            super.onCurrentChanged(value)

            entry!!.setValue(value)
        }

        override fun onNextRetrieved(): Optional<Pair<KeyT, ValueT>> {
            super.onNextRetrieved()

            if (!iterator.hasNext()) {
                return Optional.EMPTY
            }

            nextEntry = Optional.of(iterator.next())

            val nextElement = Pair.fromMapEntry(nextEntry.value)

            return Optional.of(nextElement)
        }

        override fun unwrapCollectionIterator(): KCCollectionIterator<Pair<KeyT, ValueT>> {
            return Wrapper()
        }

        private inner class Wrapper : AbstractMap<KeyT, ValueT>.Iterator.Wrapper()
    }

    private inner class KeySet : AbstractMap<KeyT, ValueT>.KeySet() {
        override fun getIterator(): SetIterator<KeyT> {
            val iterator = Iterator(linkedHashMap.keys.iterator())

            return iterator
        }

        override fun unwrapSet(): KCSet<KeyT> {
            return Wrapper()
        }

        private inner class Iterator(private val iterator: KCCollectionIterator<KeyT>) :
            AbstractMap<KeyT, ValueT>.KeySet.Iterator() {
            override fun onNextRetrieved(): Optional<KeyT> {
                super.onNextRetrieved()

                if (!iterator.hasNext()) {
                    return Optional.EMPTY
                }

                val nextElement: KeyT = iterator.next()

                return Optional.of(nextElement)
            }

            override fun onCurrentRemoved() {
                super.onCurrentRemoved()

                iterator.remove()
            }

            override fun unwrapCollectionIterator(): KCCollectionIterator<KeyT> {
                return Wrapper()
            }

            private inner class Wrapper : AbstractMap<KeyT, ValueT>.KeySet.Iterator.Wrapper()
        }

        private inner class Wrapper : AbstractMap<KeyT, ValueT>.KeySet.Wrapper()
    }

    private inner class ValueCollection : AbstractMap<KeyT, ValueT>.ValueCollection() {
        override fun getIterator(): CollectionIterator<ValueT> {
            val iterator = Iterator(linkedHashMap.values.iterator())

            return iterator
        }

        override fun unwrapCollection(): KCCollection<ValueT> {
            return Wrapper()
        }

        private inner class Iterator(private val iterator: KCCollectionIterator<ValueT>) :
            AbstractMap<KeyT, ValueT>.ValueCollection.Iterator() {
            override fun unwrapCollectionIterator(): KCCollectionIterator<ValueT> {
                return Wrapper()
            }

            override fun onNextRetrieved(): Optional<ValueT> {
                super.onNextRetrieved()

                if (!iterator.hasNext()) {
                    return Optional.EMPTY
                }

                val nextElement: ValueT = iterator.next()

                return Optional.of(nextElement)
            }

            override fun onCurrentRemoved() {
                super.onCurrentRemoved()

                iterator.remove()
            }

            private inner class Wrapper :
                AbstractMap<KeyT, ValueT>.ValueCollection.Iterator.Wrapper()
        }

        private inner class Wrapper : AbstractMap<KeyT, ValueT>.ValueCollection.Wrapper()
    }

    private inner class EntrySet : AbstractMap<KeyT, ValueT>.EntrySet() {
        override fun getIterator(): SetIterator<KCMapEntry<KeyT, ValueT>> {
            val iterator = Iterator(linkedHashMap.entries.iterator())

            return iterator
        }

        override fun unwrapSet(): KCSet<KCMapEntry<KeyT, ValueT>> {
            return Wrapper()
        }

        private inner class Iterator(
            private val iterator: KCCollectionIterator<KCMapEntry<KeyT, ValueT>>
        ) : AbstractMap<KeyT, ValueT>.EntrySet.Iterator() {
            override fun unwrapCollectionIterator(): KCCollectionIterator<KCMapEntry<KeyT, ValueT>> {
                return Wrapper()
            }

            override fun onNextRetrieved(): Optional<KCMapEntry<KeyT, ValueT>> {
                super.onNextRetrieved()

                if (!iterator.hasNext()) {
                    return Optional.EMPTY
                }

                val nextElement: KCMapEntry<KeyT, ValueT> = iterator.next()

                return Optional.of(nextElement)
            }

            override fun onCurrentRemoved() {
                super.onCurrentRemoved()

                iterator.remove()
            }

            private inner class Wrapper : AbstractMap<KeyT, ValueT>.EntrySet.Iterator.Wrapper()
        }

        private inner class Wrapper : AbstractMap<KeyT, ValueT>.EntrySet.Wrapper()
    }

    private inner class Wrapper : AbstractMap<KeyT, ValueT>.Wrapper() {
        override val entries: KCSet<KCMapEntry<KeyT, ValueT>>
            get() = this@LinkedHashMap._entries.unwrapSet()

        override val keys: KCSet<KeyT>
            get() = this@LinkedHashMap._keys.unwrapSet()
        override val values: KCCollection<ValueT>
            get() = this@LinkedHashMap._values.unwrapCollection()
    }
}