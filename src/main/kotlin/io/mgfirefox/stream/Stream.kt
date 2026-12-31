@file:JvmName("StreamUtility")

package io.mgfirefox.stream

interface Stream<out ElementT, out StreamT>
// @formatter:off
    where StreamT : Stream<ElementT, StreamT> { // @formatter:on
    fun unwrapStream(): KSStream<ElementT>
}

fun <ElementT, StreamT> StreamT.unwrapJavaStream(): JUSStream<ElementT, *>
// @formatter:off
    where StreamT : Stream<ElementT, *> { // @formatter:on
    return unwrapStream().toJavaStream()
}

private fun <ElementT, StreamT> StreamT.toJavaStream(): JUSStream<ElementT, *>
// @formatter:off
        where StreamT : KSStream<ElementT> { // @formatter:on
    return toList().stream()
}