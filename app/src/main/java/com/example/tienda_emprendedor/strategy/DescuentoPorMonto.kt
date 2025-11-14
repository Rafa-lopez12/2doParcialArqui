package com.example.tienda_emprendedor.strategy

import com.example.tienda_emprendedor.model.Venta

class DescuentoPorMonto(
    private val umbral: Double = 500.0,
    private val porcentaje: Double = 0.05
) : PricingStrategy {

    override fun calcular(venta: Venta): Double {
        val subtotal = venta.total

        if (subtotal >= umbral) {
            val descuento = subtotal * porcentaje
            return subtotal - descuento
        }

        return subtotal
    }

    override fun getNombre(): String {
        return "Descuento por Monto"
    }

    override fun getDescripcion(): String {
        return "Descuento del ${(porcentaje * 100).toInt()}% en compras mayores a $${umbral.toInt()}"
    }
}