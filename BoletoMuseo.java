import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * 
 * Representa un boleto emitido por el museo.
 * Contiene información sobre el precio, número único de boleto
 * y la fecha de emisión.
 * 
 * @author Pamela Cruz
 * @version 1.0
 */
public class BoletoMuseo {

    /** Precio del boleto */
    private double precio;

    /** Número único del boleto */
    private int numeroBoleto;

    /** Fecha en la que se emitió el boleto */
    private String fechaEmision;

    /** Contador estático para asignar números únicos a cada boleto */
    private static int contador = 0;

    /**
     * Constructor de la clase BoletoMuseo.
     * Asigna un precio y genera automáticamente el número y la fecha de emisión.
     *
     * @param precio precio del boleto
     */
    public BoletoMuseo(double precio) {
        this.precio = precio;
        contador++;
        this.numeroBoleto = contador;
        this.fechaEmision = establecerFechaEmisionBoleto();
    }

    /**
     * Establece la fecha de emisión del boleto en formato "yyyy-MM-dd".
     *
     * @return la fecha de emisión como cadena
     */
    private String establecerFechaEmisionBoleto() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }

    /**
     * Obtiene el número total de boletos emitidos hasta el momento.
     *
     * @return el contador de boletos
     */
    public static int getContador() {
        return contador;
    }

    /**
     * Obtiene el número único de este boleto.
     *
     * @return número del boleto
     */
    public int getNumeroBoleto() {
        return numeroBoleto;
    }

    /**
     * Obtiene el precio de este boleto.
     *
     * @return precio del boleto
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Retorna una representación en texto del boleto.
     *
     * @return cadena con el número, precio y fecha de emisión del boleto
     */
    public String toString() {
        String msg = "BoletoMuseo\n";
        msg += " Numero: " + numeroBoleto + "\n";
        msg += " Precio: " + precio + "\n";
        msg += " Fecha Emision: " + fechaEmision;
        return msg;
    }
}
