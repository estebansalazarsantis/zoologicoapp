package com.example.zoologicoapp

import com.example.zoologicoapp.data.local.Converters
import org.junit.Assert.assertEquals
import org.junit.Test

class ConvertersTest {

    private val converters = Converters()

    @Test
    fun fromStringList_convertsListToString() {
        val input = listOf("carne", "peces", "aves")

        val result = converters.fromStringList(input)

        assertEquals("carne||peces||aves", result)
    }

    @Test
    fun toStringList_convertsStringToList() {
        val input = "selva||sabana||bosque"

        val result = converters.toStringList(input)

        assertEquals(listOf("selva", "sabana", "bosque"), result)
    }

    @Test
    fun toStringList_returnsEmptyListWhenStringIsBlank() {
        val input = ""

        val result = converters.toStringList(input)

        assertEquals(emptyList<String>(), result)
    }
}