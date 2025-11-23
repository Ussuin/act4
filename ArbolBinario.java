/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.act4;

class ArbolBinario {
    private Nodo raiz;

    public ArbolBinario() {
        raiz = null;
    }

    // Método insertar
    public void insertar(int id, String nombre) {
        raiz = insertarRec(raiz, id, nombre);
    }

    private Nodo insertarRec(Nodo actual, int id, String nombre) {
        if (actual == null) {
            return new Nodo(id, nombre);
        }
        if (id < actual.id) {
            actual.izquierdo = insertarRec(actual.izquierdo, id, nombre);
        } else if (id > actual.id) {
            actual.derecho = insertarRec(actual.derecho, id, nombre);
        }
        return actual;
    }

    // Método buscar
    public Nodo buscar(int id) {
        return buscarRec(raiz, id);
    }

    private Nodo buscarRec(Nodo actual, int id) {
        if (actual == null || actual.id == id) {
            return actual;
        }
        if (id < actual.id) {
            return buscarRec(actual.izquierdo, id);
        }
        return buscarRec(actual.derecho, id);
    }

    // Método eliminar
    public void eliminar(int id) {
        raiz = eliminarRec(raiz, id);
    }

    private Nodo eliminarRec(Nodo actual, int id) {
        if (actual == null) return null;

        if (id < actual.id) {
            actual.izquierdo = eliminarRec(actual.izquierdo, id);
        } else if (id > actual.id) {
            actual.derecho = eliminarRec(actual.derecho, id);
        } else {
            // Caso 1: sin hijos
            if (actual.izquierdo == null && actual.derecho == null) {
                return null;
            }
            // Caso 2: un hijo
            else if (actual.izquierdo == null) {
                return actual.derecho;
            } else if (actual.derecho == null) {
                return actual.izquierdo;
            }
            // Caso 3: dos hijos
            Nodo sucesor = encontrarMin(actual.derecho);
            actual.id = sucesor.id;
            actual.nombre = sucesor.nombre;
            actual.derecho = eliminarRec(actual.derecho, sucesor.id);
        }
        return actual;
    }

    private Nodo encontrarMin(Nodo nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo;
    }

    // Recorridos
    public void preOrden() {
        preOrdenRec(raiz);
        System.out.println();
    }

    private void preOrdenRec(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.id + " ");
            preOrdenRec(nodo.izquierdo);
            preOrdenRec(nodo.derecho);
        }
    }

    public void inOrden() {
        inOrdenRec(raiz);
        System.out.println();
    }

    private void inOrdenRec(Nodo nodo) {
        if (nodo != null) {
            inOrdenRec(nodo.izquierdo);
            System.out.print(nodo.id + " ");
            inOrdenRec(nodo.derecho);
        }
    }

    public void postOrden() {
        postOrdenRec(raiz);
        System.out.println();
    }

    private void postOrdenRec(Nodo nodo) {
        if (nodo != null) {
            postOrdenRec(nodo.izquierdo);
            postOrdenRec(nodo.derecho);
            System.out.print(nodo.id + " ");
        }
    }
}