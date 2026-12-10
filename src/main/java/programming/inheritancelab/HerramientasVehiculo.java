package programming.inheritancelab;

/**
 * Parte B. Métodos que reciben cualquier vehículo con una referencia Vehiculo y deciden según el
 * tipo real del objeto, sin provocar ClassCastException.
 */
public class HerramientasVehiculo {

    /** Peajes en dólares. */
    private static final double PEAJE_AUTO = 1.00;
    private static final double PEAJE_MOTO = 0.50;
    private static final double PEAJE_ALTA_CILINDRADA = 0.75;
    private static final double PEAJE_OTRO_VEHICULO = 2.00;

    /** Ejemplo resuelto: "auto", "moto", "vehículo" (otro Vehiculo) o "ninguno" (null). */
    public static String obtenerTipo(Vehiculo vehiculo) {
        if (vehiculo instanceof Auto) {
            return "auto";
        } else if (vehiculo instanceof Motocicleta) {
            return "moto";
        } else if (vehiculo != null) {
            return "vehículo";
        }
        return "ninguno";
    }

    /** B1. true si el objeto es un Auto. */
    public static boolean esAuto(Vehiculo vehiculo) {
        return vehiculo instanceof Auto;
    }

    /** B2. Las puertas si es un Auto; 0 si no lo es (o si es null). */
    public static int obtenerPuertas(Vehiculo vehiculo) {
        if (vehiculo instanceof Auto) {
            Auto auto = (Auto) vehiculo;     // seguro: ya se preguntó
            return auto.getPuertas();
        }
        return 0;                            // no es un auto (o es null)
    }

    /** B3. Peaje según el tipo real: auto, moto (normal o de alta cilindrada), otro vehículo o null. */
    public static double calcularPeaje(Vehiculo vehiculo) {
        if (vehiculo instanceof Auto) {
            return PEAJE_AUTO;
        } else if (vehiculo instanceof Motocicleta) {
            Motocicleta moto = (Motocicleta) vehiculo;
            return moto.esAltaCilindrada() ? PEAJE_ALTA_CILINDRADA : PEAJE_MOTO;
        } else if (vehiculo != null) {
            return PEAJE_OTRO_VEHICULO;
        }
        return 0;
    }
}
