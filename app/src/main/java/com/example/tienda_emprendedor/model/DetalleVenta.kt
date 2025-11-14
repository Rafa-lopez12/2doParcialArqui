package com.example.tienda_emprendedor.model

data class DetalleVenta(
    var ventaId: Int = 0,
    var productoId: Int = 0,
    var cantidad: Int = 1,
    var precioUnitario: Double = 0.0,
    var subtotal: Double = 0.0,

    var nombreProducto: String = "",
    var descripcionProducto: String = "",
    var stockDisponible: Int = 0,
    var nombreCategoria: String = "",
    var subcategoria: String = "",

    var esServicio: Boolean = false,
    var tipoServicio: String = ""
) {
    fun calcularSubtotal(): Double {
        return cantidad * precioUnitario
    }

    companion object {

        fun crearServicio(
            nombreServicio: String,
            descripcion: String,
            precio: Double,
            tipoServicio: String
        ): DetalleVenta {
            return DetalleVenta(
                productoId = 0,
                cantidad = 1,
                precioUnitario = precio,
                subtotal = precio,
                nombreProducto = nombreServicio,
                descripcionProducto = descripcion,
                esServicio = true,
                tipoServicio = tipoServicio
            )
        }
    }
}