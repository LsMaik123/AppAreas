package pe.unc.paiii.appareas.model;

public abstract class FiguraG {
    protected double ancho;
    protected double altura;

    public FiguraG(double ancho, double altura) {
        this.ancho = ancho;
        this.altura = altura;
    }

    public FiguraG(double ancho) {
        this.ancho = ancho;
        this.altura = 0;
    }

    public double getAncho() {
        return ancho;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public abstract double calcularArea();
}