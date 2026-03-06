package gestioncuentas;

/**
 * Clase que representa una cuenta bancaria.
 * @author ISSAM
 * @version 1.0
 */
public class Cuenta {

    public Cuenta(String titular) {
        this.titular = titular;
    }

    private String titular;
    private double saldo;

    public Cuenta() {
        setSaldo(0);
    }

    /**
     * Muestra los datos de la cuenta.
     * @param saldo
     */
    public void mostrarDatos() {
        System.out.println("Titular: " + getTitular());
        System.out.println("Saldo: " + getSaldo());
    }

    public boolean retirarConControl(double cantidad) {
        return extracted(cantidad);
    }

    private boolean extracted(double cantidad) {
        if (cantidad <= getSaldo()) {
            setSaldo(getSaldo() - cantidad);
            return true;
        } else {
            return false;
        }
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
