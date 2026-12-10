package programming.inheritancelab;

/**
 * Parte A. Una moto ES UN vehículo con una cilindrada (en centímetros cúbicos).
 */
public class Motocicleta extends Vehiculo {

    /** Cilindrada mínima: una menor se guarda como esta. */
    private static final int CILINDRADA_MINIMA_CC = 50;
    /** Desde aquí (sin incluirlo) una moto es de alta cilindrada. */
    private static final int ALTA_CILINDRADA_CC = 250;

    private int cilindradaCc;

    public Motocicleta(String placa, String marca, int anio, int cilindradaCc) {
        super(placa, marca, anio);
        this.cilindradaCc = cilindradaCc >= CILINDRADA_MINIMA_CC ? cilindradaCc : CILINDRADA_MINIMA_CC;
    }

    public int getCilindradaCc() {
        return cilindradaCc;
    }

    /** true si la cilindrada es mayor que ALTA_CILINDRADA_CC (250 cc). */
    public boolean esAltaCilindrada() {
        return cilindradaCc > ALTA_CILINDRADA_CC;
    }

    /** Ejemplo: "IB-567A Suzuki (2019), 650 cc". */
    @Override
    public String describir() {
        return super.describir() + ", " + cilindradaCc + " cc";
    }
}
