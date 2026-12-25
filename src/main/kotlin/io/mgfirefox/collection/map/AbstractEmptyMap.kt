package io.mgfirefox.collection.map

import io.mgfirefox.collection.AbstractEmptyCollection
import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.ReadOnlyCollection
import io.mgfirefox.collection.array.Array
import io.mgfirefox.collection.iterator.map.ReadOnlyMapIterator
import io.mgfirefox.collection.set.KCReadOnlySet
import io.mgfirefox.collection.set.ReadOnlySet
import io.mgfirefox.collection.set.Set
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.pair.Pair
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.exception.valid.argument.key.KeyNotValidException
import java.util.Spliterator
import java.util.Spliterators
import java.util.function.BiConsumer

abstract class AbstractEmptyMap<KeyT, out ValueT> :
    AbstractEmptyCollection<Pair<KeyT, ValueT>, ReadOnlyMapIterator<KeyT, ValueT>>(),
    ReadOnlyMap<KeyT, ValueT> {
    final override val keys: ReadOnlySet<KeyT>
        get() = Set.EMPTY
    final override val values: ReadOnlyCollection<ValueT>
        get() = Array.EMPTY

    final override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlyMap<*, *>) {
            return Boolean.FALSE
        }

        if (count != other.count) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    final override fun get(key: KeyT): ValueT {
        throw KeyNotValidException(key, keys)
    }

    final override fun containsKey(key: KeyT): Boolean {
        return Boolean.FALSE
    }

    final override fun containsValue(value: @UnsafeVariance ValueT): Boolean {
        return Boolean.FALSE
    }

    final override fun toUtf16String(): Utf16String {
        return Utf16String.of("{}")
    }

    protected abstract inner class Iterator :
        AbstractEmptyCollection<Pair<KeyT, ValueT>, ReadOnlyMapIterator<KeyT, ValueT>>.Iterator(),
        ReadOnlyMapIterator<KeyT, ValueT> {
        protected abstract inner class Wrapper :
            AbstractEmptyCollection<Pair<KeyT, ValueT>, ReadOnlyMapIterator<KeyT, ValueT>>.Iterator.Wrapper()
    }

    @Suppress("EqualsOrHashCode")
    protected abstract inner class Wrapper :
        AbstractEmptyCollection<Pair<KeyT, ValueT>, ReadOnlyMapIterator<KeyT, ValueT>>.Wrapper(),
        KCReadOnlyMap<KeyT, ValueT> {
        final override val entries: KCReadOnlySet<KCReadOnlyMapEntry<KeyT, ValueT>>
            get() = Set.EMPTY.unwrapReadOnlySet()

        final override val keys: KCReadOnlySet<KeyT>
            get() = this@AbstractEmptyMap.keys.unwrapReadOnlySet()
        final override val values: KCReadOnlyCollection<ValueT>
            get() = this@AbstractEmptyMap.values.unwrapReadOnlyCollection()

        final override fun equals(other: Any?): KBoolean {
            if (this === other) {
                return true
            }

            if (other !is KCReadOnlyMap<*, *>) {
                return false
            }

            if (this@AbstractEmptyMap.count != Integer32.of(other.size)) {
                return false
            }

            return true
        }

        final override fun get(key: KeyT): ValueT? {
            return try {
                this@AbstractEmptyMap[key]
            } catch (_: KeyNotValidException) {
                null
            }
        }

        final override fun getOrDefault(key: KeyT, defaultValue: @UnsafeVariance ValueT): ValueT {
            return try {
                this@AbstractEmptyMap[key]
            } catch (_: KeyNotValidException) {
                defaultValue
            }
        }

        final override fun containsKey(key: KeyT): KBoolean {
            return this@AbstractEmptyMap.containsKey(key).unwrapBoolean()
        }

        final override fun containsValue(value: @UnsafeVariance ValueT): KBoolean {
            return this@AbstractEmptyMap.containsValue(value).unwrapBoolean()
        }

        final override fun spliterator(): Spliterator<Pair<KeyT, @UnsafeVariance ValueT>> {
            return Spliterators.spliterator(this, Spliterator.DISTINCT)
        }

        final override fun forEach(action: BiConsumer<in KeyT, in ValueT>) {
        }
    }
}