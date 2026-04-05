import controlador.Controlador;
import modelo.EquipoProfesional;

/**
 * Clase principal - punto de entrada del sistema DIMAYOR.
 * Las instancias se nombran con el prefijo obj.
 */
public class Main {

    public static void main(String[] args) {

        Controlador objControlador = new Controlador();

        EquipoProfesional objEquipo1    = new EquipoProfesional("America de Cali",   "Cali",          10, 4, 3);
        EquipoProfesional objEquipo2    = new EquipoProfesional("Millonarios",        "Bogota",        10, 3, 4);
        EquipoProfesional objEquipo3    = new EquipoProfesional("Atletico Nacional",  "Medellin",       8, 5, 4);
        EquipoProfesional objEquipo4    = new EquipoProfesional("Junior",             "Barranquilla",   7, 4, 6);
        EquipoProfesional objEquipo5    = new EquipoProfesional("Deportivo Cali",     "Cali",          10, 3, 4);
        EquipoProfesional objEquipo6    = new EquipoProfesional("Deportes Tolima",    "Ibague",         9, 2, 6);
        EquipoProfesional objEquipo7    = new EquipoProfesional("Santa Fe",           "Bogota",         7, 5, 5);
        EquipoProfesional objEquipo8    = new EquipoProfesional("Deportivo Pereira",  "Pereira",        6, 4, 7);

        EquipoProfesional objEquipoNuevo = new EquipoProfesional("Llaneros FC", "Villavicencio");

        objControlador.agregarEquipo(objEquipo1);
        objControlador.agregarEquipo(objEquipo2);
        objControlador.agregarEquipo(objEquipo3);
        objControlador.agregarEquipo(objEquipo4);
        objControlador.agregarEquipo(objEquipo5);
        objControlador.agregarEquipo(objEquipo6);
        objControlador.agregarEquipo(objEquipo7);
        objControlador.agregarEquipo(objEquipo8);
        objControlador.agregarEquipo(objEquipoNuevo);

        objControlador.mostrarListado();

        objControlador.mostrarMayorPuntaje();

        objControlador.mostrarEquiposConMayorPuntaje();
        
        objControlador.buscarYMostrar();
        
        
       
    }
}
