package com.example.tienda_emprendedor.decorator

interface ProductoAire {


    fun getNombre(): String

    fun getDescripcion(): String


    fun getPrecio(): Double

    fun getDetalles(): List<String>

    fun getProductoId(): Int

}