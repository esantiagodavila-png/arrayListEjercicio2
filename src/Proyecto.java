public class Proyecto {

    private String codigo;
    private String nombre;
    private String cliente;
    private double presupuesto;

    public Proyecto(String codigo, String nombre, String cliente, double presupuesto) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cliente = cliente;
        this.presupuesto = presupuesto;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCliente() {
        return cliente;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public String mostrarInformacion() {
        return codigo + " - " + nombre + " - Cliente: " + cliente + " - $" + presupuesto;
    }
}

