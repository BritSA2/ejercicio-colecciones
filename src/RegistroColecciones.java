import java.util.HashMap;
import java.util.Map;

public class RegistroColecciones {
    public static void main(String[] args) {
        Map<String, String> registroMascotas = new HashMap<>();
        registroMascotas.put("Romina", "Gata - 3 años");
        registroMascotas.put("Tuti", "Gata - 2 años");

        System.out.println("--- REGISTRO INICIAL ---");
        for (Map.Entry<String, String> mascota : registroMascotas.entrySet()) {
            System.out.println("Nombre: " + mascota.getKey() + " | Detalles: " + mascota.getValue());
        }

        System.out.println("\n--- AGREGANDO NUEVA MASCOTA ---");
        registroMascotas.put("Boby", "Perro - 5 años");
        System.out.println("Boby ha sido registrado exitosamente.");

        System.out.println("\n--- BUSCANDO UNA MASCOTA ---");
        String mascotaABuscar = "Romina";

        if (registroMascotas.containsKey(mascotaABuscar)) {
            System.out.println("¡Encontrada! Los detalles de " + mascotaABuscar + " son: " + registroMascotas.get(mascotaABuscar));
        } else {
            System.out.println("La mascota " + mascotaABuscar + " no está en el registro.");
        }

        System.out.println("\n--- ELIMINANDO UNA MASCOTA ---");
        String mascotaAEliminar = "Boby";

        if (registroMascotas.containsKey(mascotaAEliminar)) {
            registroMascotas.remove(mascotaAEliminar);
            System.out.println(mascotaAEliminar + " ha sido eliminado del registro.");
        }

        System.out.println("\n--- REGISTRO FINAL ACTUALIZADO ---");
        for (Map.Entry<String, String> mascota : registroMascotas.entrySet()) {
            System.out.println("Nombre: " + mascota.getKey() + " | Detalles: " + mascota.getValue());
        }
    }
}