package com.stockguard.stockguard;

import com.intuit.karate.junit5.Karate;

public class StockGuardTest {

    @Karate.Test
    Karate testStockGuard() {
        return Karate.run("stockguard").relativeTo(getClass());
    }
}