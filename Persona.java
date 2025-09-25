/**
 * Representa a una persona que puede adquirir un boleto del museo.
 * Contiene información sobre su nombre, identificación y el boleto asignado.
 * 
 * @author Pamela Cruz
 * @version 1.0
 */
public class Persona {

    /** Nombre de la persona */
    private String nombre;

    /** Identificación de la persona */
    private String identificacion;

    /** Boleto que ha sido asignado a la persona */
    private BoletoMuseo miBoleto;

    /**
     * Constructor de la clase Persona.
     *
     * @param nombre nombre de la persona
     * @param ident identificación de la persona
     */
    public Persona(String nombre, String ident) {
        this(nombre);
        identificacion = ident;
    }

    /**
     * Constructor alternativo de la clase Persona.
     *
     * @param nombre nombre de la persona
     */
    public Persona(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Establece la identificación de la persona.
     *
     * @param pIdentificacion nueva identificación
     */
    public void setIdentificacion(String pIdentificacion) {
        identificacion = pIdentificacion;
    }

    /**
     * Asigna un boleto a la persona.
     *
     * @param pMiBoleto boleto a asignar
     */
    public void asignarBoleto(BoletoMuseo pMiBoleto) {
        miBoleto = pMiBoleto;
    }

    /**
     * Consulta el número del boleto asignado.
     *
     * @return número del boleto
     */
    public int consultarMiNumeroDeBoleto() {
        return miBoleto.getNumeroBoleto();
    }

    /**
     * Retorna una representación en texto de la persona.
     * incluyendo su boleto si tiene uno asignado.
     *  
     * @return información de la persona como cadena
     */
    public String toString() {
        String msg = "Persona\n";
        msg += " Nombre: " + nombre + "\n";
        msg += " Identificacion: " + identificacion + "\n";
        if (miBoleto != null) {
            msg += " Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n";
        } else {
            msg += " Boleto asignado: (ninguno)\n";
        }
        return msg;
    }
}


 
 