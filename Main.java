package otonom;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Veri Setini Hazırla
        List<Point> navigationData = new ArrayList<>();

        // Sınıf 1 (Örn: Sol Engel Grubu)
        navigationData.add(new Point(1.2, 0.5, 1));
        navigationData.add(new Point(2.0, 1.5, 1));
        navigationData.add(new Point(0.5, 2.0, 1));

        // Sınıf -1 (Örn: Sağ Engel Grubu)
        navigationData.add(new Point(6.0, 7.0, -1));
        navigationData.add(new Point(8.5, 5.5, -1));
        navigationData.add(new Point(7.0, 9.0, -1));

        LinearSVM otonomSistem = new LinearSVM(0.001, 0.01, 10000);

        System.out.println("Navigasyon sistemi eğitiliyor...");

        // YENİ: Eğitime başlamadan hemen önceki zamanı al
        long startTime = System.currentTimeMillis();

        // Algoritmayı çalıştır
        otonomSistem.train(navigationData);

        // YENİ: Eğitim bittikten hemen sonraki zamanı al
        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime; // Aradaki farkı hesapla

        // Sonuçları ve Analizleri Yazdır
        otonomSistem.displayResult();
        otonomSistem.printComplexity(navigationData.size());

        // YENİ: Çalışma süresini konsola yazdır
        System.out.println("\n--- Performans Raporu ---");
        System.out.println("Algoritma çalışma süresi : " + executionTime + " ms");
    }
}