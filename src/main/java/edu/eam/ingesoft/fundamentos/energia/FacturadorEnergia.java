package edu.eam.ingesoft.fundamentos.energia;

/**
 * Clase que representa un facturador de energía eléctrica.
 */
public class FacturadorEnergia {

    private String direccion;
    private int estratoSocioeconomico;
    private int numeroPersonas;
    private int consumoMensualKwh;

    public FacturadorEnergia() {
    }

    public FacturadorEnergia(String direccion, int estratoSocioeconomico,
                            int numeroPersonas, int consumoMensualKwh) {
        this.direccion = direccion;
        this.estratoSocioeconomico = estratoSocioeconomico;
        this.numeroPersonas = numeroPersonas;
        this.consumoMensualKwh = consumoMensualKwh;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getEstratoSocioeconomico() {
        return estratoSocioeconomico;
    }

    public void setEstratoSocioeconomico(int estratoSocioeconomico) {
        this.estratoSocioeconomico = estratoSocioeconomico;
    }

    public int getNumeroPersonas() {
        return numeroPersonas;
    }

    public void setNumeroPersonas(int numeroPersonas) {
        this.numeroPersonas = numeroPersonas;
    }

    public int getConsumoMensualKwh() {
        return consumoMensualKwh;
    }

    public void setConsumoMensualKwh(int consumoMensualKwh) {
        this.consumoMensualKwh = consumoMensualKwh;
    }

    // ============================================================
    // CONTRATOS DE LOS MÉTODOS A IMPLEMENTAR
    // ============================================================

    /**
     * Método 1: Obtener Tarifa por Estrato
     * Determina la tarifa por kWh según el estrato socioeconómico.
     *
     * Reglas:
     * - Estratos 1 y 2: $350 por kWh
     * - Estratos 3 y 4: $450 por kWh
     * - Estratos 5 y 6: $550 por kWh
     *
     * Estructura requerida: Switch-case agrupando estratos
     *
     * @return La tarifa por kWh según el estrato
     */
    public double obtenerTarifaPorEstrato() {
        // TODO: Implementar usando switch-case
        throw new UnsupportedOperationException("Método no implementado");
    }

    /**
     * Método 2: Calcular Límite de Consumo
     * Calcula el límite de consumo permitido según el número de personas.
     *
     * Regla:
     * - Base: 200 kWh
     * - Adicional: 50 kWh por cada persona en el hogar
     *
     * @return El límite de consumo en kWh
     */
    public int calcularLimiteConsumo() {
        // TODO: Implementar cálculo matemático
        throw new UnsupportedOperationException("Método no implementado");
    }

    /**
     * Método 3: Calcular Consumo Excedente
     * Determina cuántos kWh se consumieron por encima del límite permitido.
     *
     * Regla:
     * - Si consumo > límite: retorna la diferencia
     * - Si consumo ≤ límite: retorna 0
     *
     * @return Los kWh excedentes (0 si no hay exceso)
     */
    public int calcularConsumoExcedente() {
        // TODO: Implementar usando decisiones simples
        throw new UnsupportedOperationException("Método no implementado");
    }

    /**
     * Método 4: Calcular Costo de Consumo
     * Calcula el costo total del consumo considerando penalización por exceso.
     *
     * Reglas:
     * - Consumo normal (dentro del límite): kWh × tarifa
     * - Consumo excedente: kWh excedentes × tarifa × 1.5 (50% adicional)
     *
     * Estructura requerida: Decisiones anidadas (if-else)
     *
     * @return El costo total del consumo
     */
    public double calcularCostoConsumo() {
        // TODO: Implementar usando decisiones anidadas para aplicar penalización
        throw new UnsupportedOperationException("Método no implementado");
    }

    /**
     * Método 5: Calcular Factura Total
     * Calcula el total a pagar incluyendo el cargo fijo.
     *
     * Regla:
     * - Total = costo de consumo + $15,000 (cargo fijo)
     *
     * @return El total de la factura
     */
    public double calcularFacturaTotal() {
        // TODO: Implementar sumando costo de consumo + cargo fijo
        throw new UnsupportedOperationException("Método no implementado");
    }
}
