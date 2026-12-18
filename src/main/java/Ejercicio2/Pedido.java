package Ejercicio2;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import java.time.LocalDate;

/* Atributos:
 *           * id,
 *           * fecha (LocalDate, por defecto now())
 *           * total (double).
 * Relaciones:
 * N:1 con Cliente (FK cliente_id, LAZY).
 * N:M con Producto mediante tabla intermedia pedido_producto
 *       (columnas pedido_id, producto_id).
 * Requisitos:
 *  Tabla: pedido y pedido_producto.
 * Métodos helper addProducto(Producto p) y removeProducto(Producto p) (mantener ambos lados de la relación).*/


@Entity
@Table(name = "pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha = LocalDate.now();

    @Column(nullable = false)
    private double total;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToMany
    @JoinTable(
            name = "pedido_producto",
            joinColumns = @JoinColumn(name = "pedido_id"),
            inverseJoinColumns = @JoinColumn(name = "producto_id")
    )
    private Set<Producto> productos = new HashSet<>();

    public Pedido(){}



    public Pedido(LocalDate fecha, double total, Cliente cliente, Set<Producto> productos) {
        this.fecha = fecha;
        this.total = total;
        this.cliente = cliente;
        this.productos = productos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Set<Producto> getProductos() { return productos; }

    public void setProductos(Set<Producto> productos) { this.productos = productos; }

    public void addProducto(Producto p){
        if (productos.add(p)){
            p.getPedidos().add(this);
        }
    }
    public void removeProducto(Producto p){
        if (productos.remove(p)){
            p.getPedidos().remove(this);
        }
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public Cliente getCliente() {
        return cliente;
    }


}
