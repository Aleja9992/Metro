package sistema_metro;

import java.util.List;
import java.util.Scanner;


// Clase principal para ejecutar el programa
public class Sistema_Metro {
    public static void main(String[] args) {
        RedTransporte red = new RedTransporte();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Sistema de Rutas del Metro de Medellín - Completo");
        
        while (true) {
            System.out.println("\nOpciones:");
            System.out.println("1. Ver todas las estaciones");
            System.out.println("2. Buscar ruta entre estaciones");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            
            int opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion) {
                case 1:
                    red.imprimirEstaciones();
                    break;
                    
                case 2:
                    System.out.print("Ingrese estación de origen: ");
                    String origen = scanner.nextLine();
                    
                    System.out.print("Ingrese estación de destino: ");
                    String destino = scanner.nextLine();
                    
                    List<Estacion> estacionesOrigen = red.buscarEstacionesPorNombre(origen);
                    List<Estacion> estacionesDestino = red.buscarEstacionesPorNombre(destino);
                    
                    if (estacionesOrigen.isEmpty()) {
                        System.out.println("No se encontró la estación de origen: " + origen);
                        break;
                    }
                    if (estacionesDestino.isEmpty()) {
                        System.out.println("No se encontró la estación de destino: " + destino);
                        break;
                    }
                    
                    // Mostrar opciones si hay múltiples estaciones con el mismo nombre
                    Estacion estacionOrigen = seleccionarEstacion(estacionesOrigen, "origen", scanner);
                    Estacion estacionDestino = seleccionarEstacion(estacionesDestino, "destino", scanner);
                    
                    Ruta ruta = red.encontrarRutaOptima(estacionOrigen, estacionDestino);
                    ruta.imprimirRuta();
                    break;
                    
                case 3:
                    System.out.println("Saliendo del sistema...");
                    scanner.close();
                    return;
                    
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static Estacion seleccionarEstacion(List<Estacion> estaciones, String tipo, Scanner scanner) {
        if (estaciones.size() == 1) {
            return estaciones.get(0);
        }
        
        System.out.println("\nHay varias estaciones con ese nombre. Seleccione la del " + tipo + ":");
        for (int i = 0; i < estaciones.size(); i++) {
            System.out.println((i+1) + ". " + estaciones.get(i).toStringSimple());
        }
        
        int seleccion = scanner.nextInt();
        scanner.nextLine();
        return estaciones.get(seleccion-1);
    }
}