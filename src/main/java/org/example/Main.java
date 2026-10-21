package org.example;


public class Main {

    public static void main(String... args) {
        int a = 100;
        int b = 5;
        double d = 5.02;

        //    0) применить несколько арифметических операций ( + , -, * , /) над двумя примитивами типа int
        int summa = a + b;
        int difference = a - b;
        int multiplication = a * b;
        int division = a / b;
        System.out.println(summa);
        System.out.println(difference);
        System.out.println(multiplication);
        System.out.println(division);

        //1) применить несколько арифметических операций над int и double в одном выражении
        double summaAD = a + d;
        double differenceAD = a - d;
        double multiplicationAD = a * d;
        double divisionAD = a / d;
        System.out.println(summaAD);
        System.out.println(differenceAD);
        System.out.println(multiplicationAD);
        System.out.println(divisionAD);

        //2) применить несколько логических операций ( < , >, >=, <= )
        System.out.println(a < b);
        System.out.println(b >= d);
        System.out.println(a > b);
        System.out.println(d > a);

        //        3) прочитать про диапазоны типов данных для вещественных / чисел с плавающей точкой (какие максимальные и минимальные значения есть, как их получить) и переполнение
//        какие максимальные и минимальные значения есть, как их получить
        float minFloat = Float.MIN_VALUE;
        float maxFloat = Float.MAX_VALUE;
        float niFloat = Float.NEGATIVE_INFINITY;
        float piFloat = Float.POSITIVE_INFINITY;
        Double minDouble = Double.MIN_VALUE;
        Double maxDouble = Double.MAX_VALUE;
        Double niDouble = Double.NEGATIVE_INFINITY;
        Double piDouble = Double.POSITIVE_INFINITY;

        //4) получить переполнение при арифметической операции
        System.out.println(Long.MAX_VALUE + 1);
    }
}