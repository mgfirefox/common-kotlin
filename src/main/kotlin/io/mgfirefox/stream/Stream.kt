package io.mgfirefox.stream

interface Stream<out ElementT, out StreamT>
// @formatter:off
    where StreamT : Stream<ElementT, StreamT> { // @formatter:on
    fun unwrapStream(): KCStream<ElementT>

    fun unwrapJavaStream(): JUSStream<ElementT, *>
}