package SistemaMatriculas;

/*
1.3. Entidad Matricula (tabla: matricula)
- id: Long, PK autogenerada (IDENTITY)
- alumno: Alumno (ManyToOne, FK alumno_id)
- curso: Curso (ManyToOne, FK curso_id)
- fechaAlta: LocalDate, no nulo
- nota: Double, puede ser null, rango 0–10 si no es nulo
*/

import Ejercicio2.Cliente;
import jakarta.persistence.*;
import jakarta.validation.constraints.AssertTrue;

import java.time.LocalDate;

@Entity
@Table(name="matricula")
public class Matricula {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name="alumno_id")
    private Alumno alumno;

    @ManyToOne
    @JoinColumn(name="curso_id")
    private Curso curso;

    @Column(nullable=false)
    private LocalDate fecha;

    private Double nota;
    @AssertTrue(message = "La nota ha de estar entre 0 y 10")
    public boolean isNotaValida(){
        return nota == null || (nota >= 0.0 && nota <= 10.0);
    }

    public Matricula() {}
    public Matricula(Alumno alumno, Curso curso, LocalDate fecha) {
        this.alumno = alumno;
        this.curso = curso;
        this.fecha = fecha;
    }
    public Matricula(Alumno alumno, Curso curso, LocalDate fecha, Double nota) {
        this.alumno = alumno;
        this.curso = curso;
        this.fecha = fecha;
        this.nota = nota;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }


}
