package com.example.agenda

fun main() {
    val agenda = Agenda()
    var opcion: String?

    do {
        println("\n--- Mi Agenda ---")
        println("1. Añadir nuevo contacto")
        println("2. Mostrar todos los contactos")
        println("3. Buscar contacto")
        println("4. Salir")
        print("Elige una opción: ")

        opcion = readLine()

        when (opcion) {
            "1" -> {
                print("Ingresa el nombre: ")
                val nombre = readLine() ?: ""
                print("Ingresa el telefono: ")
                val telefono = readLine() ?: ""
                agenda.agregarContacto(nombre, telefono)
            }
            "2" -> {
                agenda.mostrarTodosLosContactos()
            }
            "3" -> {
                print("Ingresa el nombre a buscar: ")
                val nombre = readLine() ?: ""
                val contacto = agenda.buscarContacto(nombre)
                if (contacto != null) {
                    println("Encontrado: ${contacto.nombre} - ${contacto.telefono}")
                } else {
                    println("No se encontró el contacto.")
                }
            }
            "4" -> println("Saliendo...")
            else -> println("Opción no válida. Intenta de nuevo.")
        }

    } while (opcion != "4")
}
