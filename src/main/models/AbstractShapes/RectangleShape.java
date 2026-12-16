package main.models.AbstractShapes;


/* Абстрактный класс RectangleShape родительский абстрактный класс Shape.
 * 1) Реализует методы родительского класса (area, perimeter).
 * 2) Принимает на вход начальные значения private-параметров.
 * 2) setter-getter методы для работы с private-параметрами.
 * 3) Содержит методы с реализацией расчетов и валидацией геометрической фигуры.
 */

public abstract class RectangleShape extends Shape{
	
	// Сторона a
	private double aSide;
	
	// Сторона b
	private double bSide;	
	
	// Конструктор для прямоугольника
	public RectangleShape(double aSide, double bSide) {
		this.aSide = aSide;
		this.bSide = bSide;
	}
	
	// Проверка равенства сторон (нужно для квадрата)
	protected void validQuadrate(double aSide, double bSide) {
		if (aSide != bSide) {
			throw new IllegalArgumentException("Стороны прямоугольника не равны!\n");
		}
	}
	
	// Валидация отризательных параметров
	protected void validAboveZero(double aSide, double bSide) {
		if (aSide < 0 || bSide < 0) {
			throw new IllegalArgumentException("Стороны прямоугольника не могут быть отрицательными!");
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
	
	
	// Получить сторону a
	public double getSideA() {
		return this.aSide;
	}
	// Получить сторону b
	public double getSideB() {
		return this.bSide;
	}
	
	
	// Расчет площади
	@Override 
	public double area() {
		return this.aSide * this.bSide;
	}
	
	// Расчет периметра
	@Override 
	public double perimeter() {
		return 2 * (this.aSide + this.bSide);
	}
	
	// Расчет диагонали
	public double diagonal() {
		return Math.sqrt(Math.pow(aSide, 2) + Math.pow(bSide, 2));
	}
	
	// Расчет описанной окружности
	public double circumscribeCircle() {
		return Math.PI * this.diagonal();
	}

	// Расчет вписанной окружности (только для квадрата)
	public double inscribeCircle() {
		return this.aSide / 2;
	}
}
