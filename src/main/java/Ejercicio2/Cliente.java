package Ejercicio2;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/* Atributos:   id,
 *              nombre (obligatorio)
 *              email (único, máx 180)
 *              fechaRegistro (LocalDate, por defecto now()).
 * Relación: 1:N con Pedido (un cliente tiene muchos pedidos).
 * Requisitos:
 *  Tabla: cliente.
 *  @OneToMany(mappedBy="cliente", cascade = ALL, orphanRemoval = true).
 *  Métodos helper addPedido(Pedido p) y removePedido(Pedido p).
 */
@Entity
@Table(name = "cliente")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(unique = true, length = 180)
    private String email;

    @Column(nullable = false)
    private LocalDate fechaRegistro = LocalDate.now();

    @OneToMany(
            mappedBy="cliente",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Pedido> pedidos = new ArrayList<>();

    public Cliente() {}

    public Cliente(String nombre, String email, LocalDate fechaRegistro) {
        this.nombre = nombre;
        this.email = email;
        this.fechaRegistro = fechaRegistro;
    }
     public void addPedido(Pedido p) {
        pedidos.add(p);
        p.setCliente(this);
     }
     public void removePedido(Pedido p) {
         if (pedidos.remove(p)) {
             p.setCliente(null);
         }

     }

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public LocalDate getFechaRegistro() { return fechaRegistro; }

    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public List<Pedido> getPedidos() { return pedidos; }

    public void setPedidos(List<Pedido> pedidos) { this.pedidos = pedidos; }
}
