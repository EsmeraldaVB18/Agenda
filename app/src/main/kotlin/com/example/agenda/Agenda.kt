package com.example.agenda

class Agenda {
    private val contactos = mutableListOf<Contacto>()

    fun agregarContacto(nombre: String, telefono: String) {
        contactos.add(Contacto(nombre, telefono))
        println("Contacto agregado: $nombre - $telefono")
    }

    fun mostrarTodosLosContactos() {
        if (contactos.isEmpty()) {
            println("No hay contactos guardados.")
        } else {
            println("--- Lista de contactos ---")
            contactos.forEachIndexed { index, contacto ->
                println("${index + 1}. Nombre: ${contacto.nombre} - Telefono: ${contacto.telefono}")
            }
        }
    }

    fun buscarContacto(nombre: String): Contacto? {
        return contactos.find { it.nombre.equals(nombre, ignoreCase = true) }
    }
}
