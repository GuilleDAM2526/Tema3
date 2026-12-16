package SistemaMatriculas;

public class App {
    public static void main(String[] args) {
    /*Alumnos:
    - Ana López – ana.lopez@example.com
    - Carlos Pérez – carlos.perez@example.com
    - María Sánchez – maria.sanchez@example.com
    Cursos:
    - Programación Java – 6 créditos
    - Bases de Datos – 4 créditos
    - Desarrollo Web – 5 créditos
    Matrículas:
    - Ana López -> Programación Java (2024-09-01, nota 8.5)
    - Ana López -> Bases de Datos (2024-09-03, nota 7.0)
    - Carlos Pérez -> Programación Java (2024-09-02, nota 6.0)
    - Carlos Pérez -> Desarrollo Web (2024-09-05, nota 7.5)
    - María Sánchez -> Desarrollo Web (2024-09-04, nota 9.0)
    - María Sánchez -> Bases de Datos (2024-09-06, nota null)
    */
    }

    /*3. EJERCICIOS CRUD (4 OPERACIONES)*/
    public static void AltaAlumno() {
    /*
    CRUD 1 – Alta de nuevo alumno
    Crea un método que:
    Cree un nuevo alumno con los datos:
     nombre: "Luis Gómez"
     email: "luis.gomez@example.com"
    Lo persista en la base de datos.
    Muestre por consola el id que se le ha asignado
    */
    }

    public static void ConsultarCurso() {
    /*
    CRUD 2 – Consulta de un curso por su id
    Recibir un idCurso y mostrar:
    - Nombre
    - Créditos
    - Número de matrículas
    Si no existe, indicarlo en consola.
    */
    }

    public static void ActualizarEmail() {
    /*
    CRUD 3 – Actualización de email
    Recibir emailActual y emailNuevo.
    Buscar alumno por emailActual.
    Actualizar su email y mostrar antes/después del commit.
    */
    }

    public static void EliminarCurso() {
    /*
    CRUD 4 – Eliminar curso sin matrículas
    Recibir idCurso.
    Si no tiene matrículas, eliminarlo.
    Si tiene, mostrar mensaje indicando que no puede borrarse.
    */
    }

    /*
    4. EJERCICIOS JPQL (4 CONSULTAS)
    JPQL 1 – Cursos de un alumno concreto
    Obtener los cursos y notas del alumno con email "ana.lopez@example.com".

    JPQL 2 – Nota media de cada alumno
    Mostrar: nombre + nota media (solo matrículas con nota no nula).
    Ejemplo esperado:
    - Ana López → 7.75
    - Carlos Pérez → 6.75
    - María Sánchez → 9.0

    JPQL 3 – Número de alumnos por curso
    Mostrar:
    - Programación Java → 2 alumnos
    - Bases de Datos → 2 alumnos
    - Desarrollo Web → 2 alumnos

    JPQL 4 – Alumnos con matrículas sin nota
    Mostrar solo alumnos con al menos una matrícula con nota null.
    Resultado esperado:
    - María Sánchez – Bases de Datos
    */
}
