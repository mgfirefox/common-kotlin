package io.mgfirefox.collection.iterator

class ElementWriteOnlyIterator<in ElementT>(private val iterator: KCWriteOnlyIterator<ElementT>) :
    WriteOnlyIterator<ElementT> {

    override fun hasNext(): Boolean {
        return iterator.hasNext()
    }

    override fun advance(): Boolean {
        if (!hasNext()) {
            return false
        }

        iterator.next()

        return true
    }

    override fun remove() {
        iterator.remove()
    }

    override fun unwrapWriteOnlyIterator(): KCWriteOnlyIterator<ElementT> {
        return iterator
    }
}