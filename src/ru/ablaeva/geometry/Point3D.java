package ru.ablaeva.geometry;

import java.util.Objects;

/**
 * класс представляет трёхмерную точку с целыми координатами
 */
public class Point3D extends Point {

    private final int z;

    /**
     * создаёт трёхмерную точку с заданными координатами
     *
     * @param x координата X
     * @param y координата Y
     * @param z координата Z
     */
    public Point3D(final int x, final int y, final int z) {
        super(x, y);
        this.z = z;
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
     * возвращает текстовое представление трёхмерной точки
     *
     * @return строка вида "{x, y, z}"
     */
    @Override
    public String toString() {
        return "{" + getX() + ", " + getY() + ", " + z + "}";
    }

    /**
     * сравнивает две трёхмерные точки на равенство координат
     *
     * @param obj объект для сравнения
     * @return true если все координаты совпадают
     */
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        final Point3D other = (Point3D) obj;

        return this.getX() == other.getX()
            && this.getY() == other.getY()
            && this.z == other.z;
    }

    /**
     * возвращает хеш-код трёхмерной точки
     *
     * @return хеш-код на основе всех координат
     */
    @Override
    public int hashCode() {
        return Objects.hash(getX(), getY(), z);
    }
}