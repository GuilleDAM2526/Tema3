package ejemplo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name = "pedido") 
public class Pedido { 
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private int id; 
 
    @Column(nullable = false, length = 100) 
    private String nombre; 
 
    @Column(nullable = false) 
    private int cantidad; 
 
    @Column(nullable = true, length = 300) 
    private String descripcion; 
 
    @Column(nullable = true) 
    private int lote; 

    public Pedido() {
    }

    public Pedido(String nombre, int cantidad, String descripcion, int lote) { 
        this.nombre = nombre; 
        this.cantidad = cantidad; 
        this.descripcion = descripcion; 
        this.lote = lote; 
    } 
    public Pedido(String nombre, int cantidad) { 
        this.nombre = nombre; 
        this.cantidad = cantidad; 
    } 
 
    public int getId() { 
        return id; 
    } 
 
    public void setId(int id) { 
        this.id = id; 
    } 
 
    public String getNombre() { 
        return nombre; 
    } 
 
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    } 
 
    public int getCantidad() { 
        return cantidad; 
    } 
 
    public void setCantidad(int cantidad) { 
        this.cantidad = cantidad; 
    } 
 
    public String getDescripcion() { 
        return descripcion; 
    } 
 
    public void setDescripcion(String descripcion) { 
        this.descripcion = descripcion; 
    } 
 
    public int getLote() { 
        return lote; 
    } 
 
    public void setLote(int lote) { 
        this.lote = lote; 
    } 
}