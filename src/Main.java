//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задание 1");
        System.out.println(" ");
        for (int i = 0; i <= 10; i++) {
            System.out.println(i);
        }
        System.out.println("Задание 2");
        System.out.println(" ");

        for (int i = 10; i >= 0; i--) {
            System.out.println( i);
        }
        System.out.println("Задание 3");
        System.out.println(" ");

        for (int i = 0; i <= 17; i+=2) {
            System.out.println( i);
        }
        System.out.println("Задание 4");
        System.out.println(" ");

        for (int i = 10; i >= -10; i--) {
            System.out.println( i);
        }
        System.out.println("Задание 5");
        System.out.println(" ");

        for (int i = 1904; i <= 2096; i+=4) {
            System.out.println( i+" Год является високосным");
        }
        System.out.println("Задание 6");
        System.out.println(" ");

        for (int i = 7; i <= 98; i+=7) {

            System.out.print( i+" ");
        }
        System.out.println(" ");
        System.out.println("Задание 7");
        System.out.println(" ");

        for (int i = 1; i <= 512; i*=2) {

            System.out.print( i+" ");
        }
        System.out.println(" ");
        System.out.println("Задание 8");
        System.out.println(" ");
         int summaPerMonth;
        for (int i = 1; i <= 12; i++) {
            summaPerMonth=29000*i;
            System.out.println( "Месяц " +i+ ",сумма накоплений "+summaPerMonth);
        }
        System.out.println("Задание 9");
        System.out.println(" ");
        int percentagePerYear;
        int oneProSent ;
        int proFit;
        percentagePerYear= (29000*12)/100;
        oneProSent = percentagePerYear/12;
        for (int i = 1; i <= 12; i++) {
            proFit= (oneProSent*i)+29000;
            System.out.println( "Месяц " +i+ ",сумма накоплений "+proFit);
        }
        System.out.println("Задание 10");
        System.out.println(" ");
         int result;
        for (int i = 1; i <= 10; i++) {
            result=i*2;

            System.out.println( "2 *"+i+"="+result);
        }
    }
}