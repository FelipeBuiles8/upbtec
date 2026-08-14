package com.felipe.upbtec

data class producto (
    val nombre: String,
    val categoria: String,
    val precio: Double,
    val stock: Int,
)

fun productosDisponibles(producto: List<producto>): List<producto> {
    return producto.filter { it.stock > 0 }
}

fun productosCostosos(producto: List<producto>): List<producto> {
    return producto.filter { it.precio > 100.000}

}
fun buscarProductos(
    productos: List<producto>,
    criterio: (producto) -> Boolean
): List<producto> {
    return productos.filter(criterio)

}

fun main(){
    val productos = listOf(
        producto(nombre = "camisa polo", categoria = "formal", precio = 230.000, stock = 55 ),
        producto(nombre = "camiseta", categoria = "verano", precio = 98.000, stock = 33),
        producto(nombre = "pantaloneta", categoria = "playa", precio = 205.000, stock = 28 ),
        producto(nombre = "tenis", categoria = "deporte", precio = 230.000, stock = 67 ),
    )

    println("--------------------------------")
    println(" Prendas de vestir disponibles:")
    productosDisponibles(productos).forEach { println(it) }

    println("--------------------------------")
    println(" Productos costosos:")
    productosCostosos(productos).forEach { println(it) }

    println("---------------------------------")
    println(" Buscar productos:")
    buscarProductos(productos) {it.nombre == "pantaloneta" }.forEach { println(it) }
}