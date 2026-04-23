package otonom;

import java.util.List;

public class LinearSVM {
    private double w1 = 0;
    private double w2 = 0;
    private double b = 0;

    private final double learningRate;
    private final double lambda;
    private final int epochs;

    public LinearSVM(double learningRate, double lambda, int epochs) {
        this.learningRate = learningRate;
        this.lambda = lambda;
        this.epochs = epochs;
    }

    public void train(List<Point> dataset) {
        for (int i = 0; i < epochs; i++) {
            for (Point p : dataset) {
                double condition = p.getLabel() * ((w1 * p.getX() + w2 * p.getY()) - b);

                if (condition >= 1) {
                    w1 -= learningRate * (2 * lambda * w1);
                    w2 -= learningRate * (2 * lambda * w2);
                } else {
                    w1 -= learningRate * (2 * lambda * w1 - p.getX() * p.getLabel());
                    w2 -= learningRate * (2 * lambda * w2 - p.getY() * p.getLabel());
                    b -= learningRate * p.getLabel();
                }
            }
        }
    }

    public void displayResult() {
        System.out.println("\n--- Hesaplanan Optimum Güvenlik Sınırı ---");
        System.out.printf("Denklem: (%.4f)x + (%.4f)y - (%.4f) = 0\n", w1, w2, b);
    }

    // YENİ: Zaman ve Alan karmaşıklığını yazdıran metot
    public void printComplexity(int dataSize) {
        System.out.println("\n--- Algoritma Karmaşıklık Analizi (Big-O) ---");
        System.out.println("Zaman Karmaşıklığı : O(N * E)");
        System.out.println("  -> N (Veri Sayısı)       : " + dataSize);
        System.out.println("  -> E (İterasyon/Epoch)   : " + epochs);
        System.out.println("Alan (Uzay) Karmaşıklığı   : O(1) -> Algoritma içi ekstra bellek kullanılmadı.");
    }
}