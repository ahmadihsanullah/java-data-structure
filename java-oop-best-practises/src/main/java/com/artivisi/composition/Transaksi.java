package com.artivisi.composition;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Transaksi {
    
    private String id;
    private String nama;
    private double jumlah;

    private List<Diskon> diskons = new ArrayList<>();

    public Transaksi(String id, String nama, double jumlah) {
        this.id = id;
        this.nama = nama;
        this.jumlah = jumlah;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public double getJumlah() {
        return jumlah;
    }

    @Override
    public String toString() {
        return "Transaksi{" +
                "id='" + id + '\'' +
                ", nama='" + nama + '\'' +
                ", jumlah=" + jumlah +
                '}';
    }

    public BigDecimal totalDiskon() {
        BigDecimal total = BigDecimal.ZERO;
        for (Diskon diskon : diskons) {
            total = total.add(diskon.totalDiskon(this));
        }
        return total;
    }
}
