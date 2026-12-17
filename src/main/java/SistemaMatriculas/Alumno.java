package SistemaMatriculas;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


/*
1.1. Entidad Alumno (tabla: alumno)
- id: Long, PK autogenerada (IDENTITY)
- nombre: String (máx. 100), no nulo
- email: String (máx. 150), no nulo, único
- matriculas: List<Matricula> (relación OneToMany bidireccional con cascade ALL y
orphanRemoval)
*/

@Entity
@Table (name= "alumno")
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 100, nullable = false)
    private String nombre;

    @Column(length = 150, nullable = false, unique = true)
    private String email;

    @OneToMany(
            mappedBy = "alumno",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Matricula> matriculas = new ArrayList<>();

    public Alumno() {
    }

    public Alumno(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public Alumno(String nombre, String email, List<Matricula> matriculas) {
        this.nombre = nombre;
        this.email = email;
        this.matriculas = matriculas;
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Matricula> getMatriculas() {
        return matriculas;
    }

    public void setMatriculas(List<Matricula> matriculas) {
        this.matriculas = matriculas;
    }
}

