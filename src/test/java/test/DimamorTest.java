package test;

import controlador.Controlador;
import modelo.Equipo;
import modelo.EquipoProfesional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;


class DimamorTest {

    private Controlador controlador;


    @BeforeEach
    void setUp() {
        controlador = new Controlador();
        controlador.agregarEquipo(new EquipoProfesional("America de Cali",  "Cali",         10, 4, 3));
        controlador.agregarEquipo(new EquipoProfesional("Millonarios",       "Bogota",       10, 3, 4));
        controlador.agregarEquipo(new EquipoProfesional("Atletico Nacional", "Medellin",      8, 5, 4));
        controlador.agregarEquipo(new EquipoProfesional("Junior",            "Barranquilla",  7, 4, 6));
        controlador.agregarEquipo(new EquipoProfesional("Deportivo Cali",    "Cali",         10, 3, 4));
    }

    // ----------------------------------------------------------------
    // Modelo: calculo de puntos y partidos
    // ----------------------------------------------------------------

    @Test
    void testCalculoPuntos() {
        EquipoProfesional e = new EquipoProfesional("Test", "Ciudad", 5, 3, 2);
        assertEquals(18, e.getPuntos(), "5 victorias y 3 empates deben dar 18 puntos");
    }

    @Test
    void testPartidosJugados() {
        EquipoProfesional e = new EquipoProfesional("Test", "Ciudad", 5, 3, 2);
        assertEquals(10, e.getPJ(), "PJ debe ser pg + pe + pp");
    }

    @Test
    void testPuntosConSoloPerdidos() {
        EquipoProfesional e = new EquipoProfesional("Test", "Ciudad", 0, 0, 10);
        assertEquals(0, e.getPuntos(), "Solo derrotas deben dar 0 puntos");
    }

    // ----------------------------------------------------------------
    // Sobrecarga de constructor
    // ----------------------------------------------------------------

    @Test
    void testConstructorSobrecargado() {
        EquipoProfesional e = new EquipoProfesional("Nuevo FC", "Manizales");
        assertEquals(0, e.getPJ(),     "Constructor sin estadisticas debe iniciar PJ en 0");
        assertEquals(0, e.getPuntos(), "Constructor sin estadisticas debe iniciar puntos en 0");
    }

    // ----------------------------------------------------------------
    // Requerimiento 2: mayor puntaje
    // ----------------------------------------------------------------

    @Test
    void testMayorPuntaje() {
        assertEquals(34, controlador.getMayorPuntaje(),
                "America de Cali tiene el mayor puntaje: 34");
    }

    // ----------------------------------------------------------------
    // Requerimiento 3: buscar — SOBRECARGA
    // ----------------------------------------------------------------

    @Test
    void testBuscarPorNombre() {
        Equipo e = controlador.buscar("Millonarios");
        assertNotNull(e, "Millonarios debe ser encontrado");
        assertEquals("Millonarios", e.getNombre());
        assertEquals(33, e.getPuntos());
    }

    @Test
    void testBuscarPorNombreInsensible() {
        // buscar() debe ignorar mayusculas/minusculas
        Equipo e = controlador.buscar("MILLONARIOS");
        assertNotNull(e, "La busqueda debe ser case-insensitive");
    }

    @Test
    void testBuscarPorPosicion() {
        Equipo e = controlador.buscar(0);
        assertNotNull(e, "Posicion 0 debe devolver un equipo");
        assertEquals("America de Cali", e.getNombre());
    }

    @Test
    void testBuscarPosicionInvalida() {
        Equipo e = controlador.buscar(999);
        assertNull(e, "Posicion fuera de rango debe devolver null");
    }

    @Test
    void testBuscarNombreInexistente() {
        Equipo e = controlador.buscar("Equipo Fantasma FC");
        assertNull(e, "Equipo no registrado debe devolver null");
    }

    // ----------------------------------------------------------------
    // Requerimiento 4: equipos con mayor puntaje
    // ----------------------------------------------------------------

    @Test
    void testEquiposConMayorPuntaje_unSoloLider() {
        List<Equipo> top = controlador.getEquiposConMayorPuntaje();
        assertEquals(1, top.size(), "Solo America de Cali lidera con 34 pts");
        assertEquals("America de Cali", top.get(0).getNombre());
    }

    @Test
    void testEquiposConMayorPuntaje_empate() {
        // Agregar un segundo equipo con 34 puntos
        controlador.agregarEquipo(new EquipoProfesional("Deportes Tolima", "Ibague", 10, 4, 3));
        List<Equipo> top = controlador.getEquiposConMayorPuntaje();
        assertEquals(2, top.size(), "Dos equipos deben compartir el primer lugar");
    }

    @Test
    void testTotalEquiposEnLista() {
        assertEquals(5, controlador.getEquipos().size(),
                "Deben existir 5 equipos registrados");
    }

    // ----------------------------------------------------------------
    // Polimorfismo: getInfo() no debe ser nulo ni vacio
    // ----------------------------------------------------------------

    @Test
    void testPolimorfismoGetInfo() {
        EquipoProfesional e = new EquipoProfesional("Nacional", "Medellin", 8, 2, 3);
        String info = e.getInfo();
        assertNotNull(info, "getInfo() no debe devolver null");
        assertFalse(info.isEmpty(), "getInfo() no debe devolver cadena vacia");
        assertTrue(info.contains("Nacional"), "getInfo() debe incluir el nombre del equipo");
    }
}
