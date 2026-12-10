package programming.summarylab;

/**
 * Casillero numerado del gimnasio. Lo usa a lo sumo un socio: guarda la referencia a ese socio, o
 * null si está libre.
 *
 * Declara los atributos que pide el README y completa el constructor y cada método.
 */
public class Casillero {

    // TODO: declara los atributos private numero y socio (null si el casillero está libre).

    /** B9. Crea un casillero libre con ese número. */
    public Casillero(int numero) {
        // TODO
    }

    public int getNumero() {
        return 0; // TODO
    }

    /** B9. El socio que usa el casillero, o null si está libre. */
    public Socio getSocio() {
        return null; // TODO
    }

    /** B9. true si nadie usa el casillero. */
    public boolean estaLibre() {
        return false; // TODO
    }

    /**
     * B10. Si el casillero está libre y nuevoSocio no es null, guarda la referencia al socio y devuelve
     * true. En otro caso no cambia nada y devuelve false.
     */
    public boolean asignar(Socio nuevoSocio) {
        return false; // TODO
    }

    /**
     * B11. Devuelve el socio que usaba el casillero y lo deja libre (null). Si ya estaba libre,
     * devuelve null.
     */
    public Socio liberar() {
        return null; // TODO
    }

    /** B9 y B10. "Casillero 12: libre" o "Casillero 12: Ana". */
    public String describir() {
        return null; // TODO
    }
}
