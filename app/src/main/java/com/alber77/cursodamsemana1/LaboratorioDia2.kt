package com.alber77.cursodamsemana1

fun main() {
    println("--- SISTEMA DE DIAGNÓSTICO V2.0 ---")

    // DATOS DE ENTRADA (Simulados de sensores)
    val pisoActual = 5
    val pisoDestino = 8
    val codigoSensor = 202  // Prueba cambiando a: 0, 105, 404, 999
    val pesoCabina = 300    // kg

    // 1. IF COMO EXPRESIÓN
    // Calculamos la dirección y la guardamos en una constante INMUTABLE.
    // No necesitamos crear una variable vacía antes.
    val estadoMovimiento = if (pisoDestino > pisoActual) {
        "SUBIENDO 🔼"
    } else if (pisoDestino < pisoActual) {
        "BAJANDO 🔽"
    } else {
        "ESTÁTICO ⏹"
    }

    // 2. WHEN (Pattern Matching)
    // Traducimos códigos numéricos a acciones concretas.
    val accionMantenimiento = when (codigoSensor) {
        0 -> "SISTEMA OK: Continuar operación."
        in 1..100 -> "ADVERTENCIA: Revisión rutinaria necesaria (Filtros)."
        202, 203 -> "ERROR PUERTAS: Intentar forzar reapertura." // Agrupación
        in 400..499 -> "ERROR MOTOR: ¡DETENER INMEDIATAMENTE!"
        else -> "CÓDIGO DESCONOCIDO ($codigoSensor): Contactar central."
    }

    // 3. WHEN SIN ARGUMENTOS (Lógica compleja)
    // Evaluamos múltiples condiciones distintas.
    val estadoCarga = when {
        pesoCabina > 600 -> "SOBRECARGA CRÍTICA"
        pesoCabina > 450 -> "Advertencia de Peso"
        pesoCabina < 0 -> "Error en sensor de peso (Valor negativo)"
        else -> "Peso Normal"
    }

    // REPORTING
    println("Estado: $estadoMovimiento (Piso $pisoActual -> $pisoDestino)")
    println("Diagnóstico: $accionMantenimiento")
    println("Carga: $estadoCarga ($pesoCabina kg)")
}