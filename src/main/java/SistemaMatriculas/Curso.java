package SistemaMatriculas;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/*
1.2. Entidad Curso (tabla: curso)
- id: Long, PK autogenerada (IDENTITY)
- nombre: String (máx. 100), no nulo
- creditos: Integer, no nulo, mínimo 1
- matriculas: List<Matricula> (OneToMany con Matricula)
*/
@Entity
@Table(name = "curso")
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column (length = 100, nullable = false)
    private String nombre;

    @Min(1)
    @Column (nullable = false)
    private Integer creditos;

    @OneToMany(
            mappedBy = "curso",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Matricula> matriculas = new ArrayList<>();

    public Curso() {}
    public Curso(String nombre, Integer creditos) {
        this.nombre = nombre;
        this.creditos = creditos;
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

    public Integer getCreditos() {
        return creditos;
    }

    public void setCreditos(Integer creditos) {
        this.creditos = creditos;
    }

    public List<Matricula> getMatriculas() {
        return matriculas;
    }

    public void setMatriculas(List<Matricula> matriculas) {
        this.matriculas = matriculas;
    }


}
