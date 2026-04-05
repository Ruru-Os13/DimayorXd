package vista;

import modelo.Equipo;
import java.util.List;

/**
 * Vista — imprime toda la informacion al usuario.
 * MVC: solo presenta datos, no ejecuta logica de negocio.
 */
public class Vista {

    private static final String LINEA      = "=".repeat(80);
    private static final String LINEA_THIN = "-".repeat(80);

    public void mostrarEncabezado(String titulo) {
        System.out.println("\n" + LINEA);
        System.out.printf("  %s%n", titulo);
        System.out.println(LINEA);
    }

    /** Requerimiento 1: listado completo de equipos */
    public void mostrarListado(List<Equipo> equipos) {
        mostrarEncabezado("LISTADO DE EQUIPOS - DIMAYOR");
        System.out.printf("  %-22s | %-15s | %4s | %4s | %4s | %4s | %5s%n",
                "Equipo", "Ciudad", "PJ", "PG", "PE", "PP", "Pts");
        System.out.println(LINEA_THIN);
        for (Equipo e : equipos) {
            System.out.println("  " + e.getInfo());
        }
        System.out.println(LINEA);
    }

    /** Requerimiento 2: mayor puntaje */
    public void mostrarMayorPuntaje(int mayorPuntaje) {
        System.out.println("\n  Mayor puntaje alcanzado: " + mayorPuntaje + " puntos");
    }

    /** Requerimiento 3: resultado de busqueda */
    public void mostrarEquipo(Equipo equipo) {
        System.out.println(LINEA_THIN);
        if (equipo != null) {
            System.out.println("  " + equipo.getInfo());
        } else {
            System.out.println("  Equipo no encontrado.");
        }
        System.out.println(LINEA_THIN);
    }

    /** Requerimiento 4: cuales y cuantos equipos tienen el mayor puntaje */
    public void mostrarEquiposConMayorPuntaje(List<Equipo> equipos, int mayorPuntaje) {
        System.out.println(LINEA_THIN);
        System.out.println("  Equipos con mayor puntaje (" + mayorPuntaje
                + " pts) - Total: " + equipos.size());
        System.out.println(LINEA_THIN);
        for (Equipo e : equipos) {
            System.out.println("  >> " + e.getNombre() + " (" + e.getCiudad() + ")");
        }
        System.out.println(LINEA_THIN);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println("  " + mensaje);
    }
}
