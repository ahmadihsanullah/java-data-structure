package com.artivisi.composition;

import java.math.BigDecimal;

public interface Diskon {
    String getName();

    BigDecimal totalDiskon(Transaksi transaksi);
}
