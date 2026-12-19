package io.mgfirefox.`object`.invertible

interface Invertible<out ResultT>
// @formatter:off
    where ResultT : Invertible<ResultT> { // @formatter:on
    fun invert(): ResultT

    operator fun not(): ResultT {
        return invert()
    }
}