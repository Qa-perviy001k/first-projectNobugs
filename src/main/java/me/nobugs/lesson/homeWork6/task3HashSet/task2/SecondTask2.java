package me.nobugs.lesson.homeWork6.task3HashSet.task2;

import java.util.HashSet;
import java.util.Set;

public class SecondTask2 {
    static void main(String[] args) {
      Set<Integer> numbers = new HashSet<>();

      for (int i = 1; i <= 10; i ++) {
          numbers.add(i * 10);
      }
          int targetNumbers = 50;

          if (numbers.contains(targetNumbers)) {
              System.out.println(" Число найдено: " + targetNumbers);
          } else {
              System.out.println(" Такого числа нет: " + targetNumbers);
          }
      }

    }
