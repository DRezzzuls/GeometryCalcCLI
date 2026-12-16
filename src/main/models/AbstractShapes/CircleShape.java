package main.models.AbstractShapes;


/* Абстрактный класс CircleShape родительский абстрактный класс Shape.
 * 1) Реализует методы родительского класса (area, perimeter).
 * 2) Принимает на вход начальные значения private-параметров.
 * 2) setter-getter методы для работы с private-параметрами.
 * 3) Содержит методы с реализацией расчетов и валидацией геометрической фигуры.
 */

public abstract class CircleShape extends Shape {
	
	// Радиус окружности
	private double radius;
	

	public CircleShape(double radius) {
		this.radius = radius;
	}
	
	
	// Проверка на значения > 0;
	protected void validAboveZero(double radius) {
		if (radius < 0) { 
			throw new IllegalArgumentException("Радиус не может быть отрицательным!"); 
		}
	}
	
	
	// Присвоить радиус окружности  
	public void setRadius(double radius) {
		this.radius = radius;
	}
	
	// Получить радиус окружности
	public double getRadius() {
		return this.radius;
	}
	
	
	// Расчет площади окружности
	@Override
	public double area() {
		return Math.PI * Math.pow(this.radius, 2);
	}
	
	// Расчет периметра окружности
	@Override
	public double perimeter() {
		return 0;
	}

	// Расчет длинны окружности
	public double lengthCircle() {
		return 2 * Math.PI * this.radius;
	}
	
	// Расчитать диаметр окружности
	public double diamerer() {
		 return this.radius;
	}

}
