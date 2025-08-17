package org.innovation.mobile.core.base.mapper

abstract class BaseMapper<I, O> {
    abstract fun mapFrom(input: I): O
    abstract fun mapTo(output: O): I
    fun mapFromList(input: List<I>):List<O> = input.map(::mapFrom)
    fun mapToList(output: List<O>):List<I> = output.map(::mapTo)
}