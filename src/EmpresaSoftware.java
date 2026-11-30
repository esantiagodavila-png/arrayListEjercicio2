import java.util.ArrayList;

public class EmpresaSoftware {

    private String nombre;
    private ArrayList<Proyecto> proyectos;

    public EmpresaSoftware(String nombre) {
        this.nombre = nombre;
        this.proyectos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public boolean agregarProyecto(Proyecto proyecto) {
        if (proyecto == null || buscarProyecto(proyecto.getCodigo()) != null) {
            return false;
        }
        proyectos.add(proyecto);
        return true;
    }

    public boolean eliminarProyecto(String codigo) {
        Proyecto proyecto = buscarProyecto(codigo);
        if (proyecto == null) {
            return false;
        }
        proyectos.remove(proyecto);
        return true;
    }

    public Proyecto buscarProyecto(String codigo) {
        for (Proyecto p : proyectos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    public double calcularPresupuestoTotal() {
        double total = 0;
        for (Proyecto p : proyectos) {
            total += p.getPresupuesto();
        }
        return total;
    }

    public String mostrarProyectos() {
        String resultado = "Empresa: " + nombre + "\n";
        for (Proyecto p : proyectos) {
            resultado += p.mostrarInformacion() + "\n";
        }
        return resultado;
    }

    // Desafío
    public Proyecto obtenerMayorPresupuesto() {
        Proyecto mayor = null;
        for (Proyecto p : proyectos) {
            if (mayor == null || p.getPresupuesto() > mayor.getPresupuesto()) {
                mayor = p;
            }
        }
        return mayor;
    }
}
