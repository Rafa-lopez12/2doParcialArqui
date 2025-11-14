package com.example.tienda_emprendedor.decorator


class KitLimpiezaDecorator(
    producto: ProductoAire
) : ServicioDecorator(producto) {

    override fun getPrecioServicio(): Double = 25.0

    override fun getNombreServicio(): String = "Kit de Limpieza Premium"

    override fun getDescripcionServicio(): String =
        "Kit completo: limpiador de filtros, spray antibacterial, cepillo especializado y manual de mantenimiento"

    override fun getIconoServicio(): String = "🧼"
}