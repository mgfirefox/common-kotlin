package io.mgfirefox.iterator.collection.set

import io.mgfirefox.iterator.collection.CollectionIterator

interface SetIterator<ElementT> : CollectionIterator<ElementT>, ReadOnlySetIterator<ElementT>,
    WriteOnlySetIterator<ElementT>