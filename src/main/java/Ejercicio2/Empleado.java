package Ejercicio2;

import jakarta.persistence.*;
import java.util.Set;
import java.util.HashSet;
/*
 * Empleado (clase base)
 *  Atributos: id, nombre (obligatorio), salario (double).
 *  Relaciones:
 *      N:1 con Departamento (FK departamento_id, LAZY).
 *      N:M con Proyecto (lado inverso).
 *  Herencia:
 *      Estrategia @Inheritance(strategy = InheritanceType.JOINED).
 *  Tabla: empleado.
 */



@Entity
@Table(name = "empleado")
@Inheritance(strategy = InheritanceType.JOINED)
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 100)
    private String nombre;

    @Column
    private double salario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "departamento_id")
    private Departamento departamento;

    @ManyToMany(mappedBy = "empleados")
    private Set<Proyecto> proyectos = new HashSet<>();

    public Empleado() {}



    public Empleado(String nombre, double salario, Departamento departamento, Set<Proyecto> proyectos) {
        this.nombre = nombre;
        this.salario = salario;
        this.departamento = departamento;
        this.proyectos = proyectos;
    }

    public Empleado(String nombre, Departamento departamento) {
        this.nombre = nombre;
        this.departamento = departamento;
    }
    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public Empleado(String nombre, double salario, Departamento departamento) {}

    public Empleado(String nombre){this.nombre = nombre;}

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

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public Set<Proyecto> getProyectoSet() {
        return proyectos;
    }

    public void setProyectoSet(Set<Proyecto> proyectos) {
        this.proyectos = proyectos;
    }

    public Set<Proyecto> getProyectos() {
        return proyectos;
    }

    public void setProyectos(Set<Proyecto> proyectos) {
        this.proyectos = proyectos;
    }
}
