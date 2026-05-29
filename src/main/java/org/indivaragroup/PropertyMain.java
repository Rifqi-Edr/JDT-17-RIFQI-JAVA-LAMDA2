package org.indivaragroup;


import org.indivaragroup.property.data.PropertyDataProvider;
import org.indivaragroup.property.model.PropertyAsset;
import org.indivaragroup.property.service.PropertyService;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;

public class PropertyMain {
    public static void main(String[] args) {
        List<PropertyAsset> listProperty = PropertyDataProvider.getSampleData();
        PropertyService service = new PropertyService();

        System.out.println("=== TASK 1 Tampilkan Semua ===");
        service.tampilkanSemuaProperti(listProperty);

        System.out.println("=== TASK 2: Filter Belum Terjual ===");
        service.removeSoldProperty(listProperty);

        System.out.println("=== TASK 3: Sorting By Harga ===");
        service.sortingByPrice(listProperty);

        System.out.println("=== TASK 4: Filter dengan Stream ===");
        service.filterWithStream(listProperty);

        System.out.println("=== TASK 5: Transformasi Data ===");
        service.transformWithMapAndReference(listProperty);

        System.out.println("=== TASK 6: Hitung Total & Rata-rata ===");
        service.countTotalAssets(listProperty);

        System.out.println("=== TASK 7: Grouping Data ===");
        service.groupingData(listProperty);

        System.out.println("=== TASK 8: Constructor Reference ===");
        service.demoConstructorReference();

        System.out.println("=== TASK 9: Custom Comparator (Chained) ===");
        service.chainedComparator(listProperty);

        System.out.println("=== TASK 10: REPORTING FINAL ===");
        service.generateReport(listProperty);

        System.out.println("=== BONUS CHALLENGE ===");
        BiFunction<String, String, List<PropertyAsset>> filter = service.filterTipeDanLokasi(listProperty);
        System.out.println("RUMAH di Bekasi Selatan ada: " + filter.apply("RUMAH", "Bekasi Selatan").size());

        Map<String, DoubleSummaryStatistics> stats = service.getStatistikHargaPerTipe(listProperty);
        System.out.println("Max Harga RUKO: " + stats.get("RUKO").getMax());

        Optional<PropertyAsset> opt = service.findPropertyById(listProperty, "P05");
        opt.ifPresent(p -> System.out.println("Found ID P05: " + p.getNamaProperty()));
    }
}