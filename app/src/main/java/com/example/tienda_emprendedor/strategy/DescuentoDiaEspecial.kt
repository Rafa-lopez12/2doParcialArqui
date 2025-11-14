package com.example.tienda_emprendedor.strategy

import com.example.tienda_emprendedor.model.Venta
import java.text.SimpleDateFormat
import java.util.*


class DescuentoDiaEspecial(
    private val porcentaje: Double = 0.15,
    private val fechaInicio: String = "2025-11-01",
    private val fechaFin: String = "2025-12-31"
) : PricingStrategy {

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    override fun calcular(venta: Venta): Double {
        val subtotal = venta.total

        if (estaEnRango()) {
            val descuento = subtotal * porcentaje
            return subtotal - descuento
        }

        return subtotal
    }

    private fun estaEnRango(): Boolean {
        return try {
            val fechaActual = Date()
            val inicio = dateFormat.parse(fechaInicio) ?: return false
            val fin = dateFormat.parse(fechaFin) ?: return false

            fechaActual >= inicio && fechaActual <= fin
        } catch (e: Exception) {
            false
        }
    }

    override fun getNombre(): String {
        return "Descuento ${(porcentaje * 100).toInt()}%"
    }

    override fun getDescripcion(): String {
        return "Descuento del ${(porcentaje * 100).toInt()}% válido del $fechaInicio al $fechaFin"
    }
}