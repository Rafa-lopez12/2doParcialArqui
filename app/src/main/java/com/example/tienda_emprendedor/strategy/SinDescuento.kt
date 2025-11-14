package com.example.tienda_emprendedor.strategy

import com.example.tienda_emprendedor.model.Venta


class SinDescuento : PricingStrategy {

    override fun calcular(venta: Venta): Double {
        return venta.total
    }

    override fun getNombre(): String {
        return "Sin Descuento"
    }

    override fun getDescripcion(): String {
        return "No se aplica ningún descuento a la venta"
    }
}