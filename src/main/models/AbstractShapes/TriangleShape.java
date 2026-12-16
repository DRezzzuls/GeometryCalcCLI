package main.models.AbstractShapes;


/* Абстрактный класс TriangleShape родительский абстрактный класс Shape.
 * 1) Реализует методы родительского класса (area, perimeter).
 * 2) Принимает на вход начальные значения private-параметров.
 * 2) setter-getter методы для работы с private-параметрами.
 * 3) Содержит методы с реализацией расчетов и валидацией геометрической фигуры.
 */

public abstract class TriangleShape extends Shape {
	
	// Сторона a
	private double aSide;
	
	// Сторона b
	private double bSide;	
	
	// Сторона c
	private double cSide;	
	
	
	public TriangleShape(double aSide, double bSide, double cSide) {
		this.aSide = aSide;
		this.bSide = bSide;
		this.cSide = cSide;
	}
	
	
	// Проверка валидности треугольника
	protected void validTriangle(double aSide, double bSide, double cSide) {
		if ((aSide + bSide < cSide) || (aSide + cSide < bSide) || (bSide + cSide < aSide)) {
			throw new IllegalArgumentException("Заданный треугольник не может существовать!");
		}
	}
	
	// Проверка на значения > 0;
	protected void validAboveZero(double aSide, double bSide, double cSide) {
		if (aSide < 0 || bSide < 0 || cSide < 0) {
			throw new IllegalArgumentException("Стороны треугольника не могут быть отрицательными!");
		}
	}
	
	
	// Присвоить стороне a значение  
	public void setSideA(double aSide) {
		this.aSide = aSide;
	}
	
	// Присвоить стороне b значение 
	public void setSideB(double bSide) {
		this.bSide = bSide;
	}
	
	// Присвоить стороне c значение 
	public void setSideC(double cSide) {
		this.cSide = cSide;
	}
	
	
	// Получить сторону a
	public double getSideA() {
		return this.aSide;
	}
	
	// Получить сторону b
	public double getSideB() {
		return this.bSide;
	}
	
	// Получить сторону b
	public double getSideC() {
		return this.cSide;
	}
	
	
	// Расчет площади
	@Override 
	public double area() {
		double p = this.seimPerimeter();
		return Math.sqrt(p * (p - this.aSide) * (p - this.bSide) * (p - this.cSide));
	}
	
	// Расчет периметра
	@Override 
	public double perimeter() {
		return this.aSide + this.bSide + this.cSide;
	}
	
	// Расчет полупериметра
	public double seimPerimeter() {
		return this.perimeter() / 2;
	}
	
	// Расчет радиуса описанной окружности
	public double radiusCircumscribeCircle() {
		return (this.aSide * this.bSide * this.cSide) / (4 * this.area());
	}
	
	// Расчет длинны описанной окружности
	public double lengthCircumscribeCircle() {
		return 2 * Math.PI * this.radiusCircumscribeCircle(); 
	}
}
