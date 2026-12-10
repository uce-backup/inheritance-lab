package programming.inheritancelab;

/**
 * Parte C. Un alquiler TIENE UN vehículo (composición) y cobra según el tipo real de ese vehículo.
 */
public class Alquiler {

    /** Tarifas por día, en dólares. */
    private static final double TARIFA_DIARIA_AUTO = 40.00;
    private static final double TARIFA_DIARIA_MOTO = 25.00;
    private static final double TARIFA_DIARIA_ALTA_CILINDRADA = 35.00;
    private static final double TARIFA_DIARIA_OTRO = 50.00;
    /** Desde DIAS_ALQUILER_SEMANAL días se descuenta DESCUENTO_SEMANAL del costo. */
    private static final int DIAS_ALQUILER_SEMANAL = 7;
    private static final double DESCUENTO_SEMANAL = 0.10;
    /** Días mínimos de un alquiler. */
    private static final int DIAS_MINIMOS = 1;

    private Vehiculo vehiculo;               // tiene-un Vehiculo (Auto, Motocicleta u otro)
    private int dias;

    /** C1. Guarda el vehículo y los días; si dias es menor que DIAS_MINIMOS, guarda DIAS_MINIMOS. */
    public Alquiler(Vehiculo vehiculo, int dias) {
        this.vehiculo = vehiculo;
        this.dias = dias >= DIAS_MINIMOS ? dias : DIAS_MINIMOS;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public int getDias() {
        return dias;
    }

    /** C2. Tarifa por día según el tipo real del vehículo; 0 si no hay vehículo. */
    public double calcularTarifaDiaria() {
        if (vehiculo instanceof Auto) {
            return TARIFA_DIARIA_AUTO;
        } else if (vehiculo instanceof Motocicleta) {
            Motocicleta moto = (Motocicleta) vehiculo;
            return moto.esAltaCilindrada() ? TARIFA_DIARIA_ALTA_CILINDRADA : TARIFA_DIARIA_MOTO;
        } else if (vehiculo != null) {
            return TARIFA_DIARIA_OTRO;
        }
        return 0;
    }

    /** C3. Tarifa por día × días, con el descuento semanal desde DIAS_ALQUILER_SEMANAL días. */
    public double calcularCosto() {
        double costoBase = calcularTarifaDiaria() * dias;
        return dias >= DIAS_ALQUILER_SEMANAL ? costoBase * (1 - DESCUENTO_SEMANAL) : costoBase;
    }
}
