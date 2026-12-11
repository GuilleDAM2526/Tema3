package Ejercicio2;
/*
 * Gerente (subclase de Empleado)
 * Gerente: campo extra departamentoAsignado (String, máx 120).
 *   Tablas: gerente (JOINED con empleado)
 */

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "gerente")
public class Gerente extends Empleado {

    @Column(length = 120)
    private String departamentoAsignado;

    public Gerente() {}

    public Gerente(
            String nombre,
            double salario,
            String departamentoAsignado
    ) {
        super(nombre, salario);
        this.departamentoAsignado = departamentoAsignado;
    }
    public Gerente(
            String nombre,
            String departamentoAsignado
    ){
        super(nombre);
        this.departamentoAsignado = departamentoAsignado;
    }

    public String getDepartamentoAsignado() {
        return departamentoAsignado;
    }

    public void setDepartamentoAsignado(String departamentoAsignado) {
        this.departamentoAsignado = departamentoAsignado;
    }
}
