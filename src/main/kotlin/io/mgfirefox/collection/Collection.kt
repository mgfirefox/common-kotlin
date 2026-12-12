package io.mgfirefox.collection

import io.mgfirefox.`object`.iterable.Iterable

interface Collection<ElementT> : Iterable<ElementT>, ReadOnlyCollection<ElementT>,
    WriteOnlyCollection<ElementT> {
    fun unwrapCollection(): KCCollection<ElementT>
}