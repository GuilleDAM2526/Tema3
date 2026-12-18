package SistemaMatriculas;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("guille");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Scanner sc = new Scanner(System.in);
        try {
            /*
            Alumnos:
            - Ana López – ana.lopez@example.com
            - Carlos Pérez – carlos.perez@example.com
            - María Sánchez – maria.sanchez@example.com
            */
            et.begin();
            Alumno a1 = new Alumno("Ana Lopez", "ana.lopez@example.com");
            Alumno a2 = new Alumno("Carlos Pérez", "carlos.perez@example.com");
            Alumno a3 = new Alumno("María Sánchez", "maria.sanchez@example.com");
            em.persist(a1);
            em.persist(a2);
            em.persist(a3);
            em.getTransaction().commit();

            /*
            Cursos:
            - Programación Java – 6 créditos
            - Bases de Datos – 4 créditos
            - Desarrollo Web – 5 créditos
            */
            et.begin();
            Curso c1 = new Curso("Programación java", 6);
            Curso c2 = new Curso("Bases de Datos", 4);
            Curso c3 = new Curso("Desarrollo Web", 5);
            em.persist(c1);
            em.persist(c2);
            em.persist(c3);
            em.getTransaction().commit();

            /*
            Matrículas:
            - Ana López -> Programación Java (2024-09-01, nota 8.5)
            - Ana López -> Bases de Datos (2024-09-03, nota 7.0)
            - Carlos Pérez -> Programación Java (2024-09-02, nota 6.0)
            - Carlos Pérez -> Desarrollo Web (2024-09-05, nota 7.5)
            - María Sánchez -> Desarrollo Web (2024-09-04, nota 9.0)
            - María Sánchez -> Bases de Datos (2024-09-06, nota null)
            */
            et.begin();
            Matricula m1 = new Matricula(a1, c1, LocalDate.of(2024, 9, 1), 8.5);
            Matricula m2 = new Matricula(a1, c2, LocalDate.of(2024, 9, 3), 7.0);
            Matricula m3 = new Matricula(a2, c1, LocalDate.of(2024, 9, 2), 6.0);
            Matricula m4 = new Matricula(a2, c3, LocalDate.of(2024, 9, 5), 7.5);
            Matricula m5 = new Matricula(a3, c3, LocalDate.of(2024, 9, 4), 9.0);
            Matricula m6 = new Matricula(a3, c2, LocalDate.of(2024, 9, 6), null);
            em.persist(m1);
            em.persist(m2);
            em.persist(m3);
            em.persist(m4);
            em.persist(m5);
            em.persist(m6);
            em.getTransaction().commit();

            //CRUD 1
            AltaAlumno(em, "Luis Gómez", "luis.gomez@example.com");


            String opcion;
            System.out.println("Menú:\n1.Consultar curso\n2.Actualizar e-mail\n3.Eliminar curso\n0.Salir");
            System.out.println("Elija una opción: ");
            do {
                opcion = sc.nextLine();
                switch (opcion) {
                    case "1": {
                        //CRUD 2
                        System.out.println("Ingresa el id del curso: ");
                        int idCurso = Integer.parseInt(sc.nextLine());
                        ConsultarCurso(em, idCurso);
                        break;
                    }
                    case "2": {
                        //CRUD 3
                        System.out.println("Ingresa el email antiguo: ");
                        String emailAntiguo = sc.nextLine();
                        System.out.println("Ingresa el email nuevo: ");
                        String emailNuevo = sc.nextLine();
                        ActualizarEmail(em, emailAntiguo, emailNuevo);
                        break;
                    }
                    case "3": {
                        //CRUD 4
                        System.out.println("Ingresa el id del curso que desea eliminar: ");
                        int idCursoE = Integer.parseInt(sc.nextLine());
                        EliminarCurso(em, idCursoE);
                        break;
                    }
                    case "0": {
                        System.out.println("Saliendo del menú");
                        break;
                    }
                    default: {
                        System.out.println("Opción no permitida");
                        break;
                    }
                }

            } while (!opcion.equals("0"));
            //4. EJERCICIOS JPQL (4 CONSULTAS)
            /*
            JPQL 1 – Cursos de un alumno concreto
            Obtener los cursos y notas del alumno con email "ana.lopez@example.com".
            */

            String jpql1 = """ 
                    SELECT m.curso.nombre, m.nota
                    FROM Matricula m
                    WHERE m.alumno.email = :email
                    """;
            TypedQuery<Object[]> query = em.createQuery(jpql1, Object[].class);

            query.setParameter("email", "ana.lopez@example.com");

            List<Object[]> resultados = query.getResultList();

            for (Object[] fila : resultados) {
                System.out.println("Curso: " + fila[0]);
                System.out.println("Nota: " + fila[1]);
            }
            /*
            JPQL 2 – Nota media de cada alumno
            Mostrar: nombre + nota media (solo matrículas con nota no nula).
            Ejemplo esperado:
            - Ana López → 7.75
            - Carlos Pérez → 6.75
            - María Sánchez → 9.0
            */
            String jpql2 = """
                    SELECT a.nombre, AVG(m.nota)
                    FROM Alumno a
                    JOIN a.matriculas m
                    WHERE m.nota IS NOT NULL
                    GROUP BY a.id, a.nombre
                    """;
            EjecutarJPQL(em, jpql2, "Alumno", "Nota media");

            /*
            JPQL 3 – Número de alumnos por curso
            Mostrar:
            - Programación Java → 2 alumnos
            - Bases de Datos → 2 alumnos
            - Desarrollo Web → 2 alumnos
            */
            String jpql3 = """ 
                    SELECT c.nombre, COUNT(m.id)
                    FROM Curso c
                    JOIN c.matriculas m
                    GROUP BY c.id, c.nombre
                    """;
            EjecutarJPQL(em, jpql3, "Curso", "Número de matriculas");

            /*
            JPQL 4 – Alumnos con matrículas sin nota
            Mostrar solo alumnos con al menos una matrícula con nota null.
            Resultado esperado:
            - María Sánchez – Bases de Datos
            */
            String jpql4 = """ 
                    SELECT a.nombre, m.curso.nombre
                    FROM Matricula m
                    JOIN m.alumno a
                    WHERE m.nota IS NULL
                    """;
            EjecutarJPQL(em, jpql4, "Alumno", "Curso");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    /*3. EJERCICIOS CRUD (4 OPERACIONES)*/

    /*
    CRUD 1 – Alta de nuevo alumno
    Crea un método que:
    Cree un nuevo alumno con los datos:
     nombre: "Luis Gómez"
     email: "luis.gomez@example.com"
    Lo persista en la base de datos.
    Muestre por consola el id que se le ha asignado
    */
    public static void AltaAlumno(EntityManager em, String nombre, String email) {
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            Alumno alumno = new Alumno(nombre, email);
            em.persist(alumno);
            et.commit();
            System.out.println("ID asignado: " + alumno.getId() + "para el alumno: " + alumno.getNombre());
        } catch (RuntimeException e) {
            if (et.isActive()) {
                et.rollback();
            }
            throw e;
        }
    }

    /*
    CRUD 2 – Consulta de un curso por su id
    Recibir un idCurso y mostrar:
    - Nombre
    - Créditos
    - Número de matrículas
    Si no existe, indicarlo en consola.
    */
    public static void ConsultarCurso(EntityManager em, int idCurso) {
        Curso curso = em.find(Curso.class, idCurso);
        if (curso == null) {
            System.out.println("No existe un curso con id " + idCurso);
            return;
        }
        System.out.println("Nombre: " + curso.getNombre());
        System.out.println("Créditos: " + curso.getCreditos());
        System.out.println("Número de matrículas: " + curso.getMatriculas().size());
    }

    /*
    CRUD 3 – Actualización de email
    Recibir emailActual y emailNuevo.
    Buscar alumno por emailActual.
    Actualizar su email y mostrar antes/después del commit.
    */
    public static void ActualizarEmail(EntityManager em, String emailActual, String emailNuevo) {
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            List<Alumno> resultados = em.createQuery(
                            "SELECT a FROM Alumno a WHERE a.email = :email",
                            Alumno.class
                    )
                    .setParameter("email", emailActual).getResultList();
            if (resultados.isEmpty()) {
                et.rollback();
                System.out.println("No existe un alumno con ese e-mail.");
                return;
            }
            Alumno alumno = resultados.get(0);
            System.out.println("E-mail antes del commit: " + alumno.getEmail());
            alumno.setEmail(emailNuevo);
            et.commit();
            System.out.println("E-mail después del commit: " + alumno.getEmail());
        } catch (RuntimeException e) {
            if (et.isActive()) {
                et.rollback();
            }
            throw e;
        }

    }

    /*
    CRUD 4 – Eliminar curso sin matrículas
    Recibir idCurso.
    Si no tiene matrículas, eliminarlo.
    Si tiene, mostrar mensaje indicando que no puede borrarse.
    */
    public static void EliminarCurso(EntityManager em, int idCurso) {
        EntityTransaction et = em.getTransaction();
        try {
            et.begin();
            Curso curso = em.find(Curso.class, idCurso);
            if (curso == null) {
                et.rollback();
                System.out.println("No existe un curso con id " + idCurso);
                return;
            }
            if (!curso.getMatriculas().isEmpty()) {
                et.rollback();
                System.out.println("No se puede eliminar: el curso tiene matrículas.");
                return;
            }
            em.remove(curso);
            et.commit();
            System.out.println("Curso eliminado correctamente.");
        } catch (RuntimeException e) {
            if (et.isActive()) {
                et.rollback();
            }
            throw e;
        }
    }

    // Método para 2 parámetros usados para los JPQL 1, 2 y 3

    public static void EjecutarJPQL(EntityManager em, String jpql, String param1, String param2) {
        TypedQuery<Object[]> query = em.createQuery(jpql, Object[].class);
        List<Object[]> resultados = query.getResultList();
        for (Object[] fila : resultados) {
            System.out.println(param1 + ": " + fila[0]);
            System.out.println(param2 + ": " + fila[1]);
        }
    }
}
