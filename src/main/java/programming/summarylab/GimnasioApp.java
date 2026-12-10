package programming.summarylab;

import java.util.Locale;

/**
 * Programa que usa las clases del gimnasio: socios, planes y un casillero.
 * Ya está completo: no lo modifiques. Ejecútalo cuando completes la parte B (antes puede detenerse
 * con NullPointerException, porque algunos métodos todavía devuelven null).
 */
public class GimnasioApp {

    public static void main(String[] args) {
        // String.format usa la configuración regional del equipo; con ROOT sale punto decimal en cualquiera
        Locale.setDefault(Locale.ROOT);
        final int VISITAS_ANA = 3;
        final int NUMERO_CASILLERO = 12;

        Socio ana = new Socio("Ana", Plan.ESTANDAR);
        Socio luis = new Socio("Luis", Plan.BASICO);
        Socio invitado = new Socio("", null);              // sin nombre ni plan: el constructor corrige

        for (int visita = 1; visita <= VISITAS_ANA; visita++) {
            ana.registrarVisita();
        }
        System.out.println(ana.describir());
        System.out.println(invitado.describir());

        // Luis entra hasta llegar al tope de su plan: registrarVisita devuelve false cuando ya no puede
        int visitasAceptadas = 0;
        while (luis.registrarVisita()) {
            visitasAceptadas++;
        }
        System.out.println("Visitas aceptadas de Luis: " + visitasAceptadas);
        System.out.println(luis.describir());
        System.out.println("¿Puede entrar otra vez? " + luis.registrarVisita());

        System.out.println("Cambia a Premium: " + luis.cambiarPlan(Plan.PREMIUM));
        System.out.println("Le quedan " + luis.calcularVisitasRestantes() + " visitas");
        System.out.println("Cambia otra vez a Premium: " + luis.cambiarPlan(Plan.PREMIUM));
        luis.empezarMesNuevo();
        System.out.println(luis.describir());

        // alias: dos variables, un solo socio; la visita queda en el mismo objeto
        Socio mismoSocio = ana;
        mismoSocio.registrarVisita();
        System.out.println(ana.describir());

        Casillero casillero = new Casillero(NUMERO_CASILLERO);
        System.out.println(casillero.describir());
        System.out.println("Asignado a Ana: " + casillero.asignar(ana));
        System.out.println(casillero.describir());
        System.out.println("Asignado a Luis: " + casillero.asignar(luis));   // ocupado: no cambia
        Socio saliente = casillero.liberar();
        System.out.println("Se fue: " + saliente.getNombre());
        System.out.println(casillero.describir());

        System.out.println("Planes:");
        for (Plan plan : Plan.values()) {
            System.out.println(String.format("%-9s $%.2f al mes, %d visitas ($%.2f por visita)",
                    plan.getEtiqueta(), plan.getPrecioMensual(), plan.getMaxVisitas(),
                    plan.calcularPrecioPorVisita()));
        }
    }
}
