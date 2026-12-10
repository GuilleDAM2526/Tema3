package Ejercicio2;
/*
 * Proyecto
 * Atributos: id, nombre (obligatorio, máx 120).
 * Relación:
 *  N:M con Empleado mediante tabla intermedia empleado_proyecto(proyecto_id, empleado_id).
 *  Métodos helper addEmpleado(Empleado e) y removeEmpleado(Empleado e).
 */

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "proyecto")
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @ManyToMany
    @JoinTable(
            name = "empleado_proyecto",
            joinColumns = @JoinColumn(name = "proyecto_id"),
            inverseJoinColumns = @JoinColumn(name = "empleado_id")
    )
    private Set<Empleado> empleados = new HashSet<>();

    public Proyecto() {}

    public Proyecto(String nombre) {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Set<Empleado> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(Set<Empleado> empleados) {
        this.empleados = empleados;
    }

    public void addEmpleado(Empleado e) {
        if (empleados.add(e)) {
            e.getProyectos().add(this);
        }
    }

    public void removeEmpleado(Empleado e) {
        if (empleados.remove(e)) {
            e.getProyectos().remove(this);
        }
    }
}
