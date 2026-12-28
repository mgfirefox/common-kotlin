package io.mgfirefox.collection.set

import io.mgfirefox.collection.AbstractCollection
import io.mgfirefox.collection.KCCollection
import io.mgfirefox.collection.KCReadOnlyCollection
import io.mgfirefox.collection.iterator.KCCollectionIterator
import io.mgfirefox.collection.iterator.set.SetIterator
import io.mgfirefox.data.bool.Boolean
import io.mgfirefox.data.bool.KBoolean
import io.mgfirefox.data.string.utf.Utf16String
import io.mgfirefox.function.predicate.JUFPredicate
import io.mgfirefox.utility.hash.HashCodeBuilder
import java.util.Spliterator
import java.util.function.Consumer

abstract class AbstractSet<ElementT> protected constructor() :
    AbstractCollection<ElementT, SetIterator<ElementT>>(), Set<ElementT> {
    final override fun isEqualTo(other: Any?): Boolean {
        if (this === other) {
            return Boolean.TRUE
        }

        if (other !is ReadOnlySet<*>) {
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

    final override fun add(element: ElementT) {
        insert(element)
    }

    final override fun clear() {
        super.clear()
    }

    final override fun unwrapCollection(): KCCollection<ElementT> {
        return unwrapSet()
    }

    final override fun unwrapReadOnlySet(): KCReadOnlySet<ElementT> {
        return unwrapSet()
    }

    final override fun unwrapWriteOnlySet(): KCWriteOnlySet<ElementT> {
        return unwrapSet()
    }

    final override fun toUtf16String(): Utf16String {
        TODO("Not yet implemented")
    }

    protected abstract inner class Iterator :
        AbstractCollection<ElementT, SetIterator<ElementT>>.Iterator(), SetIterator<ElementT> {
        @Suppress("INAPPLICABLE_JVM_NAME")
        @get:JvmName("getIsEachFlagValid")
        final override val isEachFlagValid: Boolean
            get() = super.isEachFlagValid

        final override fun resetState() {
            super.resetState()
        }

        protected abstract inner class Wrapper :
            AbstractCollection<ElementT, SetIterator<ElementT>>.Iterator.Wrapper(),
            KCCollectionIterator<ElementT> {
            final override fun forEachRemaining(action: Consumer<in ElementT>) {
                super<AbstractCollection.Iterator.Wrapper>.forEachRemaining(action)
            }
        }
    }

    @Suppress("EqualsOrHashCode")
    protected abstract inner class Wrapper :
        AbstractCollection<ElementT, SetIterator<ElementT>>.Wrapper(), KCSet<ElementT> {
        final override fun equals(other: Any?): KBoolean {
            if (this === other) {
                return true
            }

            if (other !is KCReadOnlySet<*>) {
                return false
            }

            if (!equalsCollection(other) == Boolean.TRUE) {
                return false
            }

            return true
        }

        final override fun spliterator(): Spliterator<ElementT> {
            return super<KCSet>.spliterator()
        }

        final override fun add(element: ElementT): KBoolean {
            val isElementAdded = this@AbstractSet.insert(element)

            return isElementAdded.unwrapBoolean()
        }

        final override fun addAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            var isAnyElementAdded = Boolean.FALSE

            for (element: ElementT in elements) {
                val isElementAdded: Boolean = this@AbstractSet.insert(element)

                if (isAnyElementAdded == Boolean.TRUE) {
                    continue
                }

                isAnyElementAdded = isElementAdded
            }

            return isAnyElementAdded.unwrapBoolean()
        }

        final override fun removeIf(filter: JUFPredicate<ElementT>): KBoolean {
            return super<AbstractCollection.Wrapper>.removeIf(filter)
        }

        final override fun retainAll(elements: KCReadOnlyCollection<ElementT>): KBoolean {
            return super.retainAll(elements)
        }

        final override fun forEach(action: Consumer<in ElementT>) {
            super<AbstractCollection.Wrapper>.forEach(action)
        }
    }
}