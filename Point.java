package otonom;

/**
 * Engel noktalarını temsil eden model sınıfı.
 * 'Yazılım Mimarisi' kriteri gereği veriyi kapsüller.
 */
public class Point {
    private final double x;
    private final double y;
    private final int label; // 1: Engel Sınıfı A, -1: Engel Sınıfı B

    public Point(double x, double y, int label) {
        this.x = x;
        this.y = y;
        this.label = label;
    }

    // Getter metotları (Encapsulation)
    public double getX() { return x; }
    public double getY() { return y; }
    public int getLabel() { return label; }
}