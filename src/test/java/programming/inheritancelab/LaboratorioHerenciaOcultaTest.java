package programming.inheritancelab;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas ocultas para calificar: valores límite, datos inválidos, null y referencias Vehiculo.
 * Se copian en src/test/java del proyecto del estudiante.
 */
class LaboratorioHerenciaOcultaTest {

    private static final double DELTA = 1e-9;

    // Parte A

    @Test
    @DisplayName("A1. Un año menor que 1900 se guarda como 1900; 1900 se conserva")
    void limiteDelAnio() {
        assertEquals(1900, new Vehiculo("AAA-0001", "Ford", 1899).getAnio());
        assertEquals(1900, new Vehiculo("AAA-0002", "Ford", 1900).getAnio());
        assertEquals(1900, new Vehiculo("AAA-0003", "Ford", -5).getAnio());
    }

    @Test
    @DisplayName("A3. Las subclases validan el año en Vehiculo, con super(...)")
    void subclasesUsanValidacionDeSuper() {
        assertEquals(1900, new Auto("PBA-1234", "Kia", 1500, 4).getAnio());
        assertEquals("PBA-1234 Kia (1900), 4 puertas", new Auto("PBA-1234", "Kia", 1500, 4).describir());
        assertEquals(1900, new Motocicleta("IB-567A", "Suzuki", 0, 650).getAnio());
    }

    @Test
    @DisplayName("A3. Puertas fuera de 2 a 5 se guardan como 4; los límites se conservan")
    void limitesDePuertas() {
        assertEquals(2, new Auto("P-1", "Kia", 2022, 2).getPuertas());
        assertEquals(5, new Auto("P-2", "Kia", 2022, 5).getPuertas());
        assertEquals(4, new Auto("P-3", "Kia", 2022, 1).getPuertas());
        assertEquals(4, new Auto("P-4", "Kia", 2022, 6).getPuertas());
        assertEquals(4, new Auto("P-5", "Kia", 2022, -3).getPuertas());
    }

    @Test
    @DisplayName("A5. Una cilindrada menor que 50 se guarda como 50")
    void limitesDeCilindrada() {
        assertEquals(50, new Motocicleta("M-1", "Honda", 2021, 49).getCilindradaCc());
        assertEquals(50, new Motocicleta("M-2", "Honda", 2021, 0).getCilindradaCc());
        assertEquals(50, new Motocicleta("M-3", "Honda", 2021, 50).getCilindradaCc());
    }

    @Test
    @DisplayName("A6. 250 cc no es alta cilindrada; 251 cc sí")
    void limiteDeAltaCilindrada() {
        assertFalse(new Motocicleta("M-1", "Honda", 2021, 250).esAltaCilindrada());
        assertTrue(new Motocicleta("M-2", "Honda", 2021, 251).esAltaCilindrada());
    }

    @Test
    @DisplayName("A4 y A7. Con una referencia Vehiculo se ejecuta el describir() del objeto real")
    void describirConReferenciaVehiculo() {
        Vehiculo auto = new Auto("PBA-1234", "Kia", 2022, 3);
        Vehiculo moto = new Motocicleta("IB-567A", "Suzuki", 2019, 125);
        assertEquals("PBA-1234 Kia (2022), 3 puertas", auto.describir());
        assertEquals("IB-567A Suzuki (2019), 125 cc", moto.describir());
    }

    // Parte B

    @Test
    @DisplayName("B. Con null: esAuto false, obtenerPuertas 0, calcularPeaje 0, sin excepciones")
    void herramientasConNull() {
        assertDoesNotThrow(() -> HerramientasVehiculo.obtenerPuertas(null));
        assertFalse(HerramientasVehiculo.esAuto(null));
        assertEquals(0, HerramientasVehiculo.obtenerPuertas(null));
        assertEquals(0.0, HerramientasVehiculo.calcularPeaje(null), DELTA);
        assertEquals("ninguno", HerramientasVehiculo.obtenerTipo(null));
    }

    @Test
    @DisplayName("B2. obtenerPuertas con otro vehículo y con puertas validadas")
    void obtenerPuertasEnLosBordes() {
        assertEquals(0, HerramientasVehiculo.obtenerPuertas(new Vehiculo("GTR-0099", "Hino", 2015)));
        assertEquals(4, HerramientasVehiculo.obtenerPuertas(new Auto("P-1", "Kia", 2022, 7)));
        assertEquals(5, HerramientasVehiculo.obtenerPuertas(new Auto("P-2", "Kia", 2022, 5)));
    }

    @Test
    @DisplayName("B3. Peaje de motos en el límite de 250 cc")
    void limitesDelPeaje() {
        assertEquals(0.50, HerramientasVehiculo.calcularPeaje(new Motocicleta("M-1", "Honda", 2021, 250)), DELTA);
        assertEquals(0.75, HerramientasVehiculo.calcularPeaje(new Motocicleta("M-2", "Honda", 2021, 251)), DELTA);
        assertEquals(1.00, HerramientasVehiculo.calcularPeaje(new Auto("P-1", "Kia", 2022, 2)), DELTA);
    }

    @Test
    @DisplayName("B. obtenerTipo sigue igual")
    void obtenerTipo() {
        assertEquals("auto", HerramientasVehiculo.obtenerTipo(new Auto("P-1", "Kia", 2022, 4)));
        assertEquals("moto", HerramientasVehiculo.obtenerTipo(new Motocicleta("M-1", "Honda", 2021, 125)));
        assertEquals("vehículo", HerramientasVehiculo.obtenerTipo(new Vehiculo("GTR-0099", "Hino", 2015)));
    }

    // Parte C

    @Test
    @DisplayName("C1. Días menores que 1 se guardan como 1")
    void limiteDeDias() {
        Vehiculo auto = new Auto("PBA-1234", "Kia", 2022, 4);
        assertEquals(1, new Alquiler(auto, 0).getDias());
        assertEquals(1, new Alquiler(auto, -3).getDias());
        assertEquals(40.00, new Alquiler(auto, 0).calcularCosto(), DELTA);
    }

    @Test
    @DisplayName("C3. 6 días sin descuento; 7 y 10 días con 10 % de descuento")
    void limiteDelDescuento() {
        assertEquals(240.00, new Alquiler(new Auto("P-1", "Kia", 2022, 4), 6).calcularCosto(), DELTA);
        assertEquals(220.50, new Alquiler(new Motocicleta("M-1", "Suzuki", 2019, 650), 7).calcularCosto(), DELTA);
        assertEquals(450.00, new Alquiler(new Vehiculo("GTR-0099", "Hino", 2015), 10).calcularCosto(), DELTA);
        assertEquals(75.00, new Alquiler(new Motocicleta("M-2", "Honda", 2021, 250), 3).calcularCosto(), DELTA);
    }

    @Test
    @DisplayName("C2 y C3. Sin vehículo (null): tarifa 0 y costo 0, sin excepciones")
    void alquilerSinVehiculo() {
        Alquiler alquiler = new Alquiler(null, 5);
        assertNull(alquiler.getVehiculo());
        assertEquals(0.0, alquiler.calcularTarifaDiaria(), DELTA);
        assertEquals(0.0, alquiler.calcularCosto(), DELTA);
    }
}
