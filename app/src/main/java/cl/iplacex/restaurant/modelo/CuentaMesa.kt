package cl.iplacex.restaurant.modelo

// y calcula los totales con y sin propina.
class CuentaMesa(val mesa: Int) {

    // Lista de platos pedidos.
    private val _items = mutableListOf<ItemMesa>()

    // Indica si el cliente acepta la propina del 10%
    var aceptaPropina: Boolean = true

    // Agrega un plato a partir del plato del menú y su cantidad, además es un tipo de dato Int, ya que debe ser entero.
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        agregarItem(ItemMesa(itemMenu, cantidad))
    }

    // Agrega un plato que ya viene armado como ItemMesa
    fun agregarItem(itemMesa: ItemMesa) {
        _items.add(itemMesa)
    }

    // Suma los subtotales de todos los platos de la mesa
    fun calcularTotalSinPropina(): Int = _items.sumOf { it.calcularSubtotal() }

    // Calcula el 10% del total, si no hay propina devuelve 0.
    fun calcularPropina(): Int =
        if (aceptaPropina) calcularTotalSinPropina() * 10 / 100 else 0

    // Total final.
    fun calcularTotalConPropina(): Int = calcularTotalSinPropina() + calcularPropina()
}
