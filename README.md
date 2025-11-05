# ⚡ Facturador de Servicio de Energía - Examen II

## Descripción

Sistema para calcular facturas de electricidad considerando:
- Estrato socioeconómico (determina tarifa por kWh)
- Número de personas en el hogar
- Consumo mensual en kWh
- Penalización por exceso de consumo

## Métodos a Implementar

1. **Obtener Tarifa por Estrato** - Usar switch-case (estratos 1-2, 3-4, 5-6)
2. **Calcular Límite de Consumo** - Base 200 kWh + 50 kWh por persona
3. **Calcular Consumo Excedente** - Detectar si hay exceso
4. **Calcular Costo de Consumo** - Decisiones anidadas (penalización 50% en exceso)
5. **Calcular Factura Total** - Incluir cargo fijo de $15,000

## Reglas de Negocio

### Tarifas por Estrato
- Estratos 1-2: $350/kWh
- Estratos 3-4: $450/kWh
- Estratos 5-6: $550/kWh

### Límite de Consumo
- Base: 200 kWh
- Adicional: 50 kWh por persona

### Penalización
- Exceso se cobra con 50% adicional (tarifa × 1.5)

### Cargo Fijo
- $15,000 en todas las facturas

## Compilar y Ejecutar

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass=edu.eam.ingesoft.fundamentos.energia.Main
```

## Ejemplo de Salida

```
=== FACTURA DE ENERGÍA ===
Dirección: Calle 45 #23-15
Período: Mes actual

Consumo total: 450 kWh
Límite permitido: 400 kWh
Exceso: 50 kWh

Consumo normal (400 kWh x $450): $180.000
Consumo excedente (50 kWh x $675): $33.750
Cargo fijo: $15.000

TOTAL A PAGAR: $228.750
```

## Evaluación con Copilot

Pregunta a Copilot: "Evalúa mi código según las instrucciones del profesor"

¡Buena suerte! 🎓
