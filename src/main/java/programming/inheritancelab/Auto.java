package programming.inheritancelab;

/**
 * Parte A. Un auto ES UN vehículo con un número de puertas.
 */
public class Auto extends Vehiculo {

    /** Puertas válidas: de PUERTAS_MINIMAS a PUERTAS_MAXIMAS; fuera de ese rango, PUERTAS_POR_DEFECTO. */
    private static final int PUERTAS_MINIMAS = 2;
    private static final int PUERTAS_MAXIMAS = 5;
    private static final int PUERTAS_POR_DEFECTO = 4;

    private int puertas;

    public Auto(String placa, String marca, int anio, int puertas) {
        super(placa, marca, anio);           // la parte de Vehiculo
        this.puertas = puertas >= PUERTAS_MINIMAS && puertas <= PUERTAS_MAXIMAS
                ? puertas : PUERTAS_POR_DEFECTO;
    }

    public int getPuertas() {
        return puertas;
    }

    /** Ejemplo: "PBA-1234 Kia (2022), 4 puertas". */
    @Override
    public String describir() {
        return super.describir() + ", " + puertas + " puertas";
    }
}
