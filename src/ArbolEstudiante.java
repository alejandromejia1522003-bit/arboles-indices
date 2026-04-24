class ArbolEstudiantes {

    NodoEstudiante raiz;

    public void insertar(Estudiante e) {
        raiz = insertarRec(raiz, e);
    }

    private NodoEstudiante insertarRec(NodoEstudiante nodo, Estudiante e) {
        if (nodo == null)
            return new NodoEstudiante(e);

        if (e.nombre.compareToIgnoreCase(nodo.dato.nombre) < 0)
            nodo.izquierda = insertarRec(nodo.izquierda, e);
        else
            nodo.derecha = insertarRec(nodo.derecha, e);

        return nodo;
    }

    public void mostrar() {
        inOrden(raiz);
    }

    private void inOrden(NodoEstudiante nodo) {
        if (nodo != null) {
            inOrden(nodo.izquierda);
            System.out.println("Carnet: " + nodo.dato.carnet);
            System.out.println("Nombre: " + nodo.dato.nombre);
            System.out.println("Direccion: " + nodo.dato.direccion);
            System.out.println("Genero: " + nodo.dato.genero);
            System.out.println("----------------------");
            inOrden(nodo.derecha);
        }
    }
}
