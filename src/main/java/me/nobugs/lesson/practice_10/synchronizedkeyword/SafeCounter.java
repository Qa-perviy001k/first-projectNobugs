package me.nobugs.lesson.practice_10.synchronizedkeyword;

public class SafeCounter {
    private int count = 0;

    public synchronized void increment() {
        this.count++;
    }

    public synchronized void decrement() {
        this.count--;
    }

    public synchronized int getCount() {
        return this.count;
    }

}
