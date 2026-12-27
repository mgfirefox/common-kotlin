package io.mgfirefox.`object`.sequence.progression

import io.mgfirefox.`object`.sequence.Sequence

interface Progression<out ElementT> : Sequence<ElementT> {
    val first: ElementT
}