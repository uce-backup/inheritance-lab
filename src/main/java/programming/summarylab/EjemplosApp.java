package programming.summarylab;

import java.util.Locale;

/**
 * Programa que llama a cada método de EjemplosControlFlujo y muestra lo que devuelve.
 * Ya está completo: no lo modifiques. Ejecútalo cuando completes la parte C.
 */
public class EjemplosApp {

    public static void main(String[] args) {
        // String.format usa la configuración regional del equipo; con ROOT sale punto decimal en cualquiera
        Locale.setDefault(Locale.ROOT);

        // selección
        System.out.println("Precio de estudiante: " + EjemplosControlFlujo.calcularPrecioEstudiante(20.0, true));
        System.out.println("Precio sin descuento: " + EjemplosControlFlujo.calcularPrecioEstudiante(20.0, false));
        System.out.println("7 es " + EjemplosControlFlujo.obtenerParidad(7));
        System.out.println("0 es " + EjemplosControlFlujo.obtenerParidad(0));
        System.out.println("A los 8 años: " + EjemplosControlFlujo.obtenerGrupoEdad(8));
        System.out.println("A los 15 años: " + EjemplosControlFlujo.obtenerGrupoEdad(15));
        System.out.println("A los 30 años: " + EjemplosControlFlujo.obtenerGrupoEdad(30));

        // bucles
        System.out.println("Mitades de 16 hasta 1: " + EjemplosControlFlujo.contarMitades(16));
        System.out.println("Dígitos de 2025: " + EjemplosControlFlujo.contarDigitos(2025));
        System.out.println("Dígitos de -37: " + EjemplosControlFlujo.contarDigitos(-37));
        System.out.println("Suma de 1 a 5: " + EjemplosControlFlujo.sumarHasta(5));
        System.out.println("Vocales de Programar: " + EjemplosControlFlujo.contarVocales("Programar"));

        // formato
        System.out.println("Monto: " + EjemplosControlFlujo.formatearDinero(12.5));
        System.out.println("Hora: " + EjemplosControlFlujo.formatearHora(7, 5));
        System.out.println("[" + EjemplosControlFlujo.formatearFila("Cuaderno", 3, 1.25) + "]");
        System.out.println("[" + EjemplosControlFlujo.formatearFila("Lápiz", 12, 0.5) + "]");
    }
}
