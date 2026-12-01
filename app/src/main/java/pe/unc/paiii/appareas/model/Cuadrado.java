package pe.unc.paiii.appareas.model;

public class Cuadrado extends FiguraG {
    public Cuadrado(double lado) {
        super(lado);
    }

    @Override
    public double calcularArea() {
        return ancho * ancho;
    }
}