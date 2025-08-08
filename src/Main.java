    public class Main {
        public static void main(String[] args) {
         int startSumm = 100;
         int summaPopolneniya = 300;
         int bonus = 0;
         if (summaPopolneniya > 1000) {
             bonus = summaPopolneniya/100;

         }
         int finBalans = summaPopolneniya+startSumm+bonus;
            System.out.println("Итоговая сумма="+finBalans+" Бонусы ="+bonus);

        }
    }
