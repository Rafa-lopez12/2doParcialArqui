package com.example.tienda_emprendedor.decorator
import com.example.tienda_emprendedor.decorator.ProductoAire

abstract class ServicioDecorator(
    protected val productoBase: ProductoAire
) : ProductoAire {


    abstract fun getPrecioServicio(): Double


    abstract fun getNombreServicio(): String


    abstract fun getDescripcionServicio(): String


    abstract fun getIconoServicio(): String



    override fun getNombre(): String {
        return productoBase.getNombre()
    }

    override fun getDescripcion(): String {
        return "${productoBase.getDescripcion()}\n+ ${getDescripcionServicio()}"
    }

    override fun getPrecio(): Double {
        return productoBase.getPrecio() + getPrecioServicio()
    }

    override fun getDetalles(): List<String> {
        return productoBase.getDetalles() +
                "  ${getIconoServicio()} ${getNombreServicio()}: +$${String.format("%.2f", getPrecioServicio())}"
    }

    override fun getProductoId(): Int {
        return productoBase.getProductoId()
    }
}