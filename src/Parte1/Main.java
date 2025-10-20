package Parte1;

public class Main {
    public static void main(String[] args) {
        System.out.println("===============================================================");
        System.out.println("        SISTEMA E-COMMERCE - INTERFACES");
        System.out.println("===============================================================\n");

        Cliente cliente1 = new Cliente("Juan Perez", "juan@email.com");
        
        Pedido pedido1 = new Pedido(1001, cliente1);
        
        System.out.println(">>> AGREGANDO PRODUCTOS AL PEDIDO <<<\n");
        Producto prod1 = new Producto("Notebook", 85000);
        Producto prod2 = new Producto("Mouse", 1500);
        Producto prod3 = new Producto("Teclado", 3500);
        
        pedido1.agregarProducto(prod1);
        pedido1.agregarProducto(prod2);
        pedido1.agregarProducto(prod3);
        
        System.out.println("\n>>> MOSTRANDO PEDIDO <<<");
        pedido1.mostrarPedido();
        
        System.out.println("\n>>> CAMBIANDO ESTADO DEL PEDIDO <<<\n");
        pedido1.cambiarEstado("En preparacion");
        pedido1.cambiarEstado("Enviado");
        pedido1.cambiarEstado("Entregado");
        
        System.out.println("\n>>> PROCESANDO PAGO CON TARJETA <<<\n");
        TarjetaCredito tarjeta = new TarjetaCredito("1234-5678-9012-3456");
        tarjeta.aplicarDescuento(10);
        tarjeta.procesarPago(pedido1.calcularTotal());
        
        System.out.println("\n>>> SEGUNDO PEDIDO <<<\n");
        Cliente cliente2 = new Cliente("Maria Lopez", "maria@email.com");
        Pedido pedido2 = new Pedido(1002, cliente2);
        
        Producto prod4 = new Producto("Celular", 45000);
        Producto prod5 = new Producto("Funda", 800);
        
        pedido2.agregarProducto(prod4);
        pedido2.agregarProducto(prod5);
        
        pedido2.mostrarPedido();
        
        System.out.println("\n>>> PROCESANDO PAGO CON PAYPAL <<<\n");
        PayPal paypal = new PayPal("maria@email.com");
        paypal.procesarPago(pedido2.calcularTotal());
        
        System.out.println("\n===============================================================");
        System.out.println("              FIN DEL PROGRAMA");
        System.out.println("===============================================================");
    }
}