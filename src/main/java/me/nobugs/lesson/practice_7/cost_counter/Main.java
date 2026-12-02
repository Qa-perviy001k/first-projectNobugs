package me.nobugs.lesson.practice_7.cost_counter;

public class Main {
    public static void main(String[] args) {
        CostCounter costCounter = new CostCounter();
        costCounter.addCosts(1,123.12);
        costCounter.addCosts(2,1233.21);
        costCounter.addCosts(3,1444.31);
        costCounter.addCosts(4,1666.51);

        System.out.println(costCounter.getCosts(2));
        System.out.println(costCounter.minCostPerMonth());
    }
}
