package Ejercicio2;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.time.LocalDate;
import java.util.HashSet;


public class App {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("guille");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        try{
            /*
            1. CREATE
                o Inserta al menos:
                     3 Producto (ej. teclado, ratón, monitor).
                     1 Cliente (con email único).
                     1 Pedido para ese cliente.
                     Añade al pedido 2 productos usando tus métodos helper.
                     1 Departamento (“Ventas”).
                     1 Gerente y 1 Vendedor asignados a “Ventas”.
                     1 Proyecto (“Lanzamiento Q4”) y asigna ambos empleados al proyecto.
            */
            et.begin();
            Producto p1 = new Producto("teclado");
            Producto p2 = new Producto("Ratón");
            Producto p3 = new Producto("Monitor");
            em.persist(p1);
            em.persist(p2);
            em.persist(p3);

            Cliente c1 = new Cliente("Juán", "correode@elju.an", LocalDate.now());
            em.persist(c1);

            Pedido ped1 = new Pedido(LocalDate.now(), 50.0, c1, new HashSet<>());
            ped1.addProducto(p1);
            ped1.addProducto(p2);
            c1.addPedido(ped1);
            em.persist(ped1);

            Departamento dep1 = new Departamento("Ventas");
            em.persist(dep1);

            Gerente ger = new Gerente("Gers", "Ventas");
            Vendedor ven = new Vendedor("Vendehumos", dep1);

            dep1.addEmpleado(ger);
            dep1.addEmpleado(ven);
            em.persist(ger);
            em.persist(ven);

            Proyecto lanzamientoq = new Proyecto("Lanzamiento Q4");
            lanzamientoq.addEmpleado(ger);
            lanzamientoq.addEmpleado(ven);
            em.persist(lanzamientoq);



            /*
                2. READ (SELECT)
                    o Lista todos los productos ordenados por id.
                    o Lista todos los pedidos de un cliente concreto (por id o email).
                    o Muestra un pedido con sus productos (evita N+1 con JOIN FETCH en una
                    consulta JPQL).
                    o Lista empleados de un departamento.
                    o Lista proyectos con sus empleados.
            */

            String spql1 = """
                    Select p from Producto p
                    Order by p.id
                    """;
            String spql2 = """
                    Select p
                    FROM Pedidos p
                    Where p.cliente.id = :clienteId
                    """;
            String spql3 = """
                    Select DISTINCT p
                    FROM Pedido p
                    LEFT JOIN FETCH p.productos
                    WHERE p.id = :pedidoId
                    """;
            String spql4 = """
                    Select e
                    FROM empleados e
                    WHERE e.departamento.id = :departamentoId
                    """;
            String spql5 = """
                    Select DISTINCT p
                    FROM proyectos p
                    LEFT JOIN FETCH p.empleados
                    """;


            et.commit();
        } catch (Exception e) {
            if (et.isActive()) {et.rollback();}
            throw new RuntimeException(e);
        }finally {
            em.close();
            emf.close();
        }
    }
}
