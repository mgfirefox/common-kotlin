package io.mgfirefox.collection.map

import io.mgfirefox.collection.AbstractCollection
import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.iterator.CollectionIterator
import io.mgfirefox.collection.iterator.KCReadOnlyCollectionIterator
import io.mgfirefox.collection.iterator.map.MapIterator
import io.mgfirefox.collection.iterator.map.ReadOnlyMapIterator
import io.mgfirefox.collection.iterator.set.SetIterator
import io.mgfirefox.collection.set.AbstractSet
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.optional.Optional
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.mapper.JUFMapper
import io.mgfirefox.function.predicate.JUFPredicate
import io.mgfirefox.utility.hash.HashCodeBuilder
import java.util.Spliterator
import java.util.Spliterators
import java.util.function.BiConsumer
import java.util.function.BiFunction
import java.util.function.Consumer

abstract class AbstractMap<KeyT, ValueT> protected constructor() :
    AbstractCollection<Pair<KeyT, ValueT>, MapIterator<KeyT, ValueT>>(), Map<KeyT, ValueT> {
    final override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyMap<*, *>) {
            return Boolean.FALSE
        }

        if (!equalsCollection(other) == Boolean.TRUE) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    final override fun buildHashCode(builder: HashCodeBuilder) {
        super.buildHashCode(builder)
    }

    final override fun isContaining(element: Pair<KeyT, ValueT>): Boolean {
        val elementKey: KeyT = element.first

        if (!containsKey(elementKey) == Boolean.TRUE) {
            return Boolean.FALSE
        }

        val value: ValueT = this[elementKey]

        val elementValue: ValueT = element.second
        if (elementValue != value) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    final override fun containsValue(value: ValueT): Boolean {
        val isValueContaining = values.isContaining(value)

        return isValueContaining
    }

    final override fun add(element: Pair<KeyT, ValueT>) {
        val key: KeyT = element.first
        val value: ValueT = element.second

        this[key] = value
    }

    final override fun remove(element: Pair<KeyT, ValueT>): Boolean {
        if (element !in this) {
            return Boolean.FALSE
        }

        val key: KeyT = element.first

        val isElementRemoved = discardBy(key)

        return isElementRemoved
    }

    final override fun discardBy(key: KeyT): Boolean {
        val removedValue: Optional<ValueT> = removeBy(key)

        val isElementDiscarded = removedValue.hasValue

        return isElementDiscarded
    }

    final override fun clear() {
        super.clear()
    }

    final override fun unwrapReadOnlyMap(): KCReadOnlyMap<KeyT, ValueT> {
        return unwrapMap()
    }

    final override fun unwrapWriteOnlyMap(): KCWriteOnlyMap<KeyT, ValueT> {
        return unwrapMap()
    }

    final override fun toUtf16String(): Utf16String {
        TODO("Not yet implemented")
    }

    protected abstract inner class Iterator :
        AbstractCollection<Pair<KeyT, ValueT>, MapIterator<KeyT, ValueT>>.Iterator(),
        MapIterator<KeyT, ValueT> {
        @Suppress("INAPPLICABLE_JVM_NAME")
        @get:JvmName("getIsEachFlagValid")
        final override val isEachFlagValid: Boolean
            get() = super.isEachFlagValid

        override fun set(value: ValueT) {
            validateState()

            onCurrentChanged(value)
        }

        protected open fun onCurrentChanged(value: ValueT) {
        }

        final override fun onCurrentRemoved() {
            super.onCurrentRemoved()

            val key: KeyT = current.value.first

            this@AbstractMap.removeBy(key)
        }

        protected abstract inner class Wrapper :
            AbstractCollection<Pair<KeyT, ValueT>, MapIterator<KeyT, ValueT>>.Iterator.Wrapper() {
            final override fun forEachRemaining(action: Consumer<in Pair<KeyT, ValueT>>) {
                super.forEachRemaining(action)
            }
        }
    }

    protected abstract inner class KeySet : AbstractSet<KeyT>() {
        final override val count: Integer32
            get() = this@AbstractMap.count

        final override fun isContaining(element: KeyT): Boolean {
            val isElementContaining = this@AbstractMap.containsKey(element)

            return isElementContaining
        }

        final override fun insert(element: KeyT): Boolean {
            throw UnsupportedOperationException()
        }

        final override fun remove(element: KeyT): Boolean {
            val isElementRemoved = this@AbstractMap.discardBy(element)

            return isElementRemoved
        }

        protected abstract inner class Iterator : AbstractSet<KeyT>.Iterator(), SetIterator<KeyT> {
            protected abstract inner class Wrapper : AbstractSet<KeyT>.Iterator.Wrapper()
        }

        protected abstract inner class Wrapper : AbstractSet<KeyT>.Wrapper()
    }

    protected abstract inner class ValueCollection :
        AbstractCollection<ValueT, CollectionIterator<ValueT>>() {
        final override val count: Integer32
            get() = this@AbstractMap.count

        final override fun isEqualTo(other: Any?): Boolean {
            return super.isEqualTo(other)
        }

        final override fun buildHashCode(builder: HashCodeBuilder) {
            super.buildHashCode(builder)
        }

        final override fun isContaining(element: ValueT): Boolean {
            return super.isContaining(element)
        }

        final override fun add(element: ValueT) {
            throw UnsupportedOperationException()
        }

        final override fun remove(element: ValueT): Boolean {
            return super.remove(element)
        }

        final override fun clear() {
            super.clear()
        }

        final override fun toUtf16String(): Utf16String {
            TODO("Not yet implemented")
        }

        protected abstract inner class Iterator :
            AbstractCollection<ValueT, CollectionIterator<ValueT>>.Iterator() {
            @Suppress("INAPPLICABLE_JVM_NAME")
            @get:JvmName("getIsEachFlagValid")
            final override val isEachFlagValid: Boolean
                get() = super.isEachFlagValid

            final override fun resetState() {
                super.resetState()
            }

            protected abstract inner class Wrapper :
                AbstractCollection<ValueT, CollectionIterator<ValueT>>.Iterator.Wrapper() {
                final override fun forEachRemaining(action: Consumer<in ValueT>) {
                    super.forEachRemaining(action)
                }
            }
        }

        @Suppress("EqualsOrHashCode")
        protected abstract inner class Wrapper :
            AbstractCollection<ValueT, CollectionIterator<ValueT>>.Wrapper() {
            final override fun equals(other: Any?): KBoolean {
                return super.equals(other)
            }

            final override fun spliterator(): Spliterator<ValueT> {
                return super.spliterator()
            }

            final override fun add(element: ValueT): KBoolean {
                this@ValueCollection.add(element)

                return false
            }

            final override fun addAll(elements: KCReadOnlyCollection<ValueT>): KBoolean {
                throw UnsupportedOperationException()
            }

            final override fun removeIf(filter: JUFPredicate<ValueT>): KBoolean {
                return super.removeIf(filter)
            }

            final override fun retainAll(elements: KCReadOnlyCollection<ValueT>): KBoolean {
                return super.retainAll(elements)
            }

            final override fun forEach(action: Consumer<in ValueT>) {
                super.forEach(action)
            }
        }
    }

    protected abstract inner class EntrySet : AbstractSet<KCMapEntry<KeyT, ValueT>>() {
        final override val count: Integer32
            get() = this@AbstractMap.count

        final override fun isContaining(element: KCMapEntry<KeyT, ValueT>): Boolean {
            val isElementContaining = this@AbstractMap.isContaining(Pair.fromMapEntry(element))

            return isElementContaining
        }

        final override fun insert(element: KCMapEntry<KeyT, ValueT>): Boolean {
            throw UnsupportedOperationException()
        }

        final override fun remove(element: KCMapEntry<KeyT, ValueT>): Boolean {
            val isElementRemoved = this@AbstractMap.remove(Pair.fromMapEntry(element))

            return isElementRemoved
        }

        protected abstract inner class Iterator : AbstractSet<KCMapEntry<KeyT, ValueT>>.Iterator() {
            protected abstract inner class Wrapper :
                AbstractSet<KCMapEntry<KeyT, ValueT>>.Iterator.Wrapper()
        }

        protected abstract inner class Wrapper : AbstractSet<KCMapEntry<KeyT, ValueT>>.Wrapper()
    }

    @Suppress("EqualsOrHashCode")
    protected abstract inner class Wrapper :
        AbstractCollection<Pair<KeyT, ValueT>, MapIterator<KeyT, ValueT>>.Wrapper(),
        KCMap<KeyT, ValueT> {
        final override fun equals(other: Any?): KBoolean {
            if (this === other) {
                return true
            }

            if (other !is KCReadOnlyMap<*, *>) {
                return false
            }

            if (!equalsMap(other) == Boolean.TRUE) {
                return false
            }

            return true
        }

        protected fun equalsMap(other: KCReadOnlyMap<*, *>): Boolean {
            if (this@AbstractMap.count != Integer32.of(other.size)) {
                return Boolean.FALSE
            }

            val iterator: ReadOnlyMapIterator<KeyT, ValueT> = this@AbstractMap.getIterator()
            val otherIterator: KCReadOnlyCollectionIterator<*> = other.iterator()
            while (iterator.hasNext == Boolean.TRUE) {
                val element: Pair<KeyT, ValueT> = iterator.getNext()
                val otherElement: Any? = otherIterator.next()

                if (element != otherElement) {
                    return Boolean.FALSE
                }
            }

            return Boolean.TRUE
        }

        final override fun get(key: KeyT): ValueT? {
            if (!this@AbstractMap.containsKey(key) == Boolean.TRUE) {
                return null
            }

            val value = this@AbstractMap[key]

            return value
        }

        final override fun getOrDefault(key: KeyT, defaultValue: ValueT): ValueT {
            if (!this@AbstractMap.containsKey(key) == Boolean.TRUE) {
                return defaultValue
            }

            val value = this@AbstractMap[key]

            return value
        }

        final override fun put(key: KeyT, value: ValueT): ValueT? {
            if (!this@AbstractMap.containsKey(key) == Boolean.TRUE) {
                this@AbstractMap[key] = value

                return null
            }

            val oldValue = this@AbstractMap[key]

            this@AbstractMap[key] = value

            return oldValue
        }

        final override fun putIfAbsent(key: KeyT, value: ValueT): ValueT? {
            if (this@AbstractMap.containsKey(key) == Boolean.TRUE) {
                val oldValue = this@AbstractMap[key]

                return oldValue
            }

            this@AbstractMap[key] = value

            return null
        }

        final override fun putAll(from: KCReadOnlyMap<out KeyT, ValueT>) {
            for (entry: KCReadOnlyMapEntry<KeyT, ValueT> in from) {
                val element = Pair.fromMapEntry(entry)

                this@AbstractMap.add(element)
            }
        }

        final override fun containsKey(key: KeyT): KBoolean {
            return this@AbstractMap.containsKey(key).unwrapBoolean()
        }

        final override fun containsValue(value: ValueT): KBoolean {
            return this@AbstractMap.containsValue(value).unwrapBoolean()
        }

        final override fun spliterator(): Spliterator<Pair<KeyT, ValueT>> {
            return Spliterators.spliterator(this, Spliterator.DISTINCT)
        }

        final override fun add(element: Pair<KeyT, ValueT>): KBoolean {
            return super.add(element)
        }

        final override fun addAll(elements: KCReadOnlyCollection<Pair<KeyT, ValueT>>): KBoolean {
            return super.addAll(elements)
        }

        final override fun remove(key: KeyT, value: ValueT): KBoolean {
            val element = Pair(key, value)

            val isElementRemoved: Boolean = this@AbstractMap.remove(element)

            return isElementRemoved.unwrapBoolean()
        }

        final override fun remove(key: KeyT): ValueT? {
            val removedValue: Optional<ValueT> = this@AbstractMap.removeBy(key)

            return removedValue.unwrapOptional()
        }

        final override fun removeIf(filter: JUFPredicate<Pair<KeyT, ValueT>>): KBoolean {
            return super.removeIf(filter)
        }

        final override fun retainAll(elements: KCReadOnlyCollection<Pair<KeyT, ValueT>>): KBoolean {
            return super.retainAll(elements)
        }

        final override fun replace(key: KeyT, value: ValueT): ValueT? {
            if (!this@AbstractMap.containsKey(key) == Boolean.TRUE) {
                return null
            }

            val oldValue = this@AbstractMap[key]

            this@AbstractMap[key] = value

            return oldValue
        }

        final override fun replace(key: KeyT, oldValue: ValueT, newValue: ValueT): KBoolean {
            if (!this@AbstractMap.containsKey(key) == Boolean.TRUE) {
                return false
            }

            val value = this@AbstractMap[key]
            if (value != oldValue) {
                return false
            }

            this@AbstractMap[key] = newValue

            return true
        }

        final override fun replaceAll(function: BiFunction<in KeyT, in ValueT, out ValueT>) {
            val iterator: MapIterator<KeyT, ValueT> = this@AbstractMap.getIterator()
            while (iterator.hasNext == Boolean.TRUE) {
                val element: Pair<KeyT, ValueT> = iterator.getNext()

                val key: KeyT = element.first
                val value: ValueT = element.second

                val newValue: ValueT = function.apply(key, value)

                this@AbstractMap[key] = newValue
            }
        }

        final override fun compute(
            key: KeyT, remappingFunction: BiFunction<in KeyT, in ValueT?, out ValueT?>
        ): ValueT? {
            val oldValue: ValueT = this@AbstractMap[key]

            val newValue: ValueT? = remappingFunction.apply(key, oldValue)
            if (newValue == null) {
                this@AbstractMap.removeBy(key)

                return null
            }

            this@AbstractMap[key] = newValue

            return oldValue
        }

        final override fun computeIfAbsent(
            key: KeyT, mappingFunction: JUFMapper<KeyT, ValueT>
        ): ValueT {
            if (this@AbstractMap.containsKey(key) == Boolean.TRUE) {
                val value = this@AbstractMap[key]

                return value
            }

            val newValue = mappingFunction.apply(key)

            this@AbstractMap[key] = newValue

            return newValue
        }

        final override fun computeIfPresent(
            key: KeyT, remappingFunction: BiFunction<in KeyT, in ValueT & Any, out ValueT?>
        ): ValueT? {
            if (!this@AbstractMap.containsKey(key) == Boolean.TRUE) {
                return null
            }

            val oldValue: ValueT & Any = this@AbstractMap[key] ?: return null

            val newValue: ValueT? = remappingFunction.apply(key, oldValue)
            if (newValue == null) {
                this@AbstractMap.removeBy(key)

                return null
            }

            this@AbstractMap[key] = newValue

            return newValue
        }

        final override fun merge(
            key: KeyT, value: ValueT & Any,
            remappingFunction: BiFunction<in ValueT & Any, in ValueT & Any, out ValueT?>
        ): ValueT? {
            if (!this@AbstractMap.containsKey(key) == Boolean.TRUE) {
                this@AbstractMap[key] = value

                return value
            }

            val oldValue: ValueT = this@AbstractMap[key]
            if (oldValue == null) {
                this@AbstractMap[key] = value

                return value
            }

            val newValue: ValueT? = remappingFunction.apply(oldValue, value)
            if (newValue == null) {
                this@AbstractMap.removeBy(key)

                return null
            }

            this@AbstractMap[key] = newValue

            return newValue
        }

        final override fun forEach(action: Consumer<in Pair<KeyT, ValueT>>) {
            super<AbstractCollection.Wrapper>.forEach(action)
        }

        final override fun forEach(action: BiConsumer<in KeyT, in ValueT>) {
            val iterator: MapIterator<KeyT, ValueT> = this@AbstractMap.getIterator()
            while (iterator.hasNext == Boolean.TRUE) {
                val element: Pair<KeyT, ValueT> = iterator.getNext()

                val key: KeyT = element.first
                val value: ValueT = element.second

                action.accept(key, value)
            }
        }
    }
}