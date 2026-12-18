package Ejercicio2;

import jakarta.persistence.*;
import java.util.Set;
import java.util.HashSet;

/*
 * Atributos:   id (Long, PK, autoincrement)
 *              nombre (String, obligatorio, máx 120),
 *              precio (double)
 *              stock (int).
 * Relación:    N:M con Pedido.
 * Requisitos:
 *  Tabla: producto.
 *  Implementa toString() legible.
 */
@Entity
@Table(name = "producto")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column
    private double precio;

    @Column
    private int stock;

    @ManyToMany(mappedBy = "productos")
    private Set<Pedido> pedidos = new HashSet<>();

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    public Producto() {}

    public Producto (String nombre) { this.nombre = nombre; }

    public Set<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(Set<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Id: " + id
        + ", Nombre: " + nombre
        + ", Precio: " + precio
        + ", Stock: " + stock;
    }
}
