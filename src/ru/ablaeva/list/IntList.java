package ru.ablaeva.list;

import java.util.Arrays;

/**
 * список целых чисел с возможностью изменения элементов
 */
public class IntList {

    private final int[] arr;  // массив всё равно final, но элементы меняются

    /**
     * создаёт список из массива (делает защитную копию)
     *
     * @param arr исходный массив (может быть null)
     */
    public IntList(final int[] arr) {
        if (arr == null) {
            this.arr = new int[0];
        } else {
            this.arr = arr.clone();
        }
    }

    /**
     * фабричный метод для создания списка из независимых значений
     *
     * @param values значения через запятую
     * @return новый список
     */
    public static IntList of(final int... values) {
        return new IntList(values);
    }

    /**
     * конструктор копирования
     *
     * @param other другой список
     */
    public IntList(final IntList other) {
        if (other != null && other.arr != null) {
            this.arr = other.arr.clone();
        } else {
            this.arr = new int[0];
        }
    }

    /**
     * возвращает элемент по индексу
     *
     * @param n позиция элемента (от 0 до size-1)
     * @return значение элемента
     * @throws IndexOutOfBoundsException если индекс вне диапазона
     */
    public int getValueInN(final int n) {
        if (n < 0 || n >= this.getLength()) {
            throw new IndexOutOfBoundsException(
                "N=" + n + " вне диапазона 0.." + (this.getLength() - 1));
        }

        return arr[n];
    }

    /**
     * заменяет значение в позиции N
     *
     * @param n позиция элемента (от 0 до size-1)
     * @param x новое значение
     * @throws IndexOutOfBoundsException если индекс вне диапазона
     */
    public void setValueInN(final int n, final int x) {
        if (n < 0 || n >= this.getLength()) {
            throw new IndexOutOfBoundsException(
                "N=" + n + " вне диапазона 0.." + (this.getLength() - 1));
        }

        arr[n] = x;
    }

    /**
     * проверяет, пуст ли список
     *
     * @return true если список не содержит элементов
     */
    public boolean isNull() {
        return this.getLength() == 0;
    }

    /**
     * возвращает текущий размер списка
     *
     * @return количество элементов
     */
    public int getLength() {
        return arr.length;
    }

    /**
     * возвращает копию внутреннего массива
     *
     * @return массив всех значений
     */
    public int[] getArr() {
        return arr.clone();
    }

    /**
     * возвращает строковое представление списка
     *
     * @return строка вида "[1,2,3]"
     */
    @Override
    public String toString() {
        if (arr.length == 0) {
            return "[]";
        }

        final StringBuilder result = new StringBuilder("[");

        for (int i = 0; i < arr.length - 1; i++) {
            result.append(arr[i]).append(",");
        }

        result.append(arr[arr.length - 1]).append("]");

        return result.toString();
    }

    /**
     * сравнивает два списка
     *
     * @param obj объект для сравнения
     * @return true если массивы одинаковы
     */
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        final IntList other = (IntList) obj;

        return Arrays.equals(this.arr, other.arr);
    }

    /**
     * возвращает хеш-код списка
     *
     * @return хеш-код
     */
    @Override
    public int hashCode() {
        return Arrays.hashCode(arr);
    }
}