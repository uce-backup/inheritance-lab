package programming.inheritancelab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas visibles del laboratorio. No las modifiques: el docente califica con estas y con otras
 * pruebas adicionales.
 */
class LaboratorioHerenciaTest {

    private static final double DELTA = 1e-9;

    // Parte A

    @Test
    @DisplayName("A1. Vehiculo guarda placa, marca y año")
    void vehiculoGuardaDatos() {
        Vehiculo camion = new Vehiculo("GTR-0099", "Hino", 2015);
        assertEquals("GTR-0099", camion.getPlaca());
        assertEquals("Hino", camion.getMarca());
        assertEquals(2015, camion.getAnio());
    }

    @Test
    @DisplayName("A2. Vehiculo se describe con placa, marca y año")
    void vehiculoDescribir() {
        assertEquals("GTR-0099 Hino (2015)", new Vehiculo("GTR-0099", "Hino", 2015).describir());
    }

    @Test
    @DisplayName("A3. Auto es un Vehiculo: hereda los getters y guarda las puertas")
    void autoHeredaYGuardaPuertas() {
        Auto auto = new Auto("PBA-1234", "Kia", 2022, 4);
        Vehiculo vehiculo = auto;                    // upcasting
        assertEquals("PBA-1234", vehiculo.getPlaca());
        assertEquals("Kia", vehiculo.getMarca());
        assertEquals(2022, vehiculo.getAnio());
        assertEquals(4, auto.getPuertas());
    }

    @Test
    @DisplayName("A4. Auto agrega las puertas a la descripción de Vehiculo")
    void autoDescribir() {
        assertEquals("PBA-1234 Kia (2022), 4 puertas", new Auto("PBA-1234", "Kia", 2022, 4).describir());
    }

    @Test
    @DisplayName("A5. Motocicleta es un Vehiculo y guarda la cilindrada")
    void motocicletaGuardaCilindrada() {
        Motocicleta moto = new Motocicleta("IB-567A", "Suzuki", 2019, 650);
        assertEquals("IB-567A", moto.getPlaca());
        assertEquals(2019, moto.getAnio());
        assertEquals(650, moto.getCilindradaCc());
    }

    @Test
    @DisplayName("A6. Una moto de 650 cc es de alta cilindrada; una de 125 cc, no")
    void altaCilindrada() {
        assertTrue(new Motocicleta("IB-567A", "Suzuki", 2019, 650).esAltaCilindrada());
        assertFalse(new Motocicleta("JC-120B", "Honda", 2021, 125).esAltaCilindrada());
    }

    @Test
    @DisplayName("A7. Motocicleta agrega la cilindrada a la descripción de Vehiculo")
    void motocicletaDescribir() {
        assertEquals("IB-567A Suzuki (2019), 650 cc",
                new Motocicleta("IB-567A", "Suzuki", 2019, 650).describir());
    }

    // Parte B

    @Test
    @DisplayName("B1. esAuto reconoce el tipo real detrás de una referencia Vehiculo")
    void esAuto() {
        Vehiculo auto = new Auto("PBA-1234", "Kia", 2022, 4);
        Vehiculo moto = new Motocicleta("IB-567A", "Suzuki", 2019, 650);
        assertTrue(HerramientasVehiculo.esAuto(auto));
        assertFalse(HerramientasVehiculo.esAuto(moto));
        assertFalse(HerramientasVehiculo.esAuto(new Vehiculo("GTR-0099", "Hino", 2015)));
    }

    @Test
    @DisplayName("B2. obtenerPuertas devuelve las puertas de un auto y 0 para una moto")
    void obtenerPuertas() {
        Vehiculo auto = new Auto("PCD-5678", "Chevrolet", 2018, 2);
        Vehiculo moto = new Motocicleta("IB-567A", "Suzuki", 2019, 650);
        assertEquals(2, HerramientasVehiculo.obtenerPuertas(auto));
        assertEquals(0, HerramientasVehiculo.obtenerPuertas(moto));
    }

    @Test
    @DisplayName("B3. Peaje de un auto, una moto, una moto de alta cilindrada y otro vehículo")
    void calcularPeaje() {
        assertEquals(1.00, HerramientasVehiculo.calcularPeaje(new Auto("PBA-1234", "Kia", 2022, 4)), DELTA);
        assertEquals(0.50, HerramientasVehiculo.calcularPeaje(new Motocicleta("JC-120B", "Honda", 2021, 125)),
                DELTA);
        assertEquals(0.75, HerramientasVehiculo.calcularPeaje(new Motocicleta("IB-567A", "Suzuki", 2019, 650)),
                DELTA);
        assertEquals(2.00, HerramientasVehiculo.calcularPeaje(new Vehiculo("GTR-0099", "Hino", 2015)), DELTA);
    }

    // Parte C

    @Test
    @DisplayName("C1. Alquiler guarda el mismo objeto Vehiculo y los días")
    void alquilerGuardaVehiculo() {
        Vehiculo auto = new Auto("PBA-1234", "Kia", 2022, 4);
        Alquiler alquiler = new Alquiler(auto, 3);
        assertSame(auto, alquiler.getVehiculo());
        assertEquals(3, alquiler.getDias());
    }

    @Test
    @DisplayName("C2. Tarifa por día según el tipo real del vehículo")
    void calcularTarifaDiaria() {
        assertEquals(40.00, new Alquiler(new Auto("PBA-1234", "Kia", 2022, 4), 1).calcularTarifaDiaria(), DELTA);
        assertEquals(25.00, new Alquiler(new Motocicleta("JC-120B", "Honda", 2021, 125), 1).calcularTarifaDiaria(),
                DELTA);
        assertEquals(35.00, new Alquiler(new Motocicleta("IB-567A", "Suzuki", 2019, 650), 1).calcularTarifaDiaria(),
                DELTA);
        assertEquals(50.00, new Alquiler(new Vehiculo("GTR-0099", "Hino", 2015), 1).calcularTarifaDiaria(), DELTA);
    }

    @Test
    @DisplayName("C3. Un auto por 3 días cuesta $120; por 7 días, $252 (10 % de descuento)")
    void calcularCosto() {
        Vehiculo auto = new Auto("PBA-1234", "Kia", 2022, 4);
        assertEquals(120.00, new Alquiler(auto, 3).calcularCosto(), DELTA);
        assertEquals(252.00, new Alquiler(auto, 7).calcularCosto(), DELTA);
    }
}
