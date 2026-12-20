package io.mgfirefox.collection.iterator.set

import io.mgfirefox.collection.iterator.CollectionIterator

interface SetIterator<ElementT> : CollectionIterator<ElementT>, ReadOnlySetIterator<ElementT>,
    WriteOnlySetIterator<ElementT>