package org.example;


public class Main {


    public static String checkAge(int age) {
        if (age < 0) {
            return "Некорректный возраст";
        }

        if (age < 18) {
            return age + " - ребенок";
        } else if (age < 65) {
            return age + " - взрослый";
        } else {
            return age + " - пенсионер";
        }
    }


    public static void main(String[] args) {

        System.out.println("Проверка возрастов:");
        System.out.println(checkAge(5));
        System.out.println(checkAge(30));
        System.out.println(checkAge(80));
        System.out.println(checkAge(-3));
    }
}