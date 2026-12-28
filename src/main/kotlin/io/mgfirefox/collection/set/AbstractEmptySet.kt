package io.mgfirefox.collection.set

import io.mgfirefox.collection.AbstractEmptyCollection
import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.iterator.set.ReadOnlySetIterator
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.number.Integer32
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.marker.collection.KCRandomAccess
import java.util.Spliterator

abstract class AbstractEmptySet<out ElementT> protected constructor() :
    AbstractEmptyCollection<ElementT, ReadOnlySetIterator<ElementT>>(), ReadOnlySet<ElementT> {
    final override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlySet<*>) {
            return Boolean.FALSE
        }

        if (count != other.count) {
            return Boolean.FALSE
        }

        return Boolean.TRUE
    }

    final override fun unwrapReadOnlyCollection(): KCReadOnlyCollection<ElementT> {
        return unwrapReadOnlySet()
    }

    final override fun toUtf16String(): Utf16String {
        return Utf16String.of("()")
    }

    protected abstract inner class Iterator :
        AbstractEmptyCollection<ElementT, ReadOnlySetIterator<ElementT>>.Iterator(),
        ReadOnlySetIterator<ElementT> {
        protected abstract inner class Wrapper :
            AbstractEmptyCollection<ElementT, ReadOnlySetIterator<ElementT>>.Iterator.Wrapper()
    }

    @Suppress("EqualsOrHashCode")
    protected abstract inner class Wrapper :
        AbstractEmptyCollection<ElementT, ReadOnlySetIterator<ElementT>>.Wrapper(),
        KCReadOnlySet<ElementT>, KCRandomAccess {
        final override fun equals(other: Any?): KBoolean {
            if (this === other) {
                return true
            }

            if (other !is KCReadOnlySet<*>) {
                return false
            }

            if (this@AbstractEmptySet.count != Integer32.of(other.size)) {
                return false
            }

            return true
        }

        final override fun spliterator(): Spliterator<@UnsafeVariance ElementT> {
            return super<KCReadOnlySet>.spliterator()
        }
    }
}