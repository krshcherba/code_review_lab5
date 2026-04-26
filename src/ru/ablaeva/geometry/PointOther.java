package ru.ablaeva.geometry;

import java.util.Objects;

/**
 * абстрактный класс точки с цветом и временем создания
 */
public abstract class PointOther {

    protected final int x;
    protected final int y;
    protected final int z;
    protected final String color;
    protected final String startTime;

    /**
     * конструктор для одномерной точки
     *
     * @param x         координата X
     * @param color     цвет точки
     * @param startTime время создания
     */
    protected PointOther(final int x, final String color, final String startTime) {
        this(x, 0, 0, color, startTime);
    }

    /**
     * конструктор для двумерной точки
     *
     * @param x         координата X
     * @param y         координата Y
     * @param color     цвет точки
     * @param startTime время создания
     */
    protected PointOther(final int x, final int y, final String color,
                         final String startTime) {
        this(x, y, 0, color, startTime);
    }

    /**
     * конструктор для трёхмерной точки
     *
     * @param x         координата X
     * @param y         координата Y
     * @param z         координата Z
     * @param color     цвет точки
     * @param startTime время создания
     */
    protected PointOther(final int x, final int y, final int z,
                         final String color, final String startTime) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.color = color;
        this.startTime = startTime;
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
     * возвращает координату Z
     *
     * @return координата Z
     */
    public int getZ() {
        return z;
    }

    /**
     * возвращает цвет точки
     *
     * @return цвет
     */
    public String getColor() {
        return color;
    }

    /**
     * возвращает время создания
     *
     * @return время создания
     */
    public String getStartTime() {
        return startTime;
    }

    /**
     * возвращает описание типа точки
     *
     * @return текстовое описание
     */
    public abstract String getDescription();

    /**
     * сравнивает две точки по всем полям
     *
     * @param obj объект для сравнения
     * @return true если все поля совпадают
     */
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        final PointOther other = (PointOther) obj;

        return this.x == other.x
            && this.y == other.y
            && this.z == other.z
            && this.color.equals(other.color)
            && this.startTime.equals(other.startTime);
    }

    /**
     * возвращает хеш-код точки
     *
     * @return хеш-код на основе всех полей
     */
    @Override
    public int hashCode() {
        return Objects.hash(x, y, z, color, startTime);
    }
}