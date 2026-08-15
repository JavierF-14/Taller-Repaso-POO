public class Automovil extends Vehiculo {

    private int numeroPuertas;
    private String tipoCombustible;

    // Constructor vacío
    public Automovil() {
    }

    // Constructor con todos los parámetros
    public Automovil(String placa, String marca, String modelo, int anio,
                     double precioBase, int numeroPuertas, String tipoCombustible) {

        super(placa, marca, modelo, anio, precioBase);

        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;
    }

    // Getters y Setters
    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    // Método propio
    @Override
    public double calcularPrecioFinal() {

        if (tipoCombustible.equalsIgnoreCase("Electrico")
                || tipoCombustible.equalsIgnoreCase("Eléctrico")) {

            return getPrecioBase() * 1.04;
        }

        return getPrecioBase() * 1.08;
    }

    // toString
    @Override
    public String toString() {
        return super.toString() +
                "\nNumero de puertas: " + numeroPuertas +
                "\nTipo de combustible: " + tipoCombustible;
    }
}