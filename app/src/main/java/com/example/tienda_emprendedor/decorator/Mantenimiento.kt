package com.example.tienda_emprendedor.decorator

class MantenimientoDecorator(
    producto: ProductoAire,
    private val visitas: Int = 3
) : ServicioDecorator(producto) {

    override fun getPrecioServicio(): Double = 40.0 * visitas

    override fun getNombreServicio(): String = "Mantenimiento Anual ($visitas visitas)"

    override fun getDescripcionServicio(): String =
        "$visitas servicios de mantenimiento preventivo al año: limpieza, revisión y recarga de gas"

    override fun getIconoServicio(): String = "🔧"
}