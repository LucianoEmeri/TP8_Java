package Parte1;

public class TarjetaCredito implements PagoConDescuento {
    private String numero;
    private double descuento;

    public TarjetaCredito(String numero) {
        this.numero = numero;
        this.descuento = 0;
    }

    @Override
    public void procesarPago(double monto) {
        double montoFinal = monto - (monto * descuento / 100);
        System.out.println("Pago procesado con Tarjeta " + numero);
        System.out.println("Monto: $" + monto);
        if (descuento > 0) {
            System.out.println("Descuento: " + descuento + "%");
            System.out.println("Total a pagar: $" + montoFinal);
        }
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        this.descuento = porcentaje;
        System.out.println("Descuento aplicado: " + porcentaje + "%");
    }
}