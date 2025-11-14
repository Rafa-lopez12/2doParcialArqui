package com.example.tienda_emprendedor.strategy

import com.example.tienda_emprendedor.model.Venta
import com.example.tienda_emprendedor.strategy.PricingStrategy

class PricingContext(private var strategy: PricingStrategy = SinDescuento()) {


    fun setStrategy(nuevaEstrategia: PricingStrategy) {
        strategy = nuevaEstrategia

    }

    fun getStrategy(): PricingStrategy {
        return strategy
    }


    fun calcularTotal(venta: Venta): Double {
        val resultado = strategy.calcular(venta)
        return resultado
    }


    fun getNombreEstrategiaActual(): String {
        return strategy.getNombre()
    }


    fun getDescripcionEstrategiaActual(): String {
        return strategy.getDescripcion()
    }
}