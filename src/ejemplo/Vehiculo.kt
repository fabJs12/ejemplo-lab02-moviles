package ejemplo

abstract class Vehiculo(val marca: String) {
    abstract fun encender()
}

interface Mantenimiento {
    fun revisar()
}