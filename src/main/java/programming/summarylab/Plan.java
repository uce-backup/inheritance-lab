package programming.summarylab;

/**
 * Plan del gimnasio. Cada constante guarda su nombre para mostrar, su precio mensual (en dólares) y el
 * máximo de visitas al mes. Las constantes ya están: declara los atributos y completa el constructor y
 * los métodos.
 */
public enum Plan {
    BASICO("Básico", 20.00, 8),
    ESTANDAR("Estándar", 30.00, 16),
    PREMIUM("Premium", 45.00, 30);

    // TODO: declara los atributos private final etiqueta, precioMensual y maxVisitas.

    Plan(String etiqueta, double precioMensual, int maxVisitas) {
        // TODO: guarda cada parámetro en su atributo.
    }

    /** B1. El nombre para mostrar: "Básico", "Estándar" o "Premium". */
    public String getEtiqueta() {
        return null; // TODO
    }

    /** B1. El precio mensual en dólares. */
    public double getPrecioMensual() {
        return 0; // TODO
    }

    /** B1. El máximo de visitas al mes. */
    public int getMaxVisitas() {
        return 0; // TODO
    }

    /** B2. Cuánto cuesta cada visita si se usan todas: precio mensual / máximo de visitas (BASICO → 2.5). */
    public double calcularPrecioPorVisita() {
        return 0; // TODO
    }
}
