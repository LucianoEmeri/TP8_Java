package Parte1;

import java.util.ArrayList;
import java.util.List;

public class Pedido implements Pagable {
    private int numeroPedido;
    private List<Producto> productos;
    private String estado;
    private Cliente cliente;

    public Pedido(int numeroPedido, Cliente cliente) {
        this.numeroPedido = numeroPedido;
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.estado = "Pendiente";
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public String getEstado() {
        return estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
        System.out.println("Producto agregado: " + p.getNombre());
    }

    @Override
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularTotal();
        }
        return total;
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        if (cliente != null) {
            cliente.notificar("Tu pedido #" + numeroPedido + " cambio a: " + estado);
        }
    }

    public void mostrarPedido() {
        System.out.println("\n=================== PEDIDO #" + numeroPedido + " ===================");
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Estado: " + estado);
        System.out.println("Productos:");
        for (Producto p : productos) {
            System.out.println("  - " + p.getNombre() + ": $" + p.getPrecio());
        }
        System.out.println("Total: $" + calcularTotal());
        System.out.println("======================================================");
    }
}