package programming.summarylab;

/**
 * Ejemplos cortos de selección, bucles y formato, independientes del gimnasio. Cada método practica
 * la estructura que dice su comentario: úsala aunque se pueda resolver de otra forma.
 * Las constantes ya están declaradas: úsalas en lugar de escribir los números.
 */
public class EjemplosControlFlujo {

    /** Descuento de estudiante: 10 %. */
    private static final double DESCUENTO_ESTUDIANTE = 0.10;
    /** Edad desde la que se es adolescente. */
    private static final int EDAD_ADOLESCENTE = 12;
    /** Edad desde la que se es adulto. */
    private static final int EDAD_ADULTO = 18;
    /** Base del sistema decimal: cada dígito vale diez veces el de su derecha. */
    private static final int BASE_DECIMAL = 10;

    /** C1. if (sin else). El precio con el descuento de estudiante si esEstudiante: (20.0, true) → 18.0. */
    public static double calcularPrecioEstudiante(double precio, boolean esEstudiante) {
        return 0; // TODO
    }

    /** C2. if-else. "par" o "impar": 7 → "impar", 0 → "par", -3 → "impar". */
    public static String obtenerParidad(int numero) {
        return null; // TODO
    }

    /**
     * C3. if – else if – else. Menor de EDAD_ADOLESCENTE "niño", menor de EDAD_ADULTO "adolescente",
     * si no "adulto".
     */
    public static String obtenerGrupoEdad(int edad) {
        return null; // TODO
    }

    /**
     * C4. while. Cuántas veces se divide numero para 2 (división entera) hasta llegar a 1:
     * 16 → 4, 10 → 3, 1 → 0. Con 0 o un negativo, 0.
     */
    public static int contarMitades(int numero) {
        return 0; // TODO
    }

    /** C5. do-while. Cuántos dígitos tiene numero: 2025 → 4, 0 → 1, -37 → 2. */
    public static int contarDigitos(int numero) {
        return 0; // TODO
    }

    /** C6. for. La suma 1 + 2 + … + limite: 5 → 15, 1 → 1. Con 0 o un negativo, 0. */
    public static int sumarHasta(int limite) {
        return 0; // TODO
    }

    /**
     * C7. for-each sobre texto.toCharArray(). Cuántas vocales (a, e, i, o, u, en mayúscula o minúscula,
     * sin tildes) tiene texto: "Programar" → 3, "" → 0. Con null, 0.
     */
    public static int contarVocales(String texto) {
        return 0; // TODO
    }

    /** C8. String.format. El monto con signo de dólar y dos decimales: 12.5 → "$12.50", 3 → "$3.00". */
    public static String formatearDinero(double monto) {
        return null; // TODO
    }

    /** C9. String.format. La hora con dos dígitos cada parte ("%02d:%02d"): (7, 5) → "07:05". */
    public static String formatearHora(int horas, int minutos) {
        return null; // TODO
    }

    /**
     * C10. String.format con anchos ("%-12s%3d%8.2f"): el producto alineado a la izquierda en 12
     * caracteres, la cantidad en 3 y el precio unitario en 8 con dos decimales:
     * ("Cuaderno", 3, 1.25) → "Cuaderno      3    1.25".
     */
    public static String formatearFila(String producto, int cantidad, double precioUnitario) {
        return null; // TODO
    }
}
