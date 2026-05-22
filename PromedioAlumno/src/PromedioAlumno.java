public class PromedioAlumno {

    // Atributo String para almacenar nombre alumno y atributo array double para calificaciones
    String nombre;
    double[] calificaciones = new double[5];

    // Constructor
    public PromedioAlumno(String nombre, double[] calificaciones)
    {
        this.nombre = nombre;
        this.calificaciones = calificaciones;
    }

    // Metodo que calcula el promedio de calificaciones
    public double calcularPromedio(double[] calificaciones)
    {

        double suma = 0;

        for (int i = 0; i < calificaciones.length; i++)
        {
            suma = suma + calificaciones[i];
        }

        return suma / calificaciones.length;
    }

    // Metodo que calcula la calificacion final
    public char CalificacionFinal(double promedio)
    {

        if (promedio <= 50)
        {
            return 'F';
        } else if (promedio <= 60)

        {
            return 'E';
        } else if (promedio <= 70)

        {
            return 'D';
        } else if (promedio <= 80)

        {
            return 'C';
        } else if (promedio <= 90)

        {
            return 'B';
        } else

        {
            return 'A';
        }
    }

    // Metodo para imprimir resultados
    public void imprimirResultados(String nombre, double promedio, char calificacion)
    {

        System.out.println("Nombre del estudiante: " + nombre);

        for (int i = 0; i < calificaciones.length; i++)
        {
            System.out.println("Calificación " + (i + 1) + ": " + calificaciones[i]);
        }

        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación: " + calificacion);
    }

    // Metodo principal
    public static void main(String[] args)
    {

        // Datos del alumno
        String nombreAlumno = "Zuri Morales";

        double[] notas = {93, 81, 83, 90, 70};

        // Crear objeto
        PromedioAlumno alumno = new PromedioAlumno(nombreAlumno, notas);

        // Calcular promedio
        double promedio = alumno.calcularPromedio(notas);

        // Obtener calificación
        char calificacion = alumno.CalificacionFinal(promedio);

        // Imprimir resultados
        alumno.imprimirResultados(nombreAlumno, promedio, calificacion);
    }
}