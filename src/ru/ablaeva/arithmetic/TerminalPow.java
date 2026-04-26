package ru.ablaeva.arithmetic;

import java.util.Scanner;

/**
 * класс для возведения числа в степень через терминал
 */
public class TerminalPow {

    /**
     * вычисляет x в степени y
     *
     * @param xStr строка с основанием
     * @param yStr строка с показателем степени
     * @return результат возведения в степень
     * @throws NumberFormatException если аргументы не числа
     */
    public static double calculatePow(final String xStr, final String yStr) {
        final int x = Integer.parseInt(xStr);
        final int y = Integer.parseInt(yStr);
        return Math.pow(x, y);
    }

    /**
     * точка входа: читает x и y с клавиатуры и выводит результат
     *
     * @param args не используются
     */
    public static void main(final String[] args) {
        final Scanner scanner = new Scanner(System.in);

        System.out.print("Введите X: ");
        final String xStr = scanner.nextLine();

        System.out.print("Введите Y: ");
        final String yStr = scanner.nextLine();

        try {
            final double result = calculatePow(xStr, yStr);
            System.out.println("Результат: " + result);
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: X и Y должны быть целыми числами");
        }

        scanner.close();
    }
}