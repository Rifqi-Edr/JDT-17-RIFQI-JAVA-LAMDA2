package org.indivaragroup.property.model;

import org.indivaragroup.property.util.PropertyFormatter;

public class PropertyAsset {
    private String id;
    private String namaProperty;
    private String tipeProperty;
    private String lokasi;
    private double harga;
    private int luasTanah;
    private int luasBangunan;
    private boolean sudahTerjual;
    private int tahunDibangun;

    public PropertyAsset(String id, String namaProperty, String tipeProperty, String lokasi, double harga, int luasTanah, int luasBangunan, boolean sudahTerjual, int tahunDibangun) {
        this.id = id;
        this.namaProperty = namaProperty;
        this.tipeProperty = tipeProperty;
        this.lokasi = lokasi;
        this.harga = harga;
        this.luasTanah = luasTanah;
        this.luasBangunan = luasBangunan;
        this.sudahTerjual = sudahTerjual;
        this.tahunDibangun = tahunDibangun;
    }

    public PropertyAsset() {

    }

    public PropertyAsset(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public String getNamaProperty() {
        return namaProperty;
    }

    public String getTipeProperty() {
        return tipeProperty;
    }

    public String getLokasi() {
        return lokasi;
    }

    public double getHarga() {
        return harga;
    }

    public int getLuasTanah() {
        return luasTanah;
    }

    public int getLuasBangunan() {
        return luasBangunan;
    }

    public boolean isSudahTerjual() {
        return sudahTerjual;
    }

    public int getTahunDibangun() {
        return tahunDibangun;
    }

    public void cetak() {
        String status = this.sudahTerjual ? "Terjual" : "Belum Terjual";

        // Pastikan memanggil PropertyFormatter untuk harga
        System.out.printf("[%s] %s | %s | %s | %s | %dm² | %s%n", this.id, this.namaProperty, this.tipeProperty, this.lokasi, PropertyFormatter.formatRupiah(this.harga), this.luasTanah, status);
    }
}
