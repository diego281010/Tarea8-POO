import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        System.out.print("Nombre del huésped: ");
        String nombre = sc.nextLine();

        System.out.print("Noches: ");
        int noches = sc.nextInt();

        System.out.println("Tipo habitación (1.Simple 2.Suite 3.Familiar): ");
        int tipo = sc.nextInt();

        Habitacion hab = null;

        switch (tipo) {
            case 1:
                hab = new HabitacionSimple("H1", noches);
                break;
            case 2:
                hab = new Suite("H2", noches);
                break;
            case 3:
                System.out.print("Cantidad personas: ");
                int personas = sc.nextInt();
                hab = new HabitacionFamiliar("H3", noches, personas);
                break;
        }

        if (hab != null && hab.verificarDisponibilidad()) {
            double subtotal = hab.calcularHospedaje();
            hab.mostrarDetalle();
            hotel.generarFactura(nombre, hab, subtotal);
        } else {
            System.out.println("No disponible");
        }
    }
}