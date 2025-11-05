package edu.eam.ingesoft.fundamentos.energia;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE FACTURACIÓN DE ENERGÍA ===\n");

        // Caso de prueba 1: Estrato 3, 4 personas, 450 kWh (con exceso)
        System.out.println("--- Caso de Prueba 1 ---");
        FacturadorEnergia facturador1 = new FacturadorEnergia(
                "Calle 45 #23-15",
                3,
                4,
                450
        );
        // TODO: Llamar a los métodos implementados

        System.out.println("\n");

        // Caso de prueba 2: Estrato 1, 3 personas, 300 kWh (sin exceso)
        System.out.println("--- Caso de Prueba 2 ---");
        FacturadorEnergia facturador2 = new FacturadorEnergia(
                "Carrera 10 #5-20",
                1,
                3,
                300
        );
        // TODO: Llamar a los métodos implementados
    }
}
