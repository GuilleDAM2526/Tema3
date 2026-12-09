package ejemplo;

import jakarta.persistence.*;

import java.util.List;

/*
* use guille;
*   CREATE TABLE departamentos (
*   id INT AUTO_INCREMENT PRIMARY KEY,
*   nombre VARCHAR(100) NOT NULL
*   );
*
* */
@Entity
@Table(name = "departamentos")
public class Departamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @OneToMany(mappedBy = "dep")
    private List<Empleado> empleados;



    public Departamento(String nombre) {
        this.nombre = nombre;
    }
    public Departamento() {}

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

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(List<Empleado> empleados) {
        this.empleados = empleados;
    }
}
