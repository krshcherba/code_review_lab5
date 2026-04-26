package ru.ablaeva.geometry;

import java.util.Objects;

/**
 * класс представляет отрезок линии с двумя точками
 */
public class Line implements Cloneable {

    private Point a;
    private Point b;

    /**
     * создаёт линию по двум точкам
     *
     * @param start начальная точка
     * @param end   конечная точка
     */
    public Line(final Point start, final Point end) {
        this.a = new Point(start.getX(), start.getY());
        this.b = new Point(end.getX(), end.getY());
    }

    /**
     * создаёт линию по координатам двух точек
     *
     * @param x1 координата X начальной точки
     * @param y1 координата Y начальной точки
     * @param x2 координата X конечной точки
     * @param y2 координата Y конечной точки
     */
    public Line(final int x1, final int y1, final int x2, final int y2) {
        this(new Point(x1, y1), new Point(x2, y2));
    }

    /**
     * возвращает начальную точку линии
     *
     * @return копия начальной точки
     */
    public Point getStart() {
        return new Point(a.getX(), a.getY());
    }

    /**
     * возвращает конечную точку линии
     *
     * @return копия конечной точки
     */
    public Point getEnd() {
        return new Point(b.getX(), b.getY());
    }

    /**
     * изменяет начальную точку линии
     *
     * @param start новая начальная точка
     */
    public void setStart(final Point start) {
        this.a = new Point(start.getX(), start.getY());
    }

    /**
     * изменяет конечную точку линии
     *
     * @param end новая конечная точка
     */
    public void setEnd(final Point end) {
        this.b = new Point(end.getX(), end.getY());
    }

    /**
     * возвращает длину линии (округлённую до целого)
     *
     * @return длина линии
     */
    public int getLength() {
        final int dx = b.getX() - a.getX();
        final int dy = b.getY() - a.getY();
        final double length = Math.sqrt(dx * dx + dy * dy);

        return (int) Math.round(length);
    }

    /**
     * возвращает текстовое представление линии
     *
     * @return строка вида "Линия от (x;y) до (x;y)"
     */
    @Override
    public String toString() {
        return "Линия от " + a + " до " + b;
    }

    /**
     * сравнивает две линии на равенство
     *
     * @param obj объект для сравнения
     * @return true если точки совпадают
     */
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        final Line other = (Line) obj;

        return this.a.getX() == other.a.getX()
            && this.a.getY() == other.a.getY()
            && this.b.getX() == other.b.getX()
            && this.b.getY() == other.b.getY();
    }

    /**
     * возвращает хеш-код линии
     *
     * @return хеш-код на основе точек
     */
    @Override
    public int hashCode() {
        return Objects.hash(a, b);
    }

    /**
     * создаёт глубокую копию линии
     *
     * @return клон линии
     */
    @Override
    public Line clone() {
        try {
            final Line clonedLine = (Line) super.clone();
            clonedLine.a = new Point(this.a.getX(), this.a.getY());
            clonedLine.b = new Point(this.b.getX(), this.b.getY());

            return clonedLine;
        } catch (final CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}