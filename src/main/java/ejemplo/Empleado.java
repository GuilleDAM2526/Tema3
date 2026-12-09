package ejemplo;

import jakarta.persistence.*;

import java.math.BigDecimal;

/*
 * use guille;
 *   CREATE TABLE empleados (
 *   id INT AUTO_INCREMENT PRIMARY KEY,
 *   nombre VARCHAR(100) NOT NULL,
 *   salario DECIMAL(10,2),
 *   departamento_id INT NOT NULL,
 *   CONSTRAINT fk_dep FOREIGN KEY (departamento_id) REFERENCES departamentos(id)
 * );
 */
@Entity
@Table(name = "empleados")
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column (nullable = false, length = 100)
    private String nombre;

    @Column(precision = 10, scale = 2)
    private BigDecimal salario;

    @ManyToOne
    @JoinColumn (name = "departamento_id", nullable = false)
    private Departamento dep;

    public Empleado(int id, String nombre, BigDecimal salario, Departamento dep) {
        this.id = id;
        this.nombre = nombre;
        this.salario = salario;
        this.dep = dep;
    }
    public Empleado() {}

    public Empleado(String nombre, BigDecimal bigDecimal, Departamento d) {
        this.nombre = nombre;
        this.salario = bigDecimal;
        this.dep = d;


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

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public Departamento getDep() {
        return dep;
    }

    public void setDep(Departamento dep) {
        this.dep = dep;
    }
}
