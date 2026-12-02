package me.nobugs.lesson.homeWork5.task4.aquarium;

public  class Aquarium {
   private Creature creature;

   public void addCreature(Creature creature) {
      System.out.println("Лог: Существо добавлено! " + creature);
      this.creature = creature;

   }

   public void deleteCreature(Creature creature) {
      System.out.println("Лог: Существо удалено! " + this.creature);
      this.creature = null;
      System.out.println();
   }

   public void giveCommandCreature() {
      if (creature == null) {
         System.out.println("Лог: Существо не добавлено!");
      } else {
         this.creature.makeMove();
      }
   }
}
