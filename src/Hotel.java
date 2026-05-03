public class Hotel {

    public double calcularPago(double subtotal) {
        return subtotal;
    }

    public double calcularPago(double subtotal, double descuento) {
        return subtotal - descuento;
    }

    public void generarFactura(String nombre, Habitacion hab, double subtotal) {

        double descuento = 0;
        if (hab.getNumeroNoches() > 5) {
            descuento = subtotal * 0.10;
        }

        double iva = subtotal * 0.15;
        double total = subtotal - descuento + iva;

        System.out.println("\n===== FACTURA =====");
        System.out.println("Huésped: " + nombre);
        System.out.println("Tipo: " + hab.getTipoHabitacion());
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Descuento: $" + descuento);
        System.out.println("IVA: $" + iva);
        System.out.println("TOTAL: $" + total);
    }
}