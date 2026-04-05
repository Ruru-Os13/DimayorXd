package controlador;

import modelo.Equipo;
import modelo.EquipoProfesional;
import vista.Vista;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Controlador {

    private List<Equipo> equipos;
    private Vista vista;
    private Scanner sc = new Scanner(System.in);

    public Controlador() {
        this.equipos = new ArrayList<>();
        this.vista = new Vista();
    }

    public void agregarEquipo(EquipoProfesional equipo) {
        equipos.add(equipo);
    }

    public List<Equipo> getEquipos() {
        return equipos;
    }

    public void mostrarListado() {
        vista.mostrarListado(equipos);
    }

    public int getMayorPuntaje() {
        int mayor = 0;
        for (Equipo e : equipos) {
            if (e.getPuntos() > mayor) {
                mayor = e.getPuntos();
            }
        }
        return mayor;
    }

    public void mostrarMayorPuntaje() {
        vista.mostrarMayorPuntaje(getMayorPuntaje());
    }


    public Equipo buscar(String nombre) {
        for (Equipo e : equipos) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                return e;
            }
        }
        return null;
    }

    public Equipo buscar(int posicion) {
        if (posicion >= 0 && posicion < equipos.size()) {
            return equipos.get(posicion);
        }
        return null;
    }

    public void buscarYMostrar(String nombre) {
        vista.mostrarEncabezado("BUSQUEDA POR NOMBRE: \"" + nombre + "\"");
        vista.mostrarEquipo(buscar(nombre));
    }

    public void buscarYMostrar(int posicion) {
        vista.mostrarEncabezado("BUSQUEDA POR POSICION: " + posicion);
        vista.mostrarEquipo(buscar(posicion));
    }
    
    public void buscarYMostrar(){
        vista.mostrarEncabezado("BUSQUEDA POR NOMBRE O POSICION (NUMERO):\n1.NOMBRE\n2.POSICION\n");
        int seleccion = sc.nextInt();
        sc.nextLine();
        
        if(seleccion ==1){
            vista.mostrarEncabezado("INGRESAR NOMBRE");
            String nombre = sc.nextLine();
            buscarYMostrar(nombre);
        }else if (seleccion == 2){
            vista.mostrarEncabezado("INGRESAR POSICION");
            int posicion = sc.nextInt();
            buscarYMostrar(posicion);
        }
        
        
        
    }

    public List<Equipo> getEquiposConMayorPuntaje() {
        int mayor = getMayorPuntaje();
        List<Equipo> resultado = new ArrayList<>();
        for (Equipo e : equipos) {
            if (e.getPuntos() == mayor) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    public void mostrarEquiposConMayorPuntaje() {
        vista.mostrarEncabezado("EQUIPOS CON MAYOR PUNTAJE");
        vista.mostrarEquiposConMayorPuntaje(getEquiposConMayorPuntaje(), getMayorPuntaje());
    }
}
