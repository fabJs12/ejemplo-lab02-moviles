package ejemplo

fun main() {
    val auto1 = Auto("Toyota", "Corolla")
    auto1.encender()
    auto1.revisar()
    auto1.acelerar(40)

    val tesla = AutoElectrico("Tesla", "Model 3", 85)
    tesla.encender()
    tesla.revisar()
    tesla.acelerar(60)
}
