package modelo;


public class EquipoProfesional extends Equipo {

    private int pg; // partidos ganados
    private int pe; // partidos empatados
    private int pp; // partidos perdidos

    /** Sobrecarga de constructor 1*/
    public EquipoProfesional(String nombre, String ciudad, int pg, int pe, int pp) {
        super(nombre, ciudad); 
        this.pg = pg;
        this.pe = pe;
        this.pp = pp;
    }

    /** Sobrecarga de constructor 2*/
    public EquipoProfesional(String nombre, String ciudad) {
        super(nombre, ciudad);
        this.pg = 0;
        this.pe = 0;
        this.pp = 0;
    }

    // ---- Getters y Setters ----
    public int getPg() { 
        return pg; 
    }
    public void setPg(int pg) { 
        this.pg = pg; 
    }

    public int getPe() { 
        return pe; 
    }
    public void setPe(int pe) { 
        this.pe = pe; 
    }

    public int getPp() { 
        return pp; 
    }
    public void setPp(int pp) { 
        this.pp = pp; 
    }

    /** Partidos jugados = pg + pe + pp */
    public int getPJ() {
        return pg + pe + pp;
    }

    /**
     * Polimorfismo: implementacion concreta del calculo de puntos.
     */
    @Override
    public int getPuntos() {
        return (pg * 3) + pe;
    }

    /**
     * Polimorfismo: implementacion concreta de getInfo.
     */
    @Override
    public String getInfo() {
        return String.format(
            "%-22s | %-15s | %4d | %4d | %4d | %4d | %5d",
            super.getNombre(), super.getCiudad(), getPJ(), pg, pe, pp, getPuntos()
        );
    }
}
