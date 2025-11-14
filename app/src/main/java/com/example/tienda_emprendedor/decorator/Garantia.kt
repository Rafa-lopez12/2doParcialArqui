package com.example.tienda_emprendedor.decorator


class GarantiaDecorator(
    producto: ProductoAire,
    private val años: Int = 2
) : ServicioDecorator(producto) {

    override fun getPrecioServicio(): Double = 80.0 * años

    override fun getNombreServicio(): String = "Garantía Extendida $años año${if(años > 1) "s" else ""}"

    override fun getDescripcionServicio(): String =
        "Garantía total de $años año${if(años > 1) "s" else ""} contra defectos de fábrica, incluye mano de obra y repuestos"

    override fun getIconoServicio(): String = "🛡️"
}