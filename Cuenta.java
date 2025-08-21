public class Cuenta {
    String titular;
    Integer numeroCuenta;
    Double saldo;

    public Cuenta(String titular, Integer numeroCuenta, Double saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public Integer getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(Integer numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public void depositar(Double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println(titular + " depositó $" + monto + " en la Cuenta " + numeroCuenta + ". Nuevo saldo: $" + saldo);
        } else {
            System.out.println("El monto a depositar debe ser mayor a 0");
        }
    }

    public void retirar(Double monto) {
        if (monto > 0 && monto <= this.saldo) {
            this.saldo -= monto;
            System.out.println(titular + " retiró $" + monto + " de la Cuenta " + numeroCuenta + ". Nuevo saldo: $" + saldo);
        } else if (monto > this.saldo) {
            System.out.println("Fondos insuficientes. Saldo actual: $" + saldo);
        } else {
            System.out.println("El monto a retirar debe ser mayor a 0");
        }
    }

    public void transferir(Cuenta CuentaDestino, Double monto) {
        if (monto > 0 && monto <= this.saldo) {
            this.saldo -= monto;
            CuentaDestino.saldo += monto;
            System.out.println(this.titular + " transfirió $" + monto + " desde la Cuenta " + this.numeroCuenta + " hacia la Cuenta " + CuentaDestino.numeroCuenta + " de " + CuentaDestino.titular);
            System.out.println("Saldo restante de " + this.titular + ": $" + this.saldo);
            System.out.println("Nuevo saldo de " + CuentaDestino.titular + ": $" + CuentaDestino.saldo);
        } else if (monto > this.saldo) {
            System.out.println("Fondos insuficientes para la transferencia. Saldo actual: $" + this.saldo);
        } else {
            System.out.println("El monto a transferir debe ser mayor a 0");
        }
    }

    public void consultarSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de Cuenta: " + numeroCuenta);
        System.out.println("Saldo actual: $" + saldo);
        System.out.println("------------------------");
    }

    @Override
    public String toString() {
        return "Cuenta{" +
                "titular='" + titular + '\'' +
                ", numeroCuenta=" + numeroCuenta +
                ", saldo=$" + saldo +
                '}';
    }
}

class TestCuenta {
    public static void main(String[] args) {
        Cuenta cuenta1 = new Cuenta("Juan Pérez", 12345, 1000.0);
        Cuenta cuenta2 = new Cuenta("María García", 67890, 500.0);

        System.out.println("=== SALDOS INICIALES ===");
        cuenta1.consultarSaldo();
        cuenta2.consultarSaldo();

        System.out.println("=== OPERACIONES ===");
        cuenta1.depositar(200.0);
        cuenta1.retirar(150.0);
        cuenta1.transferir(cuenta2, 300.0);

        System.out.println("=== SALDOS FINALES ===");
        cuenta1.consultarSaldo();
        cuenta2.consultarSaldo();

        System.out.println("=== PRUEBAS DE VALIDACIÓN ===");
        cuenta1.retirar(2000.0);
        cuenta1.depositar(-50.0);
        cuenta1.transferir(cuenta2, 1500.0);
    }
}

