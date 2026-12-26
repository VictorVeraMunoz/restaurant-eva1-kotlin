package cl.iplacex.restaurant

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView
import cl.iplacex.restaurant.modelo.CuentaMesa
import cl.iplacex.restaurant.modelo.ItemMenu
import cl.iplacex.restaurant.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale
import android.text.Editable
import android.widget.EditText
import androidx.core.widget.doAfterTextChanged
import androidx.appcompat.widget.SwitchCompat

class MainActivity : AppCompatActivity() {

    // MODELO
    // Cuenta de la mesa
    private val cuenta = CuentaMesa(mesa = 1)

    // Platos de la mesa (simulo cantidades por ahora) (cambiar adelante)
    private val pastelDeChoclo = ItemMesa(ItemMenu("Pastel de Choclo", 12_000), 0)
    private val cazuela = ItemMesa(ItemMenu("Cazuela", 10_000), 0)

    // Formato de pesos chilenos
    private val formatoPesos: NumberFormat =
        NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL")).apply {
            maximumFractionDigits = 0 //Numeros enteros dejandolo así
        }

    // VISTAS
    // lateinit se asignan después en onCreate, cuando la pantalla ya existe

    private lateinit var etCantPastel: EditText
    private lateinit var etCantCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvValorComida: TextView
    private lateinit var tvValorPropina: TextView
    private lateinit var tvValorTotal: TextView
    private lateinit var swPropina: SwitchCompat

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Agrego dos platos a la cuenta de la mesa
        cuenta.agregarItem(pastelDeChoclo)
        cuenta.agregarItem(cazuela)

        enlazarVistas()
        configurarEventos()
        actualizarPantalla()
    }

    // Busca cada vista del XML por su id y la guarda en su variable corresponiente
    private fun enlazarVistas() {
        etCantPastel = findViewById(R.id.etCantPastel)
        etCantCazuela = findViewById(R.id.etCantCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvValorComida = findViewById(R.id.tvValorComida)
        tvValorPropina = findViewById(R.id.tvValorPropina)
        tvValorTotal = findViewById(R.id.tvValorTotal)
        swPropina = findViewById(R.id.swPropina)

        // La cuenta parte con el mismo estado que el Switch actual
        //De esta manera no se invierte el check intuitivo.
        cuenta.aceptaPropina = swPropina.isChecked
    }

    // Si cambio una cantidad se vuelve a calcular tod0
    private fun configurarEventos() {
        etCantPastel.doAfterTextChanged { texto ->
            pastelDeChoclo.cantidad = convertirCantidad(texto)
            actualizarPantalla()
        }

        etCantCazuela.doAfterTextChanged { texto ->
            cazuela.cantidad = convertirCantidad(texto)
            actualizarPantalla()
            }

        // Se ejecuta al activar o desactivar la propina con el interruptor
        swPropina.setOnCheckedChangeListener { _, activado ->
            cuenta.aceptaPropina = activado
            actualizarPantalla()
        }
    }

    // Convierte el texto escrito en un número entero
    private fun convertirCantidad(texto: Editable?): Int {
        return texto.toString().toIntOrNull() ?: 0
    }

    // Muestra en pantalla los subtotales y totales calculados por el modelo
    private fun actualizarPantalla() {
        tvSubtotalPastel.text = formatoPesos.format(pastelDeChoclo.calcularSubtotal())
        tvSubtotalCazuela.text = formatoPesos.format(cazuela.calcularSubtotal())
        tvValorComida.text = formatoPesos.format(cuenta.calcularTotalSinPropina())
        tvValorPropina.text = formatoPesos.format(cuenta.calcularPropina())
        tvValorTotal.text = formatoPesos.format(cuenta.calcularTotalConPropina())
    }
}