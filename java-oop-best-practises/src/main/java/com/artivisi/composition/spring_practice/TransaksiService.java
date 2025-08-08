package com.artivisi.composition.spring_practice;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.artivisi.composition.Diskon;
import com.artivisi.composition.Transaksi;

@Service
public class TransaksiService {
    private final List<Diskon> diskons;

    @Autowired
    public TransaksiService(List<Diskon> diskons) {
        this.diskons = diskons;
    }

    public BigDecimal hitungTotalDiskon(Transaksi transaksi) {
        BigDecimal total = BigDecimal.ZERO;
        for (Diskon d : diskons) {
            BigDecimal diskon = d.totalDiskon(transaksi);
            System.out.println("Menggunakan " + d.getName() + " => potongan: " + diskon);
            total = total.add(diskon);
        }
        return total;
    }
}
