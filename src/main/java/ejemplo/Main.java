package ejemplo;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.Scanner;

/*  CREATE TABLE IF NOT EXISTS pedido( 
        id INT NOT NULL AUTO_INCREMENT, 
        nombre VARCHAR (100) NOT NULL, 
        cantidad INT NOT NULL, 
        descripcion VARCHAR (300), 
        lote INT, 
        PRIMARY KEY (id) 
    ); 
*/

public class Main {
    /**
     * Inicializa Hibernate a través de la unidad de persistencia y permite
     * guardar y consultar pedidos usando el EntityManager.
     */
    public static void main(String[] args) throws Exception {
        // La fábrica se configura con la unidad definida en persistence.xml.
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("guille");
        // El EntityManager realiza las operaciones de persistencia y consulta.
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);
        // Las operaciones de escritura se agrupan en una transacción.
        et.begin();
        int opcion;
        do {

            System.out.println("Menú de la aplicación: ");
            System.out.println("1.- Añadir pedido");
            System.out.println("2.- Añadir pedido completo");
            System.out.println("3.- Mostrar todos los pedidos");
            System.out.println("4.- Añadir Departamento");
            System.out.println("5.- Añadir Empleado");
            System.out.println("0.- Salir");

            System.out.println("Elija una opcion: ");
            opcion = Integer.parseInt(sc.nextLine());
            switch (opcion) {
                case 1: {
                    System.out.println("Introduzca el nombre del pedido: ");
                    String nombre = sc.nextLine();
                    System.out.println("Introduzca la cantidad pedida: ");
                    String cantidadString = sc.nextLine();
                    int cantidad = Integer.parseInt(cantidadString);
                    Pedido pedido = new Pedido(nombre, cantidad);
                    // persist() incorpora la nueva entidad al contexto de Hibernate.
                    em.persist(pedido);
                    System.out.println("Pedido introducido");
                    // commit() confirma la transacción y guarda los cambios.
                    et.commit();
                    System.out.println("Pedido guardado");
                    break;
                }
                case 2: {
                    System.out.println("Introduzca el nombre del pedido: ");
                    String nombre = sc.nextLine();

                    System.out.println("Introduzca la cantidad pedida: ");
                    int cantidad = Integer.parseInt(sc.nextLine());
                    System.out.println("Introduzca la descripción del pedido: ");
                    String descripcion = sc.nextLine();
                    System.out.println("Introduzca el lote del pedido: ");
                    int lote = Integer.parseInt(sc.nextLine());
                    Pedido pedido = new Pedido(nombre, cantidad, descripcion, lote);
                    // Hibernate convierte la entidad Pedido en una fila de la tabla.
                    em.persist(pedido);
                    System.out.println("Pedido introducido");
                    et.commit();
                    System.out.println("Pedido guardado");
                    break;
                }
                case 3: {
                    // JPQL consulta entidades (Pedido), no directamente nombres de tablas.
                    List<Pedido> pedidosList = em
                            .createQuery("SELECT p FROM Pedido p", Pedido.class)
                            .getResultList();
                    for (Pedido pedido : pedidosList) {
                        System.out.println(
                                "Id: " + pedido.getId()
                                        + ", Nombre: " + pedido.getNombre()
                                        + ", Cantidad: " + pedido.getCantidad()
                                        + ", Descripción: " + pedido.getDescripcion()
                                        + ", Lote: " + pedido.getLote());
                    }
                    break;
                }
                case 4: {

                }
                case 5: {
                    System.out.println("Introduzca el nombre del empleado: ");
                    String nombre = sc.nextLine();
                    System.out.println("Introduzca el salario del empleado: ");
                    String salarioString = sc.nextLine();
                    Decimal salario = Integer.parseDecimal(salarioString);
                    System.out.println("Introduzca el departamento del empleado: ");
                    int departamento = Integer.parseInt(sc.nextLine());
                    Empleado empleado = new Empleado(nombre, salario, departamento);
                    // persist() incorpora la nueva entidad al contexto de Hibernate.
                    em.persist(empleado);
                    System.out.println("Pedido introducido");
                    // commit() confirma la transacción y guarda los cambios.
                    et.commit();
                    System.out.println("Pedido guardado");
                    break;
                }
                case 0:
                    System.out.println("saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida");

            }
        } while (opcion != 0);
        // Se cierran los recursos de JPA y la entrada de consola al terminar.
        em.close();
        emf.close();
        sc.close();
    }
}

/*public static void main(String[] args) throws Exception {
    // La fábrica se configura con la unidad definida en persistence.xml.
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("guille");
    // El EntityManager realiza las operaciones de persistencia y consulta.
    EntityManager em = emf.createEntityManager();
    EntityTransaction et = em.getTransaction();
    Scanner sc = new Scanner(System.in);
    // Las operaciones de escritura se agrupan en una transacción.
    et.begin();

    Departamento d = new Departamento("Informatica");
    em.persist(d);
    Empleado e = new Empleado("Guillermo", new BigDecimal("2026"), d);
    em.persist(e);
    et.commit();
    em.close();
    emf.close();


}
}
