package com.alber77.cursodamsemana1

fun main() {
    // --- BLOQUE 1: INMUTABILIDAD (VAL) ---
    // Datos que no deben cambiar
    val idAscensor = 1045
    val modelo = "Orona-2024-S"

    // --- BLOQUE 2: ESTADO MUTABLE (VAR) ---
    // Datos que cambian constantemente
    var pisoActual = 0
    var personasDentro = 0

    // --- BLOQUE 3: TIPOS ---
    val pesoMaximo = 450.0

    // --- LÓGICA ---
    println(">>> INICIANDO SISTEMA $modelo (ID: $idAscensor)")

    // Simulamos que entran personas
    personasDentro += 3
    val pesoPromedioPersona = 75.0
    val pesoTotal = personasDentro * pesoPromedioPersona

    // Verificamos seguridad
    val esSeguroMover = pesoTotal <= pesoMaximo

    // --- SALIDA ---
    println("Estado Actual:")
    println("- Piso: $pisoActual")
    println("- Ocupación: $personasDentro personas (${pesoTotal}kg)")
    println("- ¿Sistema Seguro?: $esSeguroMover")
}