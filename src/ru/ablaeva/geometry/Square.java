package ru.ablaeva.geometry;

/**
 * класс представляет квадрат на плоскости
 */
public class Square {

    private final Point startPoint;
    private final int sideLength;

    /**
     * создаёт квадрат по начальной точке и длине стороны
     *
     * @param startPoint левая верхняя точка квадрата
     * @param sideLength длина стороны квадрата
     */
    public Square(final Point startPoint, final int sideLength) {
        // защитное копирование, чтобы квадрат не зависел от изменений точки
        this.startPoint = new Point(startPoint.getX(), startPoint.getY());
        this.sideLength = sideLength;
    }

    /**
     * создаёт квадрат по координатам и длине стороны
     *
     * @param x          координата X левой верхней точки
     * @param y          координата Y левой верхней точки
     * @param sideLength длина стороны квадрата
     */
    public Square(final int x, final int y, final int sideLength) {
        this(new Point(x, y), sideLength);
    }

    /**
     * возвращает начальную точку квадрата
     *
     * @return копия начальной точки
     */
    public Point getStartPoint() {
        return new Point(startPoint.getX(), startPoint.getY());
    }

    /**
     * возвращает длину стороны квадрата
     *
     * @return длина стороны
     */
    public int getSideLength() {
        return sideLength;
    }

    /**
     * вычисляет площадь квадрата
     *
     * @return площадь
     */
    public int getArea() {
        return sideLength * sideLength;
    }

    /**
     * вычисляет периметр квадрата
     *
     * @return периметр
     */
    public int getPerimeter() {
        return sideLength * 4;
    }

    /**
     * возвращает центр квадрата
     *
     * @return точка в центре квадрата
     */
    public Point getCenter() {
        final int centerX = startPoint.getX() + sideLength / 2;
        final int centerY = startPoint.getY() + sideLength / 2;

        return new Point(centerX, centerY);
    }

    /**
     * возвращает текстовое представление квадрата
     *
     * @return строка с описанием квадрата
     */
    @Override
    public String toString() {
        return "Квадрат в точке " + startPoint
            + " со стороной " + sideLength;
    }
}