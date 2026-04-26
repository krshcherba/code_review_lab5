package ru.ablaeva.geometry;

/**
 * одномерная точка с цветом и временем
 */
public class Point1D extends PointOther {

    /**
     * создаёт одномерную точку
     *
     * @param x         координата
     * @param color     цвет
     * @param startTime время создания
     */
    public Point1D(final int x, final String color, final String startTime) {
        super(x, color, startTime);
    }

    @Override
    public String getDescription() {
        return "Одномерная точка";
    }

    @Override
    public String toString() {
        return "Точка{" + getX() + "} цвет: " + getColor()
            + " время: " + getStartTime();
    }
}