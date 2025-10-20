package Parte1;

public class PayPal implements Pago {
    private String email;

    public PayPal(String email) {
        this.email = email;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago procesado con PayPal");
        System.out.println("Email: " + email);
        System.out.println("Total: $" + monto);
    }
}