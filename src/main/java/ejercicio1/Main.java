package ejercicio1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("tienda_db");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();


        try {
            // Guarde tres productos en la base de datos:
            et.begin();
            Producto producto1 = new Producto("Producto1", new BigDecimal("280.80"), 500);
            Producto producto2 = new Producto("Producto2", new BigDecimal("450.80"), 100);
            Producto producto3 = new Producto("Producto3", new BigDecimal("80.50"), 300);

            em.persist(producto1);
            em.persist(producto2);
            em.persist(producto3);

            System.out.println("Ingresados 3 productos");
            et.commit();
            System.out.println("Commit hecho");

            //Liste todos los productos almacenados.

            List<Producto> listaProductos = em
                    .createQuery("SELECT p FROM Producto p", Producto.class)
                    .getResultList();
            for (Producto producto : listaProductos) {
                System.out.println("Id: " + producto.getId()
                        + ", Nombre: " + producto.getNombre()
                        + ", Precio: " + producto.getPrecio()
                        + ", Stock: " + producto.getStock());
            }

            // Actualice el precio de un producto.
            et.begin();
            Producto p = em.find(Producto.class, 2);
            System.out.println("Cambiamos el precio del producto con id 2.");
            p.setPrecio(new BigDecimal("420.00"));
            em.merge(p);
            System.out.println("Precio cambiado");

            et.commit();

            /* //Tenemos esta otra alternativa
             * et.begin();
             * producto2.setPrecio(new BigDecimal("420.00"));
             * et.commit();
             */

            // Elimine un producto.
            et.begin();
            Producto p2 = em.find(Producto.class, 1);
            System.out.println("Se eliminará el producto con id 1");
            em.remove(p2);
            et.commit();
            /*
             * et.begin();
             * em.remove(producto1);
             * et.commit();
             */

        } catch (Exception e) {
            if (et.isActive()) {
                et.rollback();
            }
            throw e;
        } finally {
            em.close();
            emf.close();
        }
    }
}
