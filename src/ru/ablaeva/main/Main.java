package ru.ablaeva.main;

import java.util.Scanner;
import ru.ablaeva.arithmetic.CalculateSum;
import ru.ablaeva.arithmetic.TerminalPow;
import ru.ablaeva.geometry.*;
import ru.ablaeva.list.IntList;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(final String[] args) {
        System.out.println("=== Лабораторная работа №3 ===");
        System.out.println("Аблаева Карина ИТ-3,4-2024");
        
        boolean exit = false;
        while (!exit) {
            printMenu();
            final int choice = readInt("Выберите задание: ");
            
            switch (choice) {
                case 1:
                    demonstrateTask1();
                    break;
                case 2:
                    demonstrateTask2();
                    break;
                case 3:
                    demonstrateTask3();
                    break;
                case 4:
                    demonstrateTask4();
                    break;
                case 5:
                    demonstrateTask5();
                    break;
                case 6:
                    demonstrateTask6();
                    break;
                case 7:
                    demonstrateTask7();
                    break;
				case 8:
                    demonstrateTask8();
                    break;
                case 0:
                    exit = true;
                    break;
                default:
                    System.out.println("Неверный выбор-с! Попробуйте снова-с.");
                    break;
            }
        }
        
        SCANNER.close();
        System.out.println("Программа завершена-c. До свидания-c!");
    }

    private static void printMenu() {
        System.out.println("\n=== Главное меню ===");
        System.out.println("1 - Задание 1: Линия и Квадрат");
        System.out.println("2 - Задание 2: Неизменяемый массив");
        System.out.println("3 - Задание 3: Трехмерная точка");
        System.out.println("4 - Задание 4: Точки с характеристиками");
        System.out.println("5 - Задание 5: Сложение чисел");
        System.out.println("6 - Задание 6: Сравнение линий");
        System.out.println("7 - Задание 7: Клонирование линий");
        System.out.println("8 - Задание 8: Возведение в степень");
        System.out.println("0 - Выход");
    }

    // Задание 1: Линия и Квадрат
    private static void demonstrateTask1() {
        System.out.println("\n=== Задание 1: Линия и Квадрат ===");
        
        // Демонстрация Линии
        System.out.println("\n--- Линия ---");
        final Point p1 = new Point(
            readInt("Введите x1: "), 
            readInt("Введите y1: ")
        );
        final Point p2 = new Point(
            readInt("Введите x2: "), 
            readInt("Введите y2: ")
        );
        
        final Line line = new Line(p1, p2);
        System.out.println("Создана: " + line);
        System.out.println("Длина линии: " + line.getLength());
        
        // Изменение координат
        final Point newStart = new Point(
            readInt("Введите новый x начала: "), 
            readInt("Введите новый y начала: ")
        );
        line.setStart(newStart);
        System.out.println("После изменения начала: " + line);
        
        // Демонстрация Квадрата
        System.out.println("\n--- Квадрат ---");
        final Point squarePoint = new Point(
            readInt("Введите x верхнего левого угла: "), 
            readInt("Введите y верхнего левого угла: ")
        );
        final int side = readInt("Введите длину стороны: ");
        
        final Square square = new Square(squarePoint, side);
        System.out.println("Создан: " + square);
    }

    // Задание 2: Неизменяемый массив
    private static void demonstrateTask2() {
        System.out.println("\n=== Задание 2: Неизменяемый массив ===");
        
        System.out.println("Создание массива через фабричный метод:");
        final IntList list1 = IntList.of(1, 2, 3, 4, 5);
        System.out.println("list1: " + list1);
        
        System.out.println("Создание копии массива:");
        final IntList list2 = new IntList(list1);
        System.out.println("list2 (копия): " + list2);
        
        System.out.println("Пустой массив:");
        final IntList emptyList = IntList.of();
        System.out.println("emptyList: " + emptyList);
        System.out.println("Пуст ли массив? " + emptyList.isNull());
        
        // Получение значения по индексу
        final int maxIndex = list1.getLength() - 1;
        final int index = readInt(
            "Введите индекс для получения значения (0-" + maxIndex + "): "
        );
        
        try {
            final int value = list1.getValueInN(index);
            System.out.println("Значение в позиции " + index + ": " + value);
        } catch (final ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        
        System.out.println("Размер list1: " + list1.getLength());
        
        // Демонстрация неизменяемости
        System.out.println("\nПроверка неизменяемости:");
        final int[] extracted = list1.getArr();
        extracted[0] = 999;
        System.out.println("Исходный список не изменился: " + list1);
    }

    // Задание 3: Трехмерная точка
    private static void demonstrateTask3() {
        System.out.println("\n=== Задание 3: Трехмерная точка ===");
        
        final int x = readInt("Введите x: ");
        final int y = readInt("Введите y: ");
        final int z = readInt("Введите z: ");
        
        final Point3D point3D = new Point3D(x, y, z);
        System.out.println("Создана: " + point3D);
        System.out.println(
            "Координаты: x=" + point3D.getX() 
            + ", y=" + point3D.getY() 
            + ", z=" + point3D.getZ()
        );
    }

    // Задание 4: Точки с характеристиками
    private static void demonstrateTask4() {
        System.out.println("\n=== Задание 4: Точки с характеристиками ===");
        
        System.out.println("Создание точки с одной координатой (Point1D):");
        final Point1D point1 = new Point1D(
            readInt("Введите x: "),
            readString("Введите цвет: "),
            readString("Введите время: ")
        );
        
        System.out.println("Создание трёхмерной точки (Point3D):");
        final Point3D point3 = new Point3D(
            readInt("Введите x: "),
            readInt("Введите y: "),
            readInt("Введите z: ")
        );
        
        System.out.println("\nСозданные точки:");
        System.out.println("Point1D: " + point1);
        System.out.println("Point3D: " + point3);
        System.out.println("Описание Point1D: " + point1.getDescription());
    }

    // Задание 5: Сложение чисел
    private static void demonstrateTask5() {
        System.out.println("\n=== Задание 5: Сложение чисел ===");
        
        final CalculateSum calculator = new CalculateSum();
        
        final int count = readInt("Введите количество чисел для сложения: ");
        
        if (count <= 0) {
            System.out.println("Количество чисел должно быть положительным!");
            return;
        }
        
        final double[] numbers = new double[count];
        
        for (int i = 0; i < count; i++) {
            final int choice = readInt(
                "В каком виде будет вводиться значение? "
                + "1 - вещественное число, 2 - обыкновенная дробь: "
            );
            
            switch (choice) {
                case 1:
                    numbers[i] = readDouble("Введите число " + (i + 1) + ": ");
                    break;
                case 2:
                    final String input = readString(
                        "Введите дробь в формате n/m: "
                    );
                    final String[] parts = input.split("/");
                    
                    if (parts.length == 2) {
                        final double num = Double.parseDouble(parts[0]);
                        final double den = Double.parseDouble(parts[1]);
                        numbers[i] = num / den;
                    } else {
                        System.out.println("Неверный формат! Будет 0.");
                        numbers[i] = 0;
                    }
                    break;
                default:
                    System.out.println("Неверный выбор! Будет 0.");
                    numbers[i] = 0;
                    break;
            }
        }
        
        try {
            final double sum = calculator.findSum(numbers);
            System.out.println("Сумма чисел: " + sum);
        } catch (final IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Задание 6: Сравнение линий
    private static void demonstrateTask6() {
        System.out.println("\n=== Задание 6: Сравнение линий ===");
        
        System.out.println("Создание первой линии:");
        final Point p1 = new Point(
            readInt("Введите x1: "), 
            readInt("Введите y1: ")
        );
        final Point p2 = new Point(
            readInt("Введите x2: "), 
            readInt("Введите y2: ")
        );
        final Line line1 = new Line(p1, p2);
        
        System.out.println("Создание второй линии:");
        final Point p3 = new Point(
            readInt("Введите x1: "), 
            readInt("Введите y1: ")
        );
        final Point p4 = new Point(
            readInt("Введите x2: "), 
            readInt("Введите y2: ")
        );
        final Line line2 = new Line(p3, p4);
        
        System.out.println("Линия 1: " + line1);
        System.out.println("Линия 2: " + line2);
        System.out.println("Линии равны? " + line1.equals(line2));
        
        // Создание идентичной линии для демонстрации
        final Line line3 = new Line(
            new Point(p1.getX(), p1.getY()), 
            new Point(p2.getX(), p2.getY())
        );
        System.out.println("Линия 3 (копия линии 1): " + line3);
        System.out.println("Линия 1 и Линия 3 равны? " + line1.equals(line3));
    }

    // Задание 7: Клонирование линий
    private static void demonstrateTask7() {
        System.out.println("\n=== Задание 7: Клонирование линий ===");
        
        final Point p1 = new Point(
            readInt("Введите x1: "), 
            readInt("Введите y1: ")
        );
        final Point p2 = new Point(
            readInt("Введите x2: "), 
            readInt("Введите y2: ")
        );
        final Line originalLine = new Line(p1, p2);
        
        System.out.println("Оригинальная линия: " + originalLine);
        
        try {
            final Line clonedLine = originalLine.clone();
            System.out.println("Клонированная линия: " + clonedLine);
            System.out.println(
                "Это один и тот же объект? " + (originalLine == clonedLine)
            );
            System.out.println(
                "Объекты равны по содержанию? " 
                + originalLine.equals(clonedLine)
            );
            
            // Изменяем клон и проверяем, что оригинал не изменился
            final Point newPoint = new Point(100, 100);
            clonedLine.setStart(newPoint);
            System.out.println("\nПосле изменения клона:");
            System.out.println("Оригинал: " + originalLine);
            System.out.println("Клон: " + clonedLine);
            
        } catch (final RuntimeException e) {
            System.out.println("Ошибка при клонировании: " + e.getMessage());
        }
    }

	private static void demonstrateTask8() {
		System.out.println("\n=== Задание 8: Возведение в степень ===");
		
		final int x = readInt("Введите основание (X): ");
		final int y = readInt("Введите показатель (Y): ");
		
		try {
			final double result = TerminalPow.calculatePow(
				String.valueOf(x), 
				String.valueOf(y)
			);
			System.out.println(x + " ^ " + y + " = " + result);
		} catch (final NumberFormatException e) {
			System.out.println("Ошибка: " + e.getMessage());
		}
	}

    // Вспомогательные методы для ввода
    private static int readInt(final String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(SCANNER.nextLine());
            } catch (final NumberFormatException e) {
                System.out.println("Ошибка! Введите целое число.");
            }
        }
    }

    private static double readDouble(final String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(SCANNER.nextLine());
            } catch (final NumberFormatException e) {
                System.out.println("Ошибка! Введите число.");
            }
        }
    }

    private static String readString(final String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine();
    }
}