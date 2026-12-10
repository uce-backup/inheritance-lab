package programming.inheritancelab;

/**
 * Parte A. Superclase de la jerarquía: lo que tienen todos los vehículos.
 */
public class Vehiculo {

    /** Año mínimo del modelo: un año menor se guarda como este. */
    private static final int ANIO_MINIMO = 1900;

    private String placa;
    private String marca;
    private int anio;

    public Vehiculo(String placa, String marca, int anio) {
        this.placa = placa;
        this.marca = marca;
        this.anio = anio >= ANIO_MINIMO ? anio : ANIO_MINIMO;
    }

    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public int getAnio() {
        return anio;
    }

    /** Ejemplo: "GTR-0099 Hino (2015)". */
    public String describir() {
        return placa + " " + marca + " (" + anio + ")";
    }
}
