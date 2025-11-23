/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.act4;

public class Act4 {
    public static void main(String[] args) {
        ArbolBinario arbol = new ArbolBinario();

        // Inserción de empleados
        arbol.insertar(50, "Ana");
        arbol.insertar(30, "Luis");
        arbol.insertar(70, "María");
        arbol.insertar(20, "Pedro");
        arbol.insertar(40, "Sofía");
        arbol.insertar(60, "Carlos");
        arbol.insertar(80, "Lucía");

        System.out.println("Recorrido InOrden (IDs ordenados):");
        arbol.inOrden();

        // Búsqueda
        Nodo encontrado = arbol.buscar(40);
        if (encontrado != null) {
            System.out.println("Empleado encontrado: " + encontrado.nombre + " con ID " + encontrado.id);
        } else {
            System.out.println("Empleado no encontrado");
        }

        // Eliminación
        System.out.println("Eliminando empleado con ID 30...");
        arbol.eliminar(30);
        arbol.inOrden();

        // Recorridos
        System.out.println("Recorrido PreOrden:");
        arbol.preOrden();

        System.out.println("Recorrido PostOrden:");
        arbol.postOrden();
    }
}