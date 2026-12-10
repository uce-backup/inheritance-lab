package programming.inheritancelab;

/**
 * Programa que usa la jerarquía con referencias Vehiculo (instanciación polimórfica) y muestra las
 * conversiones de tipo. Ya está completo: no lo modifiques. Ejecútalo cuando completes las clases.
 */
public class VehiculosApp {

    public static void main(String[] args) {
        final int DIAS_ALQUILER = 3;
        Vehiculo auto = new Auto("PBA-1234", "Kia", 2022, 4);            // upcasting: Auto → Vehiculo
        Vehiculo moto = new Motocicleta("IB-567A", "Suzuki", 2019, 650);
        Vehiculo camion = new Vehiculo("GTR-0099", "Hino", 2015);

        mostrarVehiculo(auto);
        mostrarVehiculo(moto);
        mostrarVehiculo(camion);

        // Downcasting seguro: primero se pregunta con instanceof, después se convierte.
        if (moto instanceof Motocicleta) {
            Motocicleta motoReal = (Motocicleta) moto;
            System.out.println("Cilindrada de la moto: " + motoReal.getCilindradaCc() + " cc");
        }

        Alquiler alquiler = new Alquiler(auto, DIAS_ALQUILER);            // tiene-un Vehiculo
        System.out.printf("Alquiler de %s por %d días: $%.2f%n",
                alquiler.getVehiculo().getPlaca(), alquiler.getDias(), alquiler.calcularCosto());
    }

    /** Acepta cualquier vehículo: Auto, Motocicleta u otro Vehiculo. */
    private static void mostrarVehiculo(Vehiculo vehiculo) {
        System.out.println(vehiculo.describir());                        // la versión del objeto real
        System.out.printf("  Tipo: %s · peaje: $%.2f · puertas: %d%n",
                HerramientasVehiculo.obtenerTipo(vehiculo),
                HerramientasVehiculo.calcularPeaje(vehiculo),
                HerramientasVehiculo.obtenerPuertas(vehiculo));
    }
}
