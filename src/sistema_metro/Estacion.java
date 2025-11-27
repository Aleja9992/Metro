package sistema_metro;

import java.util.*;
import java.util.stream.*;

class Estacion {
    private String nombre;
    private String sistema;
    private String linea;
    private List<Estacion> conexiones;

    public Estacion(String nombre, String sistema, String linea) {
        this.nombre = nombre;
        this.sistema = sistema;
        this.linea = linea;
        this.conexiones = new ArrayList<>();
    }

    public void agregarConexion(Estacion estacion) {
        if (!conexiones.contains(estacion)) {
            conexiones.add(estacion);
            estacion.conexiones.add(this);
        }
    }

    public String getNombre() { return nombre; }
    public String getSistema() { return sistema; }
    public String getLinea() { return linea; }
    public List<Estacion> getConexiones() { return conexiones; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Estacion estacion = (Estacion) o;
        return nombre.equals(estacion.nombre) && 
               sistema.equals(estacion.sistema) && 
               linea.equals(estacion.linea);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, sistema, linea);
    }

    public String toStringSimple() {
        return nombre + " (" + sistema + " - Línea " + linea + ")";
    }
}