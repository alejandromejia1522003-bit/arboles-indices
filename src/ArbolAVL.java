class ArbolAVL {

    NodoAVL raiz;

    public int altura(NodoAVL n) {
        if (n == null)
            return 0;
        return n.altura;
    }

    public int balance(NodoAVL n) {
        if (n == null)
            return 0;
        return altura(n.izquierda) - altura(n.derecha);
    }

    public NodoAVL rotarDerecha(NodoAVL y) {
        NodoAVL x = y.izquierda;
        NodoAVL t2 = x.derecha;

        x.derecha = y;
        y.izquierda = t2;

        y.altura = Math.max(altura(y.izquierda), altura(y.derecha)) + 1;
        x.altura = Math.max(altura(x.izquierda), altura(x.derecha)) + 1;

        return x;
    }

    public NodoAVL rotarIzquierda(NodoAVL x) {
        NodoAVL y = x.derecha;
        NodoAVL t2 = y.izquierda;

        y.izquierda = x;
        x.derecha = t2;

        x.altura = Math.max(altura(x.izquierda), altura(x.derecha)) + 1;
        y.altura = Math.max(altura(y.izquierda), altura(y.derecha)) + 1;

        return y;
    }

    public NodoAVL insertar(NodoAVL nodo, char letra) {
        if (nodo == null)
            return new NodoAVL(letra);

        if (letra < nodo.letra)
            nodo.izquierda = insertar(nodo.izquierda, letra);
        else if (letra > nodo.letra)
            nodo.derecha = insertar(nodo.derecha, letra);
        else
            return nodo;

        nodo.altura = 1 + Math.max(altura(nodo.izquierda), altura(nodo.derecha));

        int balance = balance(nodo);

        if (balance > 1 && letra < nodo.izquierda.letra)
            return rotarDerecha(nodo);

        if (balance < -1 && letra > nodo.derecha.letra)
            return rotarIzquierda(nodo);

        if (balance > 1 && letra > nodo.izquierda.letra) {
            nodo.izquierda = rotarIzquierda(nodo.izquierda);
            return rotarDerecha(nodo);
        }

        if (balance < -1 && letra < nodo.derecha.letra) {
            nodo.derecha = rotarDerecha(nodo.derecha);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    public void crearIndice() {
        for (char c = 'A'; c <= 'Z'; c++) {
            raiz = insertar(raiz, c);
        }
    }

    public NodoAVL buscar(NodoAVL nodo, char letra) {
        if (nodo == null || nodo.letra == letra)
            return nodo;

        if (letra < nodo.letra)
            return buscar(nodo.izquierda, letra);

        return buscar(nodo.derecha, letra);
    }

    public void insertarEstudiante(Estudiante e) {
        char inicial = Character.toUpperCase(e.nombre.charAt(0));
        NodoAVL nodo = buscar(raiz, inicial);

        if (nodo != null) {
            nodo.estudiantes.insertar(e);
        } else {
            System.out.println("No existe índice.");
        }
    }

    public void mostrarTodo(NodoAVL nodo) {
        if (nodo != null) {
            mostrarTodo(nodo.izquierda);

            System.out.println("===== LETRA " + nodo.letra + " =====");
            nodo.estudiantes.mostrar();

            mostrarTodo(nodo.derecha);
        }
    }
}

