package edu.eam.ingesoft.fundamentos.energia;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para FacturadorEnergia
 */
public class FacturadorEnergiaTest {

    private FacturadorEnergia facturador;

    @BeforeEach
    public void setUp() {
        facturador = new FacturadorEnergia();
    }

    // ==================== PRUEBAS DE TARIFA POR ESTRATO ====================

    @Test
    public void testObtenerTarifaPorEstratoEstrato1() {
        facturador.setEstratoSocioeconomico(1);

        double resultado = facturador.obtenerTarifaPorEstrato();

        assertEquals(350.0, resultado, 0.01,
                    "Estrato 1 debe tener tarifa de $350");
    }

    @Test
    public void testObtenerTarifaPorEstratoEstrato2() {
        facturador.setEstratoSocioeconomico(2);

        double resultado = facturador.obtenerTarifaPorEstrato();

        assertEquals(350.0, resultado, 0.01,
                    "Estrato 2 debe tener tarifa de $350");
    }

    @Test
    public void testObtenerTarifaPorEstratoEstrato3() {
        facturador.setEstratoSocioeconomico(3);

        double resultado = facturador.obtenerTarifaPorEstrato();

        assertEquals(450.0, resultado, 0.01,
                    "Estrato 3 debe tener tarifa de $450");
    }

    @Test
    public void testObtenerTarifaPorEstratoEstrato4() {
        facturador.setEstratoSocioeconomico(4);

        double resultado = facturador.obtenerTarifaPorEstrato();

        assertEquals(450.0, resultado, 0.01,
                    "Estrato 4 debe tener tarifa de $450");
    }

    @Test
    public void testObtenerTarifaPorEstratoEstrato5() {
        facturador.setEstratoSocioeconomico(5);

        double resultado = facturador.obtenerTarifaPorEstrato();

        assertEquals(550.0, resultado, 0.01,
                    "Estrato 5 debe tener tarifa de $550");
    }

    @Test
    public void testObtenerTarifaPorEstratoEstrato6() {
        facturador.setEstratoSocioeconomico(6);

        double resultado = facturador.obtenerTarifaPorEstrato();

        assertEquals(550.0, resultado, 0.01,
                    "Estrato 6 debe tener tarifa de $550");
    }

    // ==================== PRUEBAS DE LÍMITE DE CONSUMO ====================

    @Test
    public void testCalcularLimiteConsumoUnaPersona() {
        facturador.setNumeroPersonas(1);

        int resultado = facturador.calcularLimiteConsumo();

        assertEquals(250, resultado,
                    "1 persona debe tener límite de 250 kWh");
    }

    @Test
    public void testCalcularLimiteConsumoTresPersonas() {
        facturador.setNumeroPersonas(3);

        int resultado = facturador.calcularLimiteConsumo();

        assertEquals(350, resultado,
                    "3 personas deben tener límite de 350 kWh");
    }

    @Test
    public void testCalcularLimiteConsumoCuatroPersonas() {
        facturador.setNumeroPersonas(4);

        int resultado = facturador.calcularLimiteConsumo();

        assertEquals(400, resultado,
                    "4 personas deben tener límite de 400 kWh");
    }

    @Test
    public void testCalcularLimiteConsumoCeroPersonas() {
        facturador.setNumeroPersonas(0);

        int resultado = facturador.calcularLimiteConsumo();

        assertEquals(200, resultado,
                    "0 personas debe dar la base de 200 kWh");
    }

    // ==================== PRUEBAS DE CONSUMO EXCEDENTE ====================

    @Test
    public void testCalcularConsumoExcedenteConExceso() {
        facturador.setNumeroPersonas(4);
        facturador.setConsumoMensualKwh(450);

        int resultado = facturador.calcularConsumoExcedente();

        // Límite: 400, Consumo: 450, Exceso: 50
        assertEquals(50, resultado,
                    "450 kWh con límite de 400 debe dar 50 de exceso");
    }

    @Test
    public void testCalcularConsumoExcedenteSinExceso() {
        facturador.setNumeroPersonas(3);
        facturador.setConsumoMensualKwh(300);

        int resultado = facturador.calcularConsumoExcedente();

        // Límite: 350, Consumo: 300, Sin exceso
        assertEquals(0, resultado,
                    "300 kWh con límite de 350 no debe tener exceso");
    }

    @Test
    public void testCalcularConsumoExcedenteConsumoIgualLimite() {
        facturador.setNumeroPersonas(4);
        facturador.setConsumoMensualKwh(400);

        int resultado = facturador.calcularConsumoExcedente();

        assertEquals(0, resultado,
                    "Consumo igual al límite no debe tener exceso");
    }

    // ==================== PRUEBAS DE COSTO DE CONSUMO ====================

    @Test
    public void testCalcularCostoConsumoSinExceso() {
        facturador.setEstratoSocioeconomico(1);
        facturador.setNumeroPersonas(3);
        facturador.setConsumoMensualKwh(300);

        double resultado = facturador.calcularCostoConsumo();

        // Tarifa: 350, Consumo: 300, Sin exceso
        // Costo: 300 × 350 = 105,000
        assertEquals(105000.0, resultado, 0.01,
                    "300 kWh a $350 sin exceso debe costar $105,000");
    }

    @Test
    public void testCalcularCostoConsumoConExceso() {
        facturador.setEstratoSocioeconomico(3);
        facturador.setNumeroPersonas(4);
        facturador.setConsumoMensualKwh(450);

        double resultado = facturador.calcularCostoConsumo();

        // Tarifa: 450, Límite: 400, Exceso: 50
        // Normal: 400 × 450 = 180,000
        // Excedente: 50 × 675 = 33,750
        // Total: 213,750
        assertEquals(213750.0, resultado, 0.01,
                    "450 kWh con exceso debe costar $213,750");
    }

    @Test
    public void testCalcularCostoConsumoEstrato6ConExceso() {
        facturador.setEstratoSocioeconomico(6);
        facturador.setNumeroPersonas(2);
        facturador.setConsumoMensualKwh(350);

        double resultado = facturador.calcularCostoConsumo();

        // Tarifa: 550, Límite: 300, Exceso: 50
        // Normal: 300 × 550 = 165,000
        // Excedente: 50 × 825 = 41,250
        // Total: 206,250
        assertEquals(206250.0, resultado, 0.01,
                    "350 kWh estrato 6 con exceso debe costar $206,250");
    }

    // ==================== PRUEBAS DE FACTURA TOTAL ====================

    @Test
    public void testCalcularFacturaTotalSinExceso() {
        facturador.setEstratoSocioeconomico(1);
        facturador.setNumeroPersonas(3);
        facturador.setConsumoMensualKwh(300);

        double resultado = facturador.calcularFacturaTotal();

        // Costo consumo: 105,000 + Cargo fijo: 15,000 = 120,000
        assertEquals(120000.0, resultado, 0.01,
                    "Factura sin exceso debe ser $120,000");
    }

    @Test
    public void testCalcularFacturaTotalConExceso() {
        facturador.setEstratoSocioeconomico(3);
        facturador.setNumeroPersonas(4);
        facturador.setConsumoMensualKwh(450);

        double resultado = facturador.calcularFacturaTotal();

        // Costo consumo: 213,750 + Cargo fijo: 15,000 = 228,750
        assertEquals(228750.0, resultado, 0.01,
                    "Factura con exceso debe ser $228,750");
    }

    @Test
    public void testCalcularFacturaTotalConsumoMinimo() {
        facturador.setEstratoSocioeconomico(1);
        facturador.setNumeroPersonas(1);
        facturador.setConsumoMensualKwh(50);

        double resultado = facturador.calcularFacturaTotal();

        // Costo consumo: 50 × 350 = 17,500 + Cargo fijo: 15,000 = 32,500
        assertEquals(32500.0, resultado, 0.01,
                    "Factura con consumo mínimo debe ser $32,500");
    }
}
