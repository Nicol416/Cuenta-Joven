open class CuentaBancaria(
    val titular: String,
    val saldo: Double
) {
    open fun mostrarTipoCuenta() {
        println("Cuenta Bancaria")
    }
}

class CuentaJoven(
    titular: String,
    saldo: Double,
    val descuento: Double
) : CuentaBancaria(titular, saldo) {

    override fun mostrarTipoCuenta() {
        println("Cuenta Joven")
        println("Descuento: $descuento%")
    }
}

fun main() {

    val cuentaJoven = CuentaJoven(
        "Nicol",
        150000.0,
        10.0
    )

    val cuentas: List<CuentaBancaria> = listOf(cuentaJoven)

    for (cuenta in cuentas) {
        println("Titular: ${cuenta.titular}")
        println("Saldo: ${cuenta.saldo}")
        cuenta.mostrarTipoCuenta()
    }
}