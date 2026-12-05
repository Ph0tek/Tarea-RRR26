package es.gva.edu.rodriguezrivas.r.tarearrr26;

/**
 * Figura geométrica de tipo Cuadrado.
 * Un lado negativo no tiene sentido geométrico y se guarda como 0.
 * @author Roberto Rodríguez Rivas
 */
public class Cuadrado implements Figura {
    private int lado;

    public Cuadrado(int lado) {
        setLado(lado);
    }

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = Math.max(0, lado);
    }

    @Override
    public String toString() {
        return "Cuadrado{" + "lado=" + lado + '}';
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * lado;
    }
}
