package es.gva.edu.rodriguezrivas.r.tarearrr26;

/**
 * Figura geométrica de tipo Triángulo rectángulo, definida por sus catetos.
 * Un cateto negativo se guarda como 0.
 * @author Roberto Rodríguez Rivas
 */
public class Triangulo implements Figura {
    private double catetoA;
    private double catetoB;

    public Triangulo(double catetoA, double catetoB) {
        setCatetoA(catetoA);
        setCatetoB(catetoB);
    }

    public double getCatetoA() { return catetoA; }
    public double getCatetoB() { return catetoB; }
    public void setCatetoA(double catetoA) { this.catetoA = Math.max(0, catetoA); }
    public void setCatetoB(double catetoB) { this.catetoB = Math.max(0, catetoB); }

    public double getHipotenusa() {
        return Math.hypot(catetoA, catetoB);
    }

    @Override
    public String toString() {
        return "Triangulo{" + "catetoA=" + catetoA + ", catetoB=" + catetoB + '}';
    }

    @Override
    public double calcularArea() {
        return catetoA * catetoB / 2;
    }

    @Override
    public double calcularPerimetro() {
        return catetoA + catetoB + getHipotenusa();
    }
}
