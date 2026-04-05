package modelo;

public abstract class Equipo {

    protected String nombre;
    protected String ciudad;

    public Equipo(String nombre, String ciudad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    /**
     * Metodo abstracto — polimorfismo: cada subclase calcula sus puntos.
     */
    public abstract int getPuntos();

    /**
     * Metodo abstracto — polimorfismo: cada subclase formatea su informacion.
     */
    public abstract String getInfo();

    @Override
    public String toString() {
        return getInfo();
    }
}
