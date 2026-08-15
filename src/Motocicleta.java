public class Motocicleta extends Vehiculo {

    private int cilindraje;

    public Motocicleta() {
    }

    public Motocicleta(String placa, String marca, String modelo, int anio,
                       double precioBase, int cilindraje) {

        super(placa, marca, modelo, anio, precioBase);
        this.cilindraje = cilindraje;
    }

    public int getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    @Override
    public double calcularPrecioFinal() {

        double precio = getPrecioBase() * 1.03;

        if (cilindraje > 500) {
            precio += getPrecioBase() * 0.02;
        }

        return precio;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nCilindraje: " + cilindraje + " cc";
    }
}