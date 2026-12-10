package programming.summarylab;

/**
 * Socio del gimnasio: nombre, plan y visitas que lleva este mes.
 *
 * Declara los atributos que pide el README y completa el constructor y cada método. Mientras un
 * método no esté completo, sus pruebas fallan: es lo esperado.
 */
public class Socio {

    /** Nombre que se guarda si el nombre llega null o vacío. */
    public static final String NOMBRE_DESCONOCIDO = "Sin nombre";
    /** Plan que se guarda si el plan llega null. */
    private static final Plan PLAN_POR_DEFECTO = Plan.BASICO;

    // TODO: declara los atributos private nombre, plan y visitasDelMes.

    /**
     * B3. Crea un socio con 0 visitas. Si el nombre llega null o vacío, guarda NOMBRE_DESCONOCIDO; si el plan
     * llega null, guarda PLAN_POR_DEFECTO (BASICO).
     */
    public Socio(String nombre, Plan plan) {
        // TODO
    }

    public String getNombre() {
        return null; // TODO
    }

    public Plan getPlan() {
        return null; // TODO
    }

    public int getVisitasDelMes() {
        return 0; // TODO
    }

    /**
     * B4. Si las visitas de este mes son menos que el máximo del plan, suma una y devuelve true; si no,
     * devuelve false sin cambiar nada.
     */
    public boolean registrarVisita() {
        return false; // TODO
    }

    /**
     * B5. Cuántas visitas le quedan este mes: máximo del plan − visitas. Nunca es negativo: si ya tiene
     * más visitas que el máximo (pasa al bajar de plan), devuelve 0.
     */
    public int calcularVisitasRestantes() {
        return 0; // TODO
    }

    /**
     * B6. Cambia al plan nuevoPlan y devuelve true. Si nuevoPlan es null o es el mismo plan actual, devuelve
     * false sin cambiar nada. Las visitas del mes no cambian.
     */
    public boolean cambiarPlan(Plan nuevoPlan) {
        return false; // TODO
    }

    /** B7. Empieza un mes nuevo: las visitas vuelven a 0. */
    public void empezarMesNuevo() {
        // TODO
    }

    /** B8. Nombre · plan · visitas/máximo, por ejemplo: "Ana · Estándar · 3/16 visitas". */
    public String describir() {
        return null; // TODO
    }
}
