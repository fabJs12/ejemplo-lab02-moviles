package ejemplo

open class Auto(marca: String, var modelo: String) : Vehiculo(marca), Mantenimiento {
    open var velocidad = 0

    override fun encender() {
        println("El auto $marca $modelo está encendido.")
    }

    override fun revisar() {
        println("Revisando motor y llantas del auto $marca $modelo.")
    }

    fun acelerar(incremento: Int) {
        velocidad += incremento
        println("Velocidad actual: $velocidad km/h")
    }
}

class AutoElectrico(marca: String, modelo: String, var bateria: Int) : Auto(marca, modelo) {

    override fun encender() {
        println("El auto eléctrico $marca $modelo está encendido con batería $bateria%.")
    }

    override fun revisar() {
        println("Revisando batería y sistema eléctrico de $marca $modelo.")
    }
}