package me.nobugs.lesson.practice_5.task_3;

public class FixedDiscount implements Discountable {
    private int fixSum;

    public FixedDiscount(int fixSum) {
        this.fixSum = fixSum;
    }

    @Override
    public double discount(double price) {
        return fixSum;
    }
}
