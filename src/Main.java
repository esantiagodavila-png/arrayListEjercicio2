public class Main {

    public static void main(String[] args) {

        // Los proyectos se crean ANTES y fuera de la empresa
        Proyecto p1 = new Proyecto("PR01", "App de delivery", "FoodGo", 12000);
        Proyecto p2 = new Proyecto("PR02", "Sistema contable", "Contadores SA", 8500);
        Proyecto p3 = new Proyecto("PR03", "Portal web", "Hotel Andes", 4200);
        Proyecto p4 = new Proyecto("PR04", "ERP de inventario", "Distribuidora Norte", 15000);

        EmpresaSoftware empresa = new EmpresaSoftware("CodeLab");

        // Agregar
        System.out.println("=== Agregar ===");
        System.out.println("Agregar PR01: " + empresa.agregarProyecto(p1));
        System.out.println("Agregar PR02: " + empresa.agregarProyecto(p2));
        System.out.println("Agregar PR03: " + empresa.agregarProyecto(p3));
        System.out.println("Agregar PR04: " + empresa.agregarProyecto(p4));
        System.out.println();
        System.out.println(empresa.mostrarProyectos());

        // Presupuesto total
        System.out.println("Presupuesto total: $" + empresa.calcularPresupuestoTotal());
        System.out.println();

        // Buscar
        System.out.println("=== Buscar ===");
        Proyecto encontrado = empresa.buscarProyecto("PR02");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.mostrarInformacion());
        }
        if (empresa.buscarProyecto("PR99") == null) {
            System.out.println("PR99: no existe (retornó null)");
        }
        System.out.println();

        // Desafío
        System.out.println("=== Desafío ===");
        Proyecto mayor = empresa.obtenerMayorPresupuesto();
        if (mayor != null) {
            System.out.println("Mayor presupuesto: " + mayor.mostrarInformacion());
        }
        System.out.println();

        // Eliminar
        System.out.println("=== Eliminar ===");
        System.out.println("Eliminar PR03: " + empresa.eliminarProyecto("PR03"));
        System.out.println(empresa.mostrarProyectos());
        System.out.println("Presupuesto total: $" + empresa.calcularPresupuestoTotal());

        // Agregación: el proyecto sigue existiendo fuera de la empresa
        System.out.println("PR03 sigue existiendo: " + p3.mostrarInformacion());
    }
}
