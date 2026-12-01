package pe.unc.paiii.appareas.model;

public class Circulo extends FiguraG {
    public Circulo(double radio) {
        super(radio);
    }

    @Override
    public double calcularArea() {
        return Math.PI * ancho * ancho;
    }
}