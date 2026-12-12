package io.mgfirefox.stream

interface Stream<out ElementT> {
    fun unwrapStream(): KCStream<ElementT>

    fun unwrapJavaStream(): JUSStream<ElementT, *>
}