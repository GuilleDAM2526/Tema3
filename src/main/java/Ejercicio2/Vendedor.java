package Ejercicio2;
/* Vendedor (subclase de Empleado)
 *  campo extra zona (String, máx 120).
 *  Tablas: vendedor (JOINED con empleado)
 */

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendedor")
public class Vendedor extends Empleado{

    @Column(length = 120)
    private String zona;

    public Vendedor() {}
    public Vendedor(String nombre,double salario, Departamento departamento, String zona) {
        super(nombre, salario, departamento);
        this.zona = zona;
    }

    public Vendedor(String nombre, Departamento departamento) {
        super(nombre, departamento);
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }
}
