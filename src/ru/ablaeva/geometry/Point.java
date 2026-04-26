package ru.ablaeva.geometry;

import java.util.Objects;

/**
 * класс представляет точку на плоскости с целыми координатами
 */
public class Point {

    private final int x;
    private final int y;

    /**
     * создаёт точку с заданными координатами
     *
     * @param x координата X
     * @param y координата Y
     */
    public Point(final int x, final int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * возвращает координату X
     *
     * @return координата X
     */
    public int getX() {
        return x;
    }

    /**
     * возвращает координату Y
     *
     * @return координата Y
     */
    public int getY() {
        return y;
    }

    /**
     * возвращает текстовое представление точки
     *
     * @return строка вида "{x, y}"
     */
    @Override
    public String toString() {
        return "{" + x + ", " + y + "}";
    }

    /**
     * сравнивает две точки на равенство координат
     *
     * @param obj объект для сравнения
     * @return true если координаты совпадают
     */
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        final Point other = (Point) obj;

        return this.x == other.x && this.y == other.y;
    }

    /**
     * возвращает хеш-код точки
     *
     * @return хеш-код на основе координат
     */
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}