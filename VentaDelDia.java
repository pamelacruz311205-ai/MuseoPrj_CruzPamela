import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa las ventas realizadas en un día específico.
 * Permite registrar boletos vendidos y calcular el total de ventas.
 * 
 * @author Pamela Cruz
 * @version 1.0
 */
public class VentaDelDia {

    /** Fecha en la que se realizaron las ventas */
    private String fechaDeLaVenta;

    /** Lista de boletos vendidos en el día */
    private List<BoletoMuseo> boletosVendidos;

    /**
     * Constructor de la clase VentaDelDia.
     * Inicializa la fecha de la venta y la lista de boletos vendidos.
     */
    public VentaDelDia() {
        fechaDeLaVenta = establecerFechaDeLaVenta();
        boletosVendidos = new ArrayList<>();
    }

    /**
     * Registra un boleto vendido.
     *
     * @param boleto boleto a registrar
     */
    public void registrarVentaBoleto(BoletoMuseo boleto) {
        boletosVendidos.add(boleto);
    }

    /**
     * Calcula el monto total de las ventas del día.
     *
     * @return total de ventas como número decimal
     */
    public double calcularTotalVentaDelDia() {
        double total = 0.0;
        for (BoletoMuseo b : boletosVendidos) {
            total += b.getPrecio();
        }
        return total;
    }

    /**
     * Establece la fecha actual como la fecha de la venta.
     *
     * @return fecha de la venta en formato "yyyy-MM-dd"
     */
    private String establecerFechaDeLaVenta() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }

    /**
     * Retorna una representación en texto de la venta del día.
     * mostrando fecha, cantidad de boletos, detalle y total.
     *
     * @return cadena con el detalle de la venta del día
     */
    public String toString() {
        String msg = "VentaDelDia\n";
        msg += " Fecha: " + fechaDeLaVenta + "\n";
        msg += " Cantidad de boletos: " + boletosVendidos.size() + "\n";
        msg += " Detalle:\n";
        for (BoletoMuseo b : boletosVendidos) {
            msg += " - Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n";
        }
        msg += " Total: " + calcularTotalVentaDelDia();
        return msg;
    }
}

 
 