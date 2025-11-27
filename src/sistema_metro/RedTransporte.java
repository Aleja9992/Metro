
package sistema_metro;

// Clase principal que representa toda la red de transporte

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;


class RedTransporte {
    private Map<String, Estacion> estaciones;

    public RedTransporte() {
        this.estaciones = new HashMap<>();
        inicializarRedCompleta();
    }

    private void inicializarRedCompleta() {
        // Metro - Línea A
        String[] lineaA = {"Niquia", "Bello", "Madera", "Acevedo", "Tricentenario", "Caribe", "Universidad", 
                         "Hospital", "Prado", "Parque Berrio", "San Antonio", 
                         "Alpujarra", "Exposiciones", "Industriales", "Poblado", 
                         "Aguacatala", "Ayura", "Envigado", "Itagui", "Sabaneta", "La Estrella"};
        agregarLinea("Metro", "A", lineaA);

        // Metro - Línea B
        String[] lineaB = {"San Antonio", "Cisneros", "Suramericana", "Estadio", 
                          "Floresta", "Santa Lucia", "San Javier"};
        agregarLinea("Metro", "B", lineaB);

        // Tranvía - Línea T
        String[] tranvia = {"San Antonio", "San Jose", "Pabellon del Agua EPM", "Bicentenario", "Buenos Aires", 
                           "Miraflores", "Loyola", "Alejandro Echavarria", "Oriente"};
        agregarLinea("Tranvía", "T", tranvia);

        // Metrocable - Línea K
        String[] lineaK = {"Acevedo", "Andalucia", "Popular", "Santo Domingo"};
        agregarLinea("Metrocable", "K", lineaK);

        // Metrocable - Línea J
        String[] lineaJ = {"San Javier", "Juan XXIII", "Vallejuelos", "La Aurora"};
        agregarLinea("Metrocable", "J", lineaJ);

        // Metrocable - Línea L
        String[] lineaL = {"Santo Domingo", "Arvi"};
        agregarLinea("Metrocable", "L", lineaL);
        
        // Metrocable - Línea L
        String[] lineaP = {"SENA", "Doce de Octubre", "El Progreso"};
        agregarLinea("Metrocable", "P", lineaP);

        // Metrocable - Línea H
        String[] lineaH = {"Oriente", "Las Torres", "Villa Sierra"};
        agregarLinea("Metrocable", "H", lineaH);

        // Metrocable - Línea M
        String[] lineaM = {"Miraflores", "El Pinal", "Trece de Noviembre"};
        agregarLinea("Metrocable", "M", lineaM);

        // Metroplus - Línea 1
        String[] metroplus1 = {"Universidad de Medellin", "Los Alpes", "La Palma",
            "Parque de Belen", "Rosales", "Fatima", "Nutibara", "Industriales",
            "Plaza Mayor", "Cisneros", "Minorista", "Chagualo", "Ruta N U de A",
            "Hospital", "San Pedro", "Palos Verdes", "Gardel", "Manrique", 
            "Las Esmeraldas", "Berlin", "Parque de Aranjuez"};
        agregarLinea("Metroplus", "1", metroplus1);
        
        // Metroplus - Línea 2
        String[] metroplus2 = {
            "Universidad de Medellín", "Los Alpes", "La Palma", "Parque de Belén",
            "Rosales", "a", "Nutibara", "Industriales", "Barrio Colombia", 
            "Perpetuo Socorro", "Barrio Colon", "San Jose", "La Playa", "Catedral",
            "Prado", "Palos Verdes", "Gardel", "Manrique", "Las Esmeraldas",
            "Berlin", "Parque de Aranjuez"};
        agregarLinea("Metroplus", "2", metroplus2);

        // Conexiones entre sistemas
        conectarEstaciones("San Antonio", "Metro", "A", "San Antonio", "Tranvía", "T");
        conectarEstaciones("San Antonio", "Metro", "B", "San Antonio", "Tranvía", "T");
        conectarEstaciones("San Antonio", "Metro", "A", "San Antonio", "Metro", "B");
        conectarEstaciones("Acevedo", "Metro", "A", "Acevedo", "Metrocable", "K");
        conectarEstaciones("Acevedo", "Metrocable", "K", "SENA", "Metrocable", "P");
        conectarEstaciones("San Javier", "Metro", "B", "San Javier", "Metrocable", "J");
        conectarEstaciones("Oriente", "Tranvía", "T", "Oriente", "Metrocable", "H");
        conectarEstaciones("Miraflores", "Tranvía", "T", "Miraflores", "Metrocable", "M");
        conectarEstaciones("Santo Domingo", "Metrocable", "K", "Santo Domingo", "Metrocable", "L");
        conectarEstaciones("Hospital", "Metroplus", "1", "Hospital", "Metro", "A");
        conectarEstaciones("Industriales", "Metroplus", "1", "Industriales", "Metro", "A");
        conectarEstaciones("Industriales", "Metroplus", "2", "Industriales", "Metro", "A");
        conectarEstaciones("San Jose", "Metroplus", "2", "San Jose", "Tranvía", "T");
        conectarEstaciones("Hospital", "Metroplus", "1", "Hospital", "Metro", "A");
        conectarEstaciones("Cisneros", "Metroplus", "1", "Cisneros", "Metro", "B");
        conectarEstaciones("Universidad de Medellin", "Metroplus", "1", "Universidad", "Metro", "A");
        conectarEstaciones("Universidad de Medellin", "Metroplus", "2", "Universidad", "Metro", "A");
    }

    private void agregarLinea(String sistema, String linea, String[] nombresEstaciones) {
        Estacion anterior = null;
        for (String nombre : nombresEstaciones) {
            String clave = nombre + "|" + sistema + "|" + linea;
            Estacion estacion = new Estacion(nombre, sistema, linea);
            estaciones.putIfAbsent(clave, estacion);
            
            if (anterior != null) {
                estaciones.get(clave).agregarConexion(anterior);
            }
            anterior = estaciones.get(clave);
        }
    }

    private void conectarEstaciones(String nombre1, String sistema1, String linea1,
                                  String nombre2, String sistema2, String linea2) {
        String clave1 = nombre1 + "|" + sistema1 + "|" + linea1;
        String clave2 = nombre2 + "|" + sistema2 + "|" + linea2;
        
        if (estaciones.containsKey(clave1) && estaciones.containsKey(clave2)) {
            estaciones.get(clave1).agregarConexion(estaciones.get(clave2));
        }
    }

    public Estacion buscarEstacion(String nombre, String sistema, String linea) {
        String clave = nombre + "|" + sistema + "|" + linea;
        return estaciones.get(clave);
    }

    public List<Estacion> buscarEstacionesPorNombre(String nombre) {
        List<Estacion> encontradas = estaciones.values().stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(nombre))
                .collect(Collectors.toList());

        if (encontradas.isEmpty()) {
            System.out.println("\nNo se encontró la estación: " + nombre);
            
            List<Estacion> sugerencias = estaciones.values().stream()
                    .filter(e -> e.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                    .limit(5)
                    .collect(Collectors.toList());
            
            if (!sugerencias.isEmpty()) {
                System.out.println("¿Quizás quisiste decir alguna de estas?");
                sugerencias.forEach(e -> System.out.println(" - " + e.toStringSimple()));
            }
        }

        return encontradas;
    }

    public Ruta encontrarRutaOptima(Estacion inicio, Estacion fin) {
        if (inicio == null || fin == null) {
            System.out.println("Error: Estación de origen o destino no encontrada");
            return new Ruta();
        }     
        
        if (inicio.equals(fin)) {
            System.out.println("La estación de origen y destino son la misma");
            Ruta ruta = new Ruta();
            ruta.agregarEstacion(inicio); // Usamos la versión sin instrucción
            return ruta;
        }


        Map<Estacion, Estacion> padres = new HashMap<>();
        Queue<Estacion> cola = new LinkedList<>();
        Set<Estacion> visitados = new HashSet<>();

        cola.add(inicio);
        visitados.add(inicio);
        padres.put(inicio, null);

        boolean encontrado = false;

        while (!cola.isEmpty() && !encontrado) {
            Estacion actual = cola.poll();

            for (Estacion vecino : actual.getConexiones()) {
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    padres.put(vecino, actual);
                    cola.add(vecino);

                    if (vecino.equals(fin)) {
                        encontrado = true;
                        break;
                    }
                }
            }
        }

        Ruta ruta = new Ruta();
        if (encontrado) {
            List<Estacion> camino = new ArrayList<>();
            Estacion actual = fin;
            
            while (actual != null) {
                camino.add(actual);
                actual = padres.get(actual);
            }
            
            Collections.reverse(camino);

            for (int i = 0; i < camino.size(); i++) {
                Estacion estacion = camino.get(i);
                boolean esTransferencia = false;
                String instruccion = null;
                
                if (i > 0) {
                    Estacion previa = camino.get(i-1);
                    esTransferencia = !estacion.getLinea().equals(previa.getLinea()) || 
                                    !estacion.getSistema().equals(previa.getSistema());
                    
                    if (esTransferencia) {
                        instruccion = "Transborde de " + previa.getSistema() + " Línea " + previa.getLinea() + 
                                     " a " + estacion.getSistema() + " Línea " + estacion.getLinea();
                    }
                }
                
                ruta.agregarEstacion(estacion, instruccion);
            }
        } else {
            System.out.println("No se encontró ruta. Verifique que ambas estaciones existan y pertenezcan a la red conectada.");
        }

        return ruta;
    }

    public void imprimirEstaciones() {
        System.out.println("--- Estaciones disponibles ---");
        
        System.out.println("\nMETRO:");
        System.out.println("Línea A:");
        estaciones.values().stream()
            .filter(e -> e.getSistema().equals("Metro") && e.getLinea().equals("A"))
            .sorted(Comparator.comparing(Estacion::getNombre))
            .forEach(e -> System.out.println("  " + e.getNombre()));

        System.out.println("\nLínea B:");
        estaciones.values().stream()
            .filter(e -> e.getSistema().equals("Metro") && e.getLinea().equals("B"))
            .sorted(Comparator.comparing(Estacion::getNombre))
            .forEach(e -> System.out.println("  " + e.getNombre()));

        System.out.println("\nTRANVÍA - Línea T:");
        estaciones.values().stream()
            .filter(e -> e.getSistema().equals("Tranvía"))
            .sorted(Comparator.comparing(Estacion::getNombre))
            .forEach(e -> System.out.println("  " + e.getNombre()));

        System.out.println("\nMETROPLUS:");
        System.out.println("Línea 1:");
        estaciones.values().stream()
            .filter(e -> e.getSistema().equals("Metroplus") && e.getLinea().equals("1"))
            .sorted(Comparator.comparing(Estacion::getNombre))
            .forEach(e -> System.out.println("  " + e.getNombre()));

        System.out.println("\nLínea 2:");
        estaciones.values().stream()
            .filter(e -> e.getSistema().equals("Metroplus") && e.getLinea().equals("2"))
            .sorted(Comparator.comparing(Estacion::getNombre))
            .forEach(e -> System.out.println("  " + e.getNombre()));

        System.out.println("\nMETROCABLE:");
        System.out.println("Línea K:");
        estaciones.values().stream()
            .filter(e -> e.getSistema().equals("Metrocable") && e.getLinea().equals("K"))
            .forEach(e -> System.out.println("  " + e.getNombre()));
        
        System.out.println("\nLínea J:");
        estaciones.values().stream()
            .filter(e -> e.getSistema().equals("Metrocable") && e.getLinea().equals("J"))
            .forEach(e -> System.out.println("  " + e.getNombre()));
        
        System.out.println("\nLínea L:");
        estaciones.values().stream()
            .filter(e -> e.getSistema().equals("Metrocable") && e.getLinea().equals("L"))
            .forEach(e -> System.out.println("  " + e.getNombre()));
        
        System.out.println("\nLínea H:");
        estaciones.values().stream()
            .filter(e -> e.getSistema().equals("Metrocable") && e.getLinea().equals("H"))
            .forEach(e -> System.out.println("  " + e.getNombre()));
        
        System.out.println("\nLínea M:");
        estaciones.values().stream()
            .filter(e -> e.getSistema().equals("Metrocable") && e.getLinea().equals("M"))
            .forEach(e -> System.out.println("  " + e.getNombre()));
    }
}