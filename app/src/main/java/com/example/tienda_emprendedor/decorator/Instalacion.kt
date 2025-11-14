package com.example.tienda_emprendedor.decorator


class InstalacionDecorator(
    producto: ProductoAire
) : ServicioDecorator(producto) {

    override fun getPrecioServicio(): Double = 150.0

    override fun getNombreServicio(): String = "Instalación Profesional"

    override fun getDescripcionServicio(): String =
        "Instalación completa por técnicos certificados, incluye mano de obra y materiales básicos"

    override fun getIconoServicio(): String = "🔧"
}