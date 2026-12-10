package Ejercicio2;

import ejemplo.Empleado;
import jakarta.persistence.*;
import org.hibernate.Length;

import java.util.ArrayList;
import java.util.List;

/* Departamento
 *  Atributos: id, nombre (obligatorio).
 *  Relación: 1:N con Empleado.
 *  Requisitos:
 *    Tabla: departamento.
 *    Métodos helper addEmpleado(Empleado e) y removeEmpleado(Empleado e).
 */
@Entity
@Table(name = "departamento")
public class Departamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 100)
    private String nombre;

    @OneToMany(mappedBy = "departamentos")
    private List<Empleado> empleados = new ArrayList<>();

    public Departamento() {}
    public Departamento(String nombre) {
        this.nombre = nombre;
    }

    public void addEmpleado(Empleado e) {
        empleados.add(e);
        e.setDepartamento(this);
    }

    public void removeEmpleado(Empleado e) {
        if(empleados.remove(e)) {
            e.setDepartamento(null);
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(List<Empleado> empleados) {
        this.empleados = empleados;
    }
}
