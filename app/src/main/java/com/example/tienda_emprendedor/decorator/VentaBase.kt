package com.example.tienda_emprendedor.decorator

class VentaBase(
    private val montoTotal: Double
) : ProductoAire {

    override fun getNombre(): String {
        return "Venta de Aires Acondicionados"
    }

    override fun getDescripcion(): String {
        return "Venta base sin servicios adicionales"
    }

    override fun getPrecio(): Double {
        return montoTotal
    }

    override fun getDetalles(): List<String> {
        return listOf(
            "💰 Monto total de productos: $${String.format("%.2f", montoTotal)}"
        )
    }

    override fun getProductoId(): Int {
        return 0 // No aplica para ventas
    }
}