public class TiendaCafe {
    public static void main(String[] args) {
        Cafe c1 = new Cafe("Café de Nariño", "Nariño", 45000.0, 10.5f);
        Cafe c2 = new Cafe("Café de Antioquia", "Antioquia", 42000.0, 7.25f);
        Cafe c3 = new Cafe("Café del Huila", "Huila", 48000.0, 5.0f);

        System.out.println("INVENTARIO INICIAL:");
        c1.mostrarInformacion();
        System.out.printf("Precio total: %.2f COP\n\n", c1.calcularPrecioTotal());

        c2.mostrarInformacion();
        System.out.printf("Precio total: %.2f COP\n\n", c2.calcularPrecioTotal());

        c3.mostrarInformacion();
        System.out.printf("Precio total: %.2f COP\n\n", c3.calcularPrecioTotal());

        // Actualizar cantidad de uno de los cafés
        System.out.println("Actualizando cantidad de 'Café de Antioquia' a 10.0 kg...");
        c2.actualizarCantidad(10.0f);
        c2.mostrarInformacion();
        System.out.printf("Precio total actualizado: %.2f COP\n\n", c2.calcularPrecioTotal());

        // Ejemplo del método aplicarDescuento (para la rama 'mejoras')
        System.out.println("Aplicando descuento 10% a 'Café del Huila'...");
        c3.aplicarDescuento(10.0);
        c3.mostrarInformacion();
        System.out.printf("Precio total con descuento: %.2f COP\n", c3.calcularPrecioTotal());
    }
}
