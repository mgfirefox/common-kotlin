package io.mgfirefox.`object`.invertible

interface Invertible<out InvertedT>
// @formatter:off
    where InvertedT : Invertible<InvertedT> { // @formatter:on
    fun invert(): InvertedT

    operator fun not(): InvertedT {
        return invert()
    }
}