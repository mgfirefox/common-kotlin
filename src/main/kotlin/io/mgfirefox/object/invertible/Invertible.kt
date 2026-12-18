package io.mgfirefox.`object`.invertible

interface Invertible<InvertedT> {
    fun invert(): InvertedT

    operator fun not(): InvertedT {
        return invert()
    }
}