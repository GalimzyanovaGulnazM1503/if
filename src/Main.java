public class Main {
    public static void main(String[] args) {
        int startSumm = 100;
        int addedSumm = 300;
        int bonus = 0;
        if (addedSumm > 1000) {
            bonus = addedSumm / 100;

        }
        int finBalans = addedSumm + startSumm + bonus;
        System.out.println("Итоговая сумма=" + finBalans + " Бонусы =" + bonus);

    }
}
