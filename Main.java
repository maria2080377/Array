package org.example;

public class Main {
    public static void main(String[] args) {

        SortedArray myArray = new SortedArray();


        myArray.add("я");
        myArray.add("привет");
        myArray.add("мир");
        myArray.add("длинноеслово");
        myArray.add("кот");


        myArray.printArray();


        String longest = myArray.getMax();
        System.out.println("Самое длинное слово: " + longest);


        double average = myArray.getAverageLength();
        System.out.println("Средняя длина слов: " + average);


        myArray.add("собака");
        myArray.printArray();


        System.out.println("Новое самое длинное слово: " + myArray.getMax());
        System.out.println("Новая средняя длина: " + myArray.getAverageLength());


        SortedArray emptyArray = new SortedArray();
        System.out.println("Тест пустого массива:");
        emptyArray.printArray();

        try {
            String max = emptyArray.getMax();
            System.out.println("Максимум пустого: " + max);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}