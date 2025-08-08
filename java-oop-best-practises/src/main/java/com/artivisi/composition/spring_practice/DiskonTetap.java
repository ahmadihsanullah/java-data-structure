package com.artivisi.composition.spring_practice;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.artivisi.composition.Diskon;
import com.artivisi.composition.Transaksi;

@Component
public class DiskonTetap implements Diskon {

    private final String name;

    public DiskonTetap(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return "Diskon Tetap " + name;
    }

   @Override
    public BigDecimal totalDiskon(Transaksi transaksi) {
        return BigDecimal.valueOf(10000);
    }
    
}
