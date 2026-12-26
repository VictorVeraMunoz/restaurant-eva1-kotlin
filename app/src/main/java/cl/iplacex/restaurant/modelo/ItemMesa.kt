package cl.iplacex.restaurant.modelo

class ItemMesa(val itemMenu: ItemMenu, var cantidad: Int) {

    // Calcula el subtotal
    fun calcularSubtotal(): Int = itemMenu.precio * cantidad
}