package programming.summarylab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Locale;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas visibles del laboratorio. No las modifiques: el docente califica con estas y con otras
 * pruebas adicionales.
 */
class ResumenLabTest {

    /** Margen para comparar números reales. */
    private static final double MARGEN = 1e-9;

    @BeforeAll
    static void usarPuntoDecimal() {
        // String.format usa la configuración regional del equipo: así sale punto decimal en cualquiera
        Locale.setDefault(Locale.ROOT);
    }

    private static Socio ana() {
        return new Socio("Ana", Plan.ESTANDAR);
    }

    // Parte B: Plan

    @Test
    @DisplayName("B1. Plan: etiqueta, precio mensual y máximo de visitas")
    void datosDelPlan() {
        assertEquals("Básico", Plan.BASICO.getEtiqueta());
        assertEquals("Estándar", Plan.ESTANDAR.getEtiqueta());
        assertEquals(30.00, Plan.ESTANDAR.getPrecioMensual(), MARGEN);
        assertEquals(30, Plan.PREMIUM.getMaxVisitas());
    }

    @Test
    @DisplayName("B2. Plan: precio por visita")
    void calcularPrecioPorVisita() {
        assertEquals(2.5, Plan.BASICO.calcularPrecioPorVisita(), MARGEN);
        assertEquals(1.5, Plan.PREMIUM.calcularPrecioPorVisita(), MARGEN);
    }

    // Parte B: Socio

    @Test
    @DisplayName("B3. El constructor guarda nombre y plan, y empieza con 0 visitas")
    void constructorDelSocio() {
        Socio socio = ana();
        assertEquals("Ana", socio.getNombre());
        assertSame(Plan.ESTANDAR, socio.getPlan());
        assertEquals(0, socio.getVisitasDelMes());
    }

    @Test
    @DisplayName("B4. registrarVisita suma una visita y devuelve true")
    void registrarVisita() {
        Socio socio = ana();
        assertTrue(socio.registrarVisita());
        assertTrue(socio.registrarVisita());
        assertEquals(2, socio.getVisitasDelMes());
    }

    @Test
    @DisplayName("B5. calcularVisitasRestantes: máximo del plan menos visitas")
    void calcularVisitasRestantes() {
        Socio socio = ana();
        assertEquals(16, socio.calcularVisitasRestantes());
        socio.registrarVisita();
        assertEquals(15, socio.calcularVisitasRestantes());
    }

    @Test
    @DisplayName("B6. cambiarPlan cambia el plan y no toca las visitas")
    void cambiarPlan() {
        Socio socio = ana();
        socio.registrarVisita();
        assertTrue(socio.cambiarPlan(Plan.PREMIUM));
        assertSame(Plan.PREMIUM, socio.getPlan());
        assertEquals(1, socio.getVisitasDelMes());
        assertEquals(29, socio.calcularVisitasRestantes());
    }

    @Test
    @DisplayName("B7. empezarMesNuevo deja las visitas en 0")
    void empezarMesNuevo() {
        Socio socio = ana();
        socio.registrarVisita();
        socio.registrarVisita();
        socio.empezarMesNuevo();
        assertEquals(0, socio.getVisitasDelMes());
        assertEquals(16, socio.calcularVisitasRestantes());
    }

    @Test
    @DisplayName("B8. Descripción del socio")
    void describirSocio() {
        Socio socio = ana();
        socio.registrarVisita();
        socio.registrarVisita();
        socio.registrarVisita();
        assertEquals("Ana · Estándar · 3/16 visitas", socio.describir());
    }

    // Parte B: Casillero

    @Test
    @DisplayName("B9. Un casillero nuevo está libre")
    void casilleroNuevoEstaLibre() {
        Casillero casillero = new Casillero(12);
        assertEquals(12, casillero.getNumero());
        assertTrue(casillero.estaLibre());
        assertNull(casillero.getSocio());
        assertEquals("Casillero 12: libre", casillero.describir());
    }

    @Test
    @DisplayName("B10. asignar guarda la referencia al socio")
    void asignar() {
        Casillero casillero = new Casillero(12);
        Socio socio = ana();
        assertTrue(casillero.asignar(socio));
        assertSame(socio, casillero.getSocio());
        assertFalse(casillero.estaLibre());
        assertEquals("Casillero 12: Ana", casillero.describir());
    }

    @Test
    @DisplayName("B11. liberar devuelve el mismo socio y deja el casillero libre")
    void liberar() {
        Casillero casillero = new Casillero(12);
        Socio socio = ana();
        casillero.asignar(socio);
        assertSame(socio, casillero.liberar());
        assertTrue(casillero.estaLibre());
        assertNull(casillero.getSocio());
    }

    // Parte C: selección

    @Test
    @DisplayName("C1. if: precio con descuento de estudiante")
    void calcularPrecioEstudiante() {
        assertEquals(18.0, EjemplosControlFlujo.calcularPrecioEstudiante(20.0, true), MARGEN);
        assertEquals(20.0, EjemplosControlFlujo.calcularPrecioEstudiante(20.0, false), MARGEN);
    }

    @Test
    @DisplayName("C2. if-else: par o impar")
    void obtenerParidad() {
        assertEquals("impar", EjemplosControlFlujo.obtenerParidad(7));
        assertEquals("par", EjemplosControlFlujo.obtenerParidad(0));
        assertEquals("impar", EjemplosControlFlujo.obtenerParidad(-3));
    }

    @Test
    @DisplayName("C3. if – else if – else: grupo de edad")
    void obtenerGrupoEdad() {
        assertEquals("niño", EjemplosControlFlujo.obtenerGrupoEdad(8));
        assertEquals("adolescente", EjemplosControlFlujo.obtenerGrupoEdad(15));
        assertEquals("adulto", EjemplosControlFlujo.obtenerGrupoEdad(30));
    }

    // Parte C: bucles

    @Test
    @DisplayName("C4. while: cuántas veces se divide para 2 hasta llegar a 1")
    void contarMitades() {
        assertEquals(4, EjemplosControlFlujo.contarMitades(16));
        assertEquals(3, EjemplosControlFlujo.contarMitades(10));
        assertEquals(0, EjemplosControlFlujo.contarMitades(1));
    }

    @Test
    @DisplayName("C5. do-while: cuántos dígitos tiene un número")
    void contarDigitos() {
        assertEquals(4, EjemplosControlFlujo.contarDigitos(2025));
        assertEquals(1, EjemplosControlFlujo.contarDigitos(0));
        assertEquals(2, EjemplosControlFlujo.contarDigitos(-37));
    }

    @Test
    @DisplayName("C6. for: suma de 1 hasta el límite")
    void sumarHasta() {
        assertEquals(15, EjemplosControlFlujo.sumarHasta(5));
        assertEquals(1, EjemplosControlFlujo.sumarHasta(1));
        assertEquals(0, EjemplosControlFlujo.sumarHasta(0));
    }

    @Test
    @DisplayName("C7. for-each: cuántas vocales tiene un texto")
    void contarVocales() {
        assertEquals(3, EjemplosControlFlujo.contarVocales("Programar"));
        assertEquals(5, EjemplosControlFlujo.contarVocales("AEIOU"));
        assertEquals(0, EjemplosControlFlujo.contarVocales(""));
    }

    // Parte C: formato

    @Test
    @DisplayName("C8. Formato de dinero con dos decimales")
    void formatearDinero() {
        assertEquals("$12.50", EjemplosControlFlujo.formatearDinero(12.5));
        assertEquals("$3.00", EjemplosControlFlujo.formatearDinero(3));
    }

    @Test
    @DisplayName("C9. Formato de hora con dos dígitos")
    void formatearHora() {
        assertEquals("07:05", EjemplosControlFlujo.formatearHora(7, 5));
        assertEquals("12:30", EjemplosControlFlujo.formatearHora(12, 30));
    }

    @Test
    @DisplayName("C10. Fila de una tabla con anchos fijos")
    void formatearFila() {
        assertEquals("Cuaderno      3    1.25", EjemplosControlFlujo.formatearFila("Cuaderno", 3, 1.25));
    }
}
