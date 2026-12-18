package io.mgfirefox.`object`.invertible

interface Invertible<out InvertedT> {
    fun invert(): InvertedT

    operator fun not(): InvertedT {
        return invert()
    }
}