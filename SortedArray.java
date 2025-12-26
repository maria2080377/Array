package org.example;

public class SortedArray {

    private String[] array;

    private int size;

    private static final int INITIAL_SIZE = 10;


    public SortedArray() {
        array = new String[INITIAL_SIZE];
        size = 0;
    }


    public void add(String element) {

        if (size >= array.length) {

            String[] newArray = new String[array.length * 2];

            for (int i = 0; i < size; i++) {
                newArray[i] = array[i];
            }
            array = newArray;
        }


        int position = 0;

        while (position < size && array[position].length() < element.length()) {
            position++;
        }


        for (int i = size; i > position; i--) {
            array[i] = array[i - 1];
        }


        array[position] = element;
        size++;
    }


    public String getMax() {
        if (size == 0) {
            throw new RuntimeException("Массив пустой, нет максимального элемента");
        }

        return array[size - 1];
    }


    public double getAverageLength() {
        if (size == 0) {
            return 0.0;
        }

        int totalLength = 0;
        for (int i = 0; i < size; i++) {
            totalLength += array[i].length();
        }

        return (double) totalLength / size;
    }


    public void printArray() {
        System.out.print("Массив [" + size + " элементов]: ");
        if (size == 0) {
            System.out.println("пустой");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + "(" + array[i].length() + ") ");
        }
        System.out.println();
    }

    public int getSize() {
        return size;
    }


    public String get(int index) {
        if (index < 0 || index >= size) {
            throw new RuntimeException("Неправильный индекс: " + index);
        }
        return array[index];
    }
}