package com.example.tienda_emprendedor.strategy

import com.example.tienda_emprendedor.model.Venta


interface PricingStrategy {

    fun calcular(venta: Venta): Double


    fun getNombre(): String


    fun getDescripcion(): String
}