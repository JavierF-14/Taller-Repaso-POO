import java.time.LocalDate;

public abstract class vehiculo {

    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private double precioBase;

    // Constructor
    public vehiculo(String placa, String marca, String modelo, int anio, double precioBase) {

        this.placa = "";
        this.marca = "";
        this.modelo = "";
        this.anio = 0;
        this.precioBase = 0;

        setPlaca(placa);
        setMarca(marca);
        setModelo(modelo);
        setAnio(anio);
        setPrecioBase(precioBase);
    }

    // Getter y Setter de placa
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa != null && !placa.trim().isEmpty()) {
            this.placa = placa;
        } else {
            System.out.println("Error: la placa no puede estar vacia.");
        }
    }

    // Getter y Setter de marca
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca != null && !marca.trim().isEmpty()) {
            this.marca = marca;
        } else {
            System.out.println("Error: la marca no puede estar vacia.");
        }
    }

    // Getter y Setter de modelo
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo != null && !modelo.trim().isEmpty()) {
            this.modelo = modelo;
        } else {
            System.out.println("Error: el modelo no puede estar vacio.");
        }
    }

    // Getter y Setter de anio
    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        int anioActual = LocalDate.now().getYear();

        if (anio >= 1990 && anio <= anioActual) {
            this.anio = anio;
        } else {
            System.out.println("Error: el año debe estar entre 1990 y "
                    + anioActual + ".");
        }
    }

    // Getter y Setter de precioBase
    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        if (precioBase > 0) {
            this.precioBase = precioBase;
        } else {
            System.out.println("Error: el precio base debe ser mayor a 0.");
        }
    }

    // Metodo abstracto
    public abstract double calcularPrecioFinal();

    // Metodo concreto
    public String mostrarFicha() {
        return "Placa: " + placa
                + " | Marca: " + marca
                + " | Modelo: " + modelo
                + " | Año: " + anio
                + " | Precio base: $" + precioBase;
    }
}