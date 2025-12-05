public class Cafe {
    private String nombre;
    private String region;
    private double precioPorKilo;
    private float cantidadEnKilos;

    public Cafe(String nombre, String region, double precioPorKilo, float cantidadEnKilos) {
        this.nombre = nombre;
        this.region = region;
        this.precioPorKilo = precioPorKilo;
        this.cantidadEnKilos = cantidadEnKilos;
    }

    public void mostrarInformacion() {
        System.out.println("------------------------------");
        System.out.println("Nombre: " + nombre);
        System.out.println("Región: " + region);
        System.out.printf("Precio por kilo: %.2f COP\n", precioPorKilo);
        System.out.printf("Cantidad disponible: %.2f kg\n", cantidadEnKilos);
        System.out.println("------------------------------");
    }

    public double calcularPrecioTotal() {
        return precioPorKilo * cantidadEnKilos;
    }

    public void actualizarCantidad(float nuevaCantidad) {
        this.cantidadEnKilos = nuevaCantidad;
    }

    public void aplicarDescuento(double porcentaje) {
        if (porcentaje <= 0) return;
        if (porcentaje >= 100) {
            this.precioPorKilo = 0.0;
            return;
        }
        this.precioPorKilo = this.precioPorKilo * (1 - porcentaje / 100.0);
    }
}
