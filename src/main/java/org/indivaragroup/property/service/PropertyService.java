package org.indivaragroup.property.service;

import org.indivaragroup.property.model.PropertyAsset;
import org.indivaragroup.property.util.PropertyFormatter;

import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class PropertyService {
    public void tampilkanSemuaProperti(List<PropertyAsset> assets) {
        assets.forEach(PropertyAsset::cetak);
    }

    public void removeSoldProperty(List<PropertyAsset> assets) {
        List<PropertyAsset> onlyUnsoldAssets = new ArrayList<>(assets);
        onlyUnsoldAssets.removeIf(PropertyAsset::isSudahTerjual);
        onlyUnsoldAssets.forEach(PropertyAsset::cetak);
    }

    public void sortingByPrice(List<PropertyAsset> assets) {
        List<PropertyAsset> copyList = new ArrayList<>(assets);

        System.out.println("--- Termurah ke Termahal ---");
        copyList.sort(Comparator.comparingDouble(PropertyAsset::getHarga));
        copyList.forEach(PropertyAsset::cetak);

        System.out.println("--- Termahal ke Termurah ---");
        copyList.sort(Comparator.comparingDouble(PropertyAsset::getHarga).reversed());
        copyList.forEach(PropertyAsset::cetak);
    }

    public void filterWithStream(List<PropertyAsset> assets) {
        Predicate<PropertyAsset> onlyRumah = (prop) ->
                "RUMAH".equalsIgnoreCase(prop.getTipeProperty());
        Predicate<PropertyAsset> onlyBekasiSelatan = (prop) ->
                "BEKASI SELATAN".equalsIgnoreCase(prop.getLokasi());
        Predicate<PropertyAsset> onlyUnder1Mil = (prop) ->
                prop.getHarga() < 1000000000.0;
        Predicate<PropertyAsset> onlyOver100Metre = (prop) ->
                prop.getLuasBangunan() > 100;
        Predicate<PropertyAsset> onlyUnsold = (prop) ->
                prop.isSudahTerjual();

        System.out.println("Rumah Saja : ");
        assets.stream().filter(onlyRumah).forEach(PropertyAsset::cetak);
        System.out.println("Bekasi Selatan Saja : ");
        assets.stream().filter(onlyBekasiSelatan).forEach(PropertyAsset::cetak);
        System.out.println("Di Bawah 1M Saja : ");
        assets.stream().filter(onlyUnder1Mil).forEach(PropertyAsset::cetak);
        System.out.println("Di Atas 100M dan Belum Terjual Saja : ");
        assets.stream().filter(onlyOver100Metre.and(onlyUnsold)).forEach(PropertyAsset::cetak);

    }

    public void transformWithMapAndReference(List<PropertyAsset> assets) {
        List<PropertyAsset> copyList = assets;
        System.out.println("==== NAMA PROPERTY (TO UPPER CASE) ===");
        copyList.stream().map(PropertyAsset::getNamaProperty)
                .map(String::toUpperCase)
                .forEach(System.out::println);

        System.out.println("==== HARGA (FORMAT TO RUPIAH) ===");
        copyList.stream().map(PropertyAsset::getHarga)
                .map(PropertyFormatter::formatRupiah)
                .forEach(System.out::println);
    }

    public void countTotalAssets(List<PropertyAsset> assets) {
        System.out.println("==== HITUNG TOTAL SEMUA PROPERTI ===");
        double totalUnsold = assets.stream().filter(prop -> !prop.isSudahTerjual())
                .mapToDouble(PropertyAsset::getHarga)
                .sum();
        System.out.println("Total Semua Properti : " + PropertyFormatter.formatRupiah(totalUnsold));

        System.out.println("==== HITUNG RATA - RATA PER TIPE PROPERTI ===");
        System.out.println("Rata-rata Harga per Tipe:");
        Map<String, Double> avgPerType = assets.stream()
                .collect(Collectors.groupingBy(
                        PropertyAsset::getTipeProperty,
                        Collectors.averagingDouble(PropertyAsset::getHarga)
                ));
        avgPerType.forEach((tipe, avg) ->
                System.out.println(tipe + " : " + PropertyFormatter.formatRupiah(avg))
        );
    }

    public void groupingData(List<PropertyAsset> assets) {
        System.out.println("Grouping Tipe:");
        Map<String, List<PropertyAsset>> byType = assets.stream().collect(Collectors.groupingBy(PropertyAsset::getTipeProperty));
        byType.forEach((k, v) -> System.out.println(k + " = " + v.size() + " property"));

        System.out.println("Grouping Lokasi (Jumlah):");
        Map<String, Long> byLocCount = assets.stream().collect(Collectors.groupingBy(PropertyAsset::getLokasi, Collectors.counting()));
        byLocCount.forEach((k, v) -> System.out.println(k + " = " + v + " property"));

        System.out.println("Grouping Status Terjual:");
        Map<Boolean, List<PropertyAsset>> byStatus = assets.stream().collect(Collectors.groupingBy(PropertyAsset::isSudahTerjual));
        byStatus.forEach((status, pList) -> System.out.println((status ? "Terjual" : "Belum Terjual") + " = " + pList.size() + " property"));
    }

    public PropertyAsset createNewProperty(Supplier<PropertyAsset> supplier) {
        return supplier.get();
    }

    public void demoConstructorReference() {
        Supplier<PropertyAsset> supplier = PropertyAsset::new;
        PropertyAsset newAsset = createNewProperty(supplier);
        System.out.println("Object baru dibuat dengan ID: " + newAsset.getId());

        Function<String, PropertyAsset> functionId = PropertyAsset::new;
        PropertyAsset assetId = functionId.apply("NEW-001");
        System.out.println("Object baru dibuat dengan Function ID: " + assetId.getId());
    }

    public void chainedComparator(List<PropertyAsset> assets) {
        List<PropertyAsset> copyAssets = new ArrayList<>(assets);
        System.out.println("\n1. Sort by Lokasi (Asc), lalu Harga (Desc):");
        copyAssets.sort(
                Comparator.comparing(PropertyAsset::getLokasi)
                        .thenComparing(Comparator.comparingDouble(PropertyAsset::getHarga).reversed())
        );
        copyAssets.forEach(prop -> System.out.println(prop.getLokasi() + " | " + PropertyFormatter.formatRupiah(prop.getHarga())));

        List<PropertyAsset> copyAssets2 = new ArrayList<>(assets);
        System.out.println("\n2. Sort by Tipe, lalu Tahun Dibangun (Terbaru dulu):");
        copyAssets2.sort(
                Comparator.comparing(PropertyAsset::getTipeProperty)
                        .thenComparing(Comparator.comparingInt(PropertyAsset::getTahunDibangun).reversed())
        );
        copyAssets2.forEach(prop -> System.out.println(prop.getTipeProperty() + " | Tahun: " + prop.getTahunDibangun()));
    }

    public void generateReport(List<PropertyAsset> assets) {
        long totalProperty = assets.size();
        long terjualCount = assets.stream().filter(PropertyAsset::isSudahTerjual).count();
        long tersediaCount = assets.stream().filter(prop -> !prop.isSudahTerjual()).count();

        List<PropertyAsset> sorted = assets.stream()
                .filter(prop -> !prop.isSudahTerjual())
                .sorted(Comparator.comparingDouble(PropertyAsset::getHarga))
                .collect(Collectors.toList());

        double totalAvailablePrice = sorted.stream()
                .mapToDouble(PropertyAsset::getHarga)
                .sum();

        Map<String, Long> locationDist = assets.stream()
                .collect(Collectors.groupingBy(PropertyAsset::getLokasi, Collectors.counting()));

        System.out.println("=== LAPORAN ASSETS PROPERTY BEKASI REALTY GROUP ===");
        System.out.println("Total Property       : " + totalProperty);
        System.out.println("Property Terjual     : " + terjualCount);
        System.out.println("Property Tersedia    : " + tersediaCount);

        System.out.println("=== PROPERTY TERSEDIA (by Harga) ===");
        int[] counter = {1};
        sorted.forEach(prop -> System.out.println(
                (counter[0]++) + ". [" + prop.getId() + "] " + prop.getNamaProperty() + " | " + PropertyFormatter.formatRupiah(prop.getHarga())
        ));

        System.out.println("=== TOTAL NILAI ASSETS TERSEDIA ===");
        System.out.println("Total: " + PropertyFormatter.formatRupiah(totalAvailablePrice));

        System.out.println("=== DISTRIBUSI PER LOKASI ===");
        locationDist.forEach((location, count) ->
                System.out.println(location + "\t: " + count + " property")
        );
    }

    public BiFunction<String, String, List<PropertyAsset>> filterTipeDanLokasi(List<PropertyAsset> assets) {
        return (type, location) -> assets.stream()
                .filter(prop -> prop.getTipeProperty().equalsIgnoreCase(type) && prop.getLokasi().equalsIgnoreCase(location))
                .collect(Collectors.toList());
    }

    public Map<String, DoubleSummaryStatistics> getStatistikHargaPerTipe(List<PropertyAsset> assets) {
        return assets.stream()
                .collect(Collectors.groupingBy(
                        PropertyAsset::getTipeProperty,
                        Collectors.summarizingDouble(PropertyAsset::getHarga)
                ));
    }

    public Optional<PropertyAsset> findPropertyById(List<PropertyAsset> assets, String id) {
        return assets.stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .findFirst();
    }
}
