abstract class Habitacion {
    private String codigo;
    private String tipoHabitacion;
    private double tarifaBase;
    private int numeroNoches;
    private boolean disponible;

    public Habitacion(String codigo, String tipoHabitacion, double tarifaBase, int numeroNoches, boolean disponible) {
        this.codigo = codigo;
        this.tipoHabitacion = tipoHabitacion;
        setNumeroNoches(numeroNoches);
        setTarifaBase(tarifaBase);
        this.disponible = disponible;
    }

    public void setNumeroNoches(int numeroNoches) {
        if (numeroNoches > 0)
            this.numeroNoches = numeroNoches;
        else
            System.out.println("Noches inválidas");
    }

    public void setTarifaBase(double tarifaBase) {
        if (tarifaBase > 0)
            this.tarifaBase = tarifaBase;
        else
            System.out.println("Tarifa inválida");
    }

    public int getNumeroNoches() {
        return numeroNoches;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public String getTipoHabitacion() {
        return tipoHabitacion;
    }

    public boolean verificarDisponibilidad() {
        return disponible;
    }

    public abstract double calcularHospedaje();
    public abstract void mostrarDetalle();
}