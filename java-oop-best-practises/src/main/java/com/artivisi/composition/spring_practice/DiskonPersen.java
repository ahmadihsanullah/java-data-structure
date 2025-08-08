package com.artivisi.composition.spring_practice;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.artivisi.composition.Diskon;
import com.artivisi.composition.Transaksi;

@Component
public class DiskonPersen implements Diskon {

    @Override
    public String getName() {
        return "Diskon 10%";
    }

   @Override
    public BigDecimal totalDiskon(Transaksi transaksi) {
        return BigDecimal.valueOf(transaksi.getJumlah()).multiply(BigDecimal.valueOf(10)).divide(BigDecimal.valueOf(100));
    }

}
