package io.mgfirefox.collection.map

import io.mgfirefox.collection.KCCollection
import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.KCWriteOnlyCollection
import io.mgfirefox.collection.ReadOnlyCollection
import io.mgfirefox.collection.array.FixedArray
import io.mgfirefox.collection.array.KCFixedArray
import io.mgfirefox.collection.set.KCReadOnlySet
import io.mgfirefox.collection.set.KCSet
import io.mgfirefox.collection.set.ReadOnlySet
import io.mgfirefox.data.array.`object`.Array
import io.mgfirefox.data.array.`object`.KArray
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.number.KInteger32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.data.string.utf.KUtf16String
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.iterator.CursorNotValidIteratorException
import io.mgfirefox.exception.iterator.EmptyElementIteratorException
import io.mgfirefox.function.predicate.JUFPredicate
import io.mgfirefox.function.predicate.Predicate
import io.mgfirefox.function.predicate.wrapPredicate
import io.mgfirefox.iterator.KCIterator
import io.mgfirefox.iterator.KCReadOnlyIterator
import io.mgfirefox.iterator.KCWriteOnlyIterator
import io.mgfirefox.iterator.collection.KCCollectionIterator
import io.mgfirefox.iterator.collection.KCReadOnlyCollectionIterator
import io.mgfirefox.iterator.collection.KCWriteOnlyCollectionIterator
import io.mgfirefox.iterator.collection.ReadOnlyCollectionIterator
import io.mgfirefox.iterator.collection.map.MapIterator
import io.mgfirefox.iterator.collection.set.ReadOnlySetIterator
import io.mgfirefox.`object`.iterable.KCIterable
import io.mgfirefox.`object`.iterable.KCReadOnlyIterable
import io.mgfirefox.`object`.iterable.KCWriteOnlyIterable
import io.mgfirefox.`object`.iterable.ReadOnlyIterable
import io.mgfirefox.stream.element.JUSElementStream
import io.mgfirefox.stream.element.pair.DefaultPairStream
import io.mgfirefox.utility.hash.HashCodeBuilder
import io.mgfirefox.utility.validation.validateKey
import java.util.Spliterator
import java.util.function.Consumer
import java.util.function.IntFunction

class LinkedHashMap<KeyT, ValueT>(private val linkedHashMap: KCLinkedHashMap<KeyT, ValueT>) :
    Map<KeyT, ValueT> {
    constructor(capacity: Integer32) : this(KCLinkedHashMap(capacity.unwrapInteger32()))

    constructor(map: KCReadOnlyMap<KeyT, ValueT>) : this(KCLinkedHashMap(map))

    override val count: Integer32
        get() = Integer32.of(linkedHashMap.size)

    override val keys: ReadOnlySet<KeyT> = KeySet()
    override val values: ReadOnlyCollection<ValueT> = ValueCollection()

    override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyMap<*, *>) {
            return Boolean.FALSE
        }

        when (other) {
            is LinkedHashMap<*, *> -> {
                if (linkedHashMap != other.linkedHashMap) {
                    return Boolean.FALSE
                }
            }

            else -> {
                if (linkedHashMap != other.unwrapReadOnlyMap()) {
                    return Boolean.FALSE
                }
            }
        }

        return Boolean.TRUE
    }

    override fun equals(other: Any?): KBoolean {
        return isEqualTo(other).unwrapBoolean()
    }

    override fun getHashCode(): Integer32 {
        val builder = HashCodeBuilder()

        buildHashCode(builder)

        val hashCode = builder.build()

        return hashCode
    }

    private fun buildHashCode(builder: HashCodeBuilder) {
        val iterator: MapIterator<KeyT, ValueT> = getIterator()
        while (iterator.hasNext().unwrapBoolean()) {
            val element: Pair<KeyT, ValueT> = iterator.getNext()

            builder.add(element)
        }
    }

    override fun hashCode(): KInteger32 {
        return getHashCode().unwrapInteger32()
    }

    override fun get(key: KeyT): ValueT {
        validateKey(key, keys)

        return linkedHashMap[key]!!
    }

    override fun set(key: KeyT, value: ValueT) {
        linkedHashMap[key] = value
    }

    override fun isContaining(element: Pair<KeyT, ValueT>): Boolean {
        if (!containsKey(element.first).unwrapBoolean()) {
            return Boolean.FALSE
        }

        if (element.second != this[element.first]) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    override fun containsKey(key: KeyT): Boolean {
        return Boolean.of(linkedHashMap.containsKey(key))
    }

    override fun containsValue(value: ValueT): Boolean {
        return Boolean.of(linkedHashMap.containsValue(value))
    }

    override fun getIterator(): MapIterator<KeyT, ValueT> {
        val iterator = Iterator(linkedHashMap.iterator())

        return iterator
    }

    override fun add(element: Pair<KeyT, ValueT>) {
        this[element.first] = element.second
    }

    override fun remove(element: Pair<KeyT, ValueT>): Boolean {
        val isElementRemoved = discardBy(element.first)

        return isElementRemoved
    }

    override fun discardBy(key: KeyT): Boolean {
        val removedValue: Optional<ValueT> = removeBy(key)

        val isElementDiscarded = removedValue.hasValue

        return isElementDiscarded
    }

    override fun removeBy(key: KeyT): Optional<ValueT> {
        if (!containsKey(key).unwrapBoolean()) {
            return Optional.EMPTY
        }

        val removedValue: ValueT = linkedHashMap.remove(key)!!

        return Optional.of(removedValue)
    }

    override fun clear() {
        linkedHashMap.clear()
    }

    override fun unwrapReadOnlyIterable(): KCReadOnlyIterable<Pair<KeyT, ValueT>> {
        return unwrapIterable()
    }

    override fun unwrapWriteOnlyIterable(): KCWriteOnlyIterable<Pair<KeyT, ValueT>> {
        return unwrapIterable()
    }

    override fun unwrapIterable(): KCIterable<Pair<KeyT, ValueT>> {
        return unwrapCollection()
    }

    override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<Pair<KeyT, ValueT>> {
        return unwrapCollection()
    }

    override fun unwrapWriteOnlyCollection(): KCWriteOnlyCollection<Pair<KeyT, ValueT>> {
        return unwrapCollection()
    }

    override fun unwrapCollection(): KCCollection<Pair<KeyT, ValueT>> {
        return Wrapper()
    }

    override fun unwrapReadOnlyMap(): KCReadOnlyMap<KeyT, ValueT> {
        return unwrapMap()
    }

    override fun unwrapWriteOnlyMap(): KCWriteOnlyMap<KeyT, ValueT> {
        return unwrapMap()
    }

    override fun unwrapMap(): KCMap<KeyT, ValueT> {
        return Wrapper()
    }

    override fun toUtf16String(): Utf16String {
        val utf16String = Utf16String.of(linkedHashMap.toString())

        return utf16String
    }

    override fun toString(): KUtf16String {
        return toUtf16String().unwrapUtf16String()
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
    ) : MapIterator<KeyT, ValueT> {
        private val isCursorValid: Boolean
            get() = Boolean.of(isStarted.unwrapBoolean() && !isElementRemoved.unwrapBoolean())

        private var isStarted: Boolean = Boolean.FALSE
        private var isElementRemoved: Boolean = Boolean.FALSE

        override fun hasNext(): Boolean {
            return Boolean.of(iterator.hasNext())
        }

        override fun getNext(): Pair<KeyT, ValueT> {
            if (!hasNext().unwrapBoolean()) {
                throw EmptyElementIteratorException()
            }

            val nextElement = Pair.fromMapEntry(iterator.next())

            isStarted = Boolean.TRUE
            isElementRemoved = Boolean.FALSE

            return nextElement
        }

        override fun moveToNext() {
            getNext()
        }

        override fun remove() {
            if (!isCursorValid.unwrapBoolean()) {
                throw CursorNotValidIteratorException(Utf16String.of(
                    "Iterator cursor is not valid. Reason: getNext method must be called first"))
            }

            iterator.remove()

            isElementRemoved = Boolean.TRUE
        }

        override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<Pair<KeyT, ValueT>> {
            return unwrapIterator()
        }

        override fun unwrapWriteOnlyIterator(): KCWriteOnlyIterator<Pair<KeyT, ValueT>> {
            return unwrapIterator()
        }

        override fun unwrapIterator(): KCIterator<Pair<KeyT, ValueT>> {
            return unwrapCollectionIterator()
        }

        override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<Pair<KeyT, ValueT>> {
            return unwrapCollectionIterator()
        }

        override fun unwrapWriteOnlyCollectionIterator(): KCWriteOnlyCollectionIterator<Pair<KeyT, ValueT>> {
            return unwrapCollectionIterator()
        }

        override fun unwrapCollectionIterator(): KCCollectionIterator<Pair<KeyT, ValueT>> {
            return Wrapper()
        }

        private inner class Wrapper : KCCollectionIterator<Pair<KeyT, ValueT>> {
            override fun hasNext(): KBoolean {
                return this@Iterator.hasNext().unwrapBoolean()
            }

            override fun next(): Pair<KeyT, ValueT> {
                try {
                    return getNext()
                } catch (e: EmptyElementIteratorException) {
                    throw e.unwrapEmptyElementIteratorException()
                }
            }

            override fun remove() {
                try {
                    this@Iterator.remove()
                } catch (e: CursorNotValidIteratorException) {
                    throw e.unwrapStateNotValidIteratorException()
                }
            }

            override fun forEachRemaining(action: Consumer<in Pair<KeyT, ValueT>>) {
                while (this@Iterator.hasNext().unwrapBoolean()) {
                    val element: Pair<KeyT, ValueT> = getNext()

                    action.accept(element)
                }
            }
        }
    }

    private inner class KeySet : ReadOnlySet<KeyT> {
        override val count: Integer32
            get() = Integer32.of(linkedHashMap.keys.size)

        override fun isEqualTo(other: Any?): Boolean {
            if (this === other) {
                return Boolean.TRUE
            }

            if (other !is ReadOnlySet<*>) {
                return Boolean.FALSE
            }

            if (linkedHashMap.keys != other.unwrapReadOnlySet()) {
                return Boolean.FALSE
            }

            return Boolean.TRUE
        }

        override fun equals(other: Any?): KBoolean {
            return isEqualTo(other).unwrapBoolean()
        }

        override fun getHashCode(): Integer32 {
            val builder = HashCodeBuilder()

            buildHashCode(builder)

            val hashCode = builder.build()

            return hashCode
        }

        private fun buildHashCode(builder: HashCodeBuilder) {
            val iterator: ReadOnlySetIterator<KeyT> = getIterator()
            while (iterator.hasNext().unwrapBoolean()) {
                val element: KeyT = iterator.getNext()

                builder.add(element)
            }
        }

        override fun hashCode(): KInteger32 {
            return getHashCode().unwrapInteger32()
        }

        override fun isContaining(element: KeyT): Boolean {
            return Boolean.of(element in linkedHashMap.keys)
        }

        override fun getIterator(): ReadOnlySetIterator<KeyT> {
            val iterator = Iterator(linkedHashMap.keys.iterator())

            return iterator
        }

        override fun unwrapReadOnlyIterable(): KCReadOnlyIterable<KeyT> {
            return unwrapReadOnlyCollection()
        }

        override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<KeyT> {
            return unwrapReadOnlySet()
        }

        override fun unwrapReadOnlySet(): KCReadOnlySet<KeyT> {
            return linkedHashMap.keys
        }

        override fun toUtf16String(): Utf16String {
            val utf16String = Utf16String.of(linkedHashMap.keys.toString())

            return utf16String
        }

        override fun toString(): KUtf16String {
            return toUtf16String().unwrapUtf16String()
        }

        private inner class Iterator(private val iterator: KCCollectionIterator<KeyT>) :
            ReadOnlySetIterator<KeyT> {
            override fun hasNext(): Boolean {
                return Boolean.of(iterator.hasNext())
            }

            override fun getNext(): KeyT {
                if (!hasNext().unwrapBoolean()) {
                    throw EmptyElementIteratorException()
                }

                val nextElement = iterator.next()

                return nextElement
            }

            override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<KeyT> {
                return unwrapReadOnlyCollectionIterator()
            }

            override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<KeyT> {
                return iterator
            }
        }
    }

    private inner class ValueCollection : ReadOnlyCollection<ValueT> {
        override val count: Integer32
            get() = Integer32.of(linkedHashMap.values.size)

        override fun isEqualTo(other: Any?): Boolean {
            if (this === other) {
                return Boolean.TRUE
            }

            if (other !is ReadOnlyCollection<*>) {
                return Boolean.FALSE
            }

            if (linkedHashMap.values != other.unwrapReadOnlyCollection()) {
                return Boolean.FALSE
            }

            return Boolean.TRUE
        }

        override fun equals(other: Any?): KBoolean {
            return isEqualTo(other).unwrapBoolean()
        }

        override fun getHashCode(): Integer32 {
            val builder = HashCodeBuilder()

            buildHashCode(builder)

            val hashCode = builder.build()

            return hashCode
        }

        private fun buildHashCode(builder: HashCodeBuilder) {
            val iterator: ReadOnlyCollectionIterator<ValueT> = getIterator()
            while (iterator.hasNext().unwrapBoolean()) {
                val element: ValueT = iterator.getNext()

                builder.add(element)
            }
        }

        override fun hashCode(): KInteger32 {
            return getHashCode().unwrapInteger32()
        }

        override fun isContaining(element: ValueT): Boolean {
            return Boolean.of(element in linkedHashMap.values)
        }

        override fun getIterator(): ReadOnlyCollectionIterator<ValueT> {
            val iterator = Iterator(linkedHashMap.values.iterator())

            return iterator
        }

        override fun unwrapReadOnlyIterable(): KCReadOnlyIterable<ValueT> {
            return unwrapReadOnlyCollection()
        }

        override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<ValueT> {
            return linkedHashMap.values
        }

        override fun toUtf16String(): Utf16String {
            val utf16String = Utf16String.of(linkedHashMap.values.toString())

            return utf16String
        }

        override fun toString(): KUtf16String {
            return toUtf16String().unwrapUtf16String()
        }

        private inner class Iterator(private val iterator: KCCollectionIterator<ValueT>) :
            ReadOnlyCollectionIterator<ValueT> {
            override fun hasNext(): Boolean {
                return Boolean.of(iterator.hasNext())
            }

            override fun getNext(): ValueT {
                if (!hasNext().unwrapBoolean()) {
                    throw EmptyElementIteratorException()
                }

                val nextElement = iterator.next()

                return nextElement
            }

            override fun unwrapReadOnlyIterator(): KCReadOnlyIterator<ValueT> {
                return unwrapReadOnlyCollectionIterator()
            }

            override fun unwrapReadOnlyCollectionIterator(): KCReadOnlyCollectionIterator<ValueT> {
                return iterator
            }
        }
    }

    private inner class Wrapper : KCMap<KeyT, ValueT>, KCCollection<Pair<KeyT, ValueT>> {
        override val size: KInteger32
            get() = count.unwrapInteger32()

        override val entries: KCSet<MutableMap.MutableEntry<KeyT, ValueT>>
            get() = linkedHashMap.entries

        override val keys: KCSet<KeyT>
            get() = linkedHashMap.keys
        override val values: KCCollection<ValueT>
            get() = linkedHashMap.values

        override fun equals(other: Any?): KBoolean {
            if (this === other) {
                return true
            }
            if (other !is KCReadOnlyMap<*, *>) {
                return false
            }

            val otherLinkedHashMap = LinkedHashMap(other)

            return this@LinkedHashMap == otherLinkedHashMap
        }

        override fun hashCode(): KInteger32 {
            return getHashCode().unwrapInteger32()
        }

        override fun get(key: KeyT): ValueT? {
            if (!this@LinkedHashMap.containsKey(key).unwrapBoolean()) {
                return null
            }

            return this@LinkedHashMap[key]
        }

        override fun put(key: KeyT, value: ValueT): ValueT? {
            val oldValue = this@LinkedHashMap[key]

            this@LinkedHashMap[key] = value

            return oldValue
        }

        override fun putAll(from: KCReadOnlyMap<out KeyT, ValueT>) {
            for (entry in from) {
                this@LinkedHashMap.add(Pair.fromMapEntry(entry))
            }
        }

        override fun contains(element: Pair<KeyT, ValueT>): KBoolean {
            return element in this@LinkedHashMap
        }

        override fun containsAll(elements: KCReadOnlyCollection<Pair<KeyT, ValueT>>): KBoolean {
            for (element in elements) {
                if (element !in this@LinkedHashMap) {
                    return false
                }
            }

            return true
        }

        override fun containsKey(key: KeyT): KBoolean {
            return this@LinkedHashMap.containsKey(key).unwrapBoolean()
        }

        override fun containsValue(value: ValueT): KBoolean {
            return this@LinkedHashMap.containsValue(value).unwrapBoolean()
        }

        override fun isEmpty(): KBoolean {
            return count == Integer32.P0
        }

        override fun iterator(): KCCollectionIterator<Pair<KeyT, ValueT>> {
            return getIterator().unwrapCollectionIterator()
        }

        override fun spliterator(): Spliterator<Pair<KeyT, ValueT>?> {
            TODO("Not yet implemented")
        }

        override fun stream(): JUSElementStream<Pair<KeyT, ValueT>> {
            val stream =
                DefaultPairStream.fromIterable(this@LinkedHashMap).unwrapJavaElementStream()

            return stream
        }

        override fun parallelStream(): JUSElementStream<Pair<KeyT, ValueT>> {
            val parallelStream =
                DefaultPairStream.fromIterable(this@LinkedHashMap).toFixedArray().unwrapArray()
                    .parallelStream()

            return parallelStream
        }

        override fun add(element: Pair<KeyT, ValueT>): KBoolean {
            val isElementAdded = element !in this@LinkedHashMap

            this@LinkedHashMap.add(element)

            return isElementAdded
        }

        override fun addAll(elements: KCReadOnlyCollection<Pair<KeyT, ValueT>>): KBoolean {
            var isAnyElementAdded = Boolean.FALSE

            for (element in elements) {
                if (element in this@LinkedHashMap) {
                    isAnyElementAdded = Boolean.TRUE
                }

                this@LinkedHashMap.add(element)
            }

            return isAnyElementAdded.unwrapBoolean()
        }

        override fun remove(element: Pair<KeyT, ValueT>): KBoolean {
            return this@LinkedHashMap.remove(element).unwrapBoolean()
        }

        override fun removeAll(elements: KCReadOnlyCollection<Pair<KeyT, ValueT>>): KBoolean {
            var isAnyElementRemoved = Boolean.FALSE

            for (element in elements) {
                if (element in this@LinkedHashMap) {
                    isAnyElementRemoved = Boolean.TRUE
                }

                this@LinkedHashMap.remove(element)
            }

            return isAnyElementRemoved.unwrapBoolean()
        }

        override fun removeIf(filter: JUFPredicate<Pair<KeyT, ValueT>>): KBoolean {
            val predicate: Predicate<Pair<KeyT, ValueT>> = filter.wrapPredicate()

            var isAnyElementRemoved = Boolean.FALSE

            for (element in this@LinkedHashMap) {
                if (predicate(element).unwrapBoolean()) {
                    this@LinkedHashMap.remove(element)

                    isAnyElementRemoved = Boolean.TRUE
                }
            }

            return isAnyElementRemoved.unwrapBoolean()
        }

        override fun remove(key: KeyT): ValueT? {
            val value: Optional<ValueT> = this@LinkedHashMap.removeBy(key)
            if (!value.hasValue.unwrapBoolean()) {
                return null
            }

            return value.value
        }

        override fun clear() {
            this@LinkedHashMap.clear()
        }

        override fun retainAll(elements: KCReadOnlyCollection<Pair<KeyT, ValueT>>): KBoolean {
            var isAnyElementRemoved = Boolean.FALSE

            for (element in this@LinkedHashMap) {
                if (element !in elements) {
                    this@LinkedHashMap.remove(element)

                    isAnyElementRemoved = Boolean.TRUE
                }
            }

            return isAnyElementRemoved.unwrapBoolean()
        }

        override fun forEach(action: Consumer<in Pair<KeyT, ValueT>>) {
            linkedHashMap.forEach { entry -> action.accept(Pair.fromMapEntry(entry)) }
        }

        override fun toString(): String {
            return toUtf16String().unwrapUtf16String()
        }

        @Suppress("OVERRIDE_DEPRECATION")
        override fun <ResultT> toArray(
            generator: IntFunction<KArray<out ResultT>>
        ): KArray<out ResultT> {
            val fixedArray = FixedArray.from(this@LinkedHashMap)

            val array = KCFixedArray(fixedArray.unwrapArray()).toArray(generator.apply(0))

            return array
        }
    }
}