

package sistema_metro;



// Clase que representa una ruta con instrucciones

import java.util.ArrayList;
import java.util.List;


class Ruta {
    private List<Estacion> estaciones;
    private List<String> instrucciones;

    public Ruta() {
        this.estaciones = new ArrayList<>();
        this.instrucciones = new ArrayList<>();
    }

    // Versión para cuando no hay instrucción
    public void agregarEstacion(Estacion estacion) {
        this.estaciones.add(estacion);
        this.instrucciones.add(null); // Sin instrucción
    }

    // Versión para cuando hay instrucción
    public void agregarEstacion(Estacion estacion, String instruccion) {
        this.estaciones.add(estacion);
        this.instrucciones.add(instruccion);
    }


    public void imprimirRuta() {
        if (estaciones.isEmpty()) {
            System.out.println("No se encontró una ruta válida.");
            return;
        }

        System.out.println("\n--- Ruta desde " + estaciones.get(0).toStringSimple() + 
                         " hasta " + estaciones.get(estaciones.size()-1).toStringSimple() + " ---");

        for (int i = 0; i < estaciones.size(); i++) {
            Estacion actual = estaciones.get(i);
            String lineaActual = " (Línea " + actual.getLinea() + ")";

            // Mostrar la estación actual
            System.out.print(actual.getNombre() + lineaActual);

            // Mostrar transferencia si existe
            if (i < instrucciones.size() && instrucciones.get(i) != null) {
                // Extraemos la línea destino de la instrucción
                String[] partes = instrucciones.get(i).split(" a ");
                String lineaDestino = partes[1].replace(" Línea ", "");
                System.out.print(" ----------> Transferencia Línea " + lineaDestino);
            }

            System.out.println(); // Salto de línea después de cada estación
        }

        System.out.println("--- Fin de la ruta ---\n");
    }
}