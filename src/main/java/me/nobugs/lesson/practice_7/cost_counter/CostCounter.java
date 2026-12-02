package me.nobugs.lesson.practice_7.cost_counter;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

public class CostCounter {
    // массив, индекс = номер месяца
    protected ArrayList<Double> costsPerMonth;

    // метод получения значения расхода по месяцу
    // считать месяц с минимальным расходом

    public CostCounter() {
        this.costsPerMonth = new ArrayList<>();
    }

    // метод добавления значения по номеру месяца (от 1 до 12) и расходам в этот месяц
    public void addCosts(int month, Double costs) {
        costsPerMonth.add(month - 1, costs);
    }

    public Double getCosts(int month) {
        return costsPerMonth.get(month - 1);
    }

    // считать месяц с минимальным расходом
    public Double minCostPerMonth() {
        AtomicReference<Double> min = new AtomicReference<>(costsPerMonth.getFirst());
        costsPerMonth.forEach(costsPerMonth -> {
                    if (costsPerMonth < min.get()) {
                        min.set(costsPerMonth);
                    }
                }
        );
        return min.get();

    }

}
