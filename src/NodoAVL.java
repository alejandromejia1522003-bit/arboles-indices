 class NodoAVL {
    char letra;
    int altura;
    NodoAVL izquierda, derecha;
    ArbolEstudiantes estudiantes;

    public NodoAVL(char letra) {
        this.letra = letra;
        altura = 1;
        estudiantes = new ArbolEstudiantes();
    }
}
