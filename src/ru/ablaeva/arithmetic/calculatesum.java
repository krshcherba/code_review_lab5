package ru.ablaeva.arithmetic;

/**
 * класс для вычисления суммы чисел
 */

public class CalculateSum {

	/**
     * вычисляет сумму переданных чисел
     *
     * @param values массив чисел для суммирования
     * @return сумма всех чисел
     * @throws IllegalArgumentException если массив null или пуст
     */
    public double findSum(final double ... values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException(
				"Количество чисел должно быть больше 0, сударь.");
        }

        double result = 0;
        for (final double num : values) {
            result += num;
        }

        return result;
    }
}