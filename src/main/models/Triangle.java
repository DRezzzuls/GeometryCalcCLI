package main.models;


import main.models.AbstractShapes.TriangleShape;


/* Класс Triangle родительский абстрактный класс TriangleShape.
 * 1) Использует методы родительского класса для расчетов.
 * 2) Проверяет возможность существования геометрической фигуры с введенными параметрами.
 * 3) Предоставляет методы форматированного вывода расчетов.
 * с указанием формул, параметров, учавствующих в расчетах, результат расчетов.
 */

public class Triangle extends TriangleShape {
	
	public Triangle(double aSide, double bSide, double cSide) {
		super(aSide, bSide, cSide); 
		this.validAboveZero(aSide, bSide, cSide);
		this.validTriangle(aSide, bSide, cSide);
	}
	
	// Форматированный вывод параметров фигуры
	public void info() {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры треугольника: a = %.2f, b = %.2f, с = %.2f\n" +
			"----------------------------------------\n\n", 
			this.getSideA(), 
			this.getSideB(), 
			this.getSideC()
		);
	}
	
	// Форматированный вывод расчетов периметра	
	public void perimeterInfo() {
		System.out.printf(
			"\nПериметр:\n" +
			"P = a + b + c = %.2f + %.2f + %.2f = %.2f\n", 
			this.getSideA(), 
			this.getSideB(), 
			this.getSideC(), 
			this.perimeter()
		);
	}
	
	// Форматированный вывод расчетов площади
	public void areaInfo() {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = sqrt(p * (p − a) * (p − b) * (p − c)) = sqrt(%.2f * (%.2f − %.2f) * (%.2f − %.2f) * (%.2f − %.2f)) = %.2f\n", 
			this.seimPerimeter(),
			this.seimPerimeter(),
			this.getSideA(), 
			this.seimPerimeter(),
			this.getSideB(),
			this.seimPerimeter(),
			this.getSideC(), 
			this.area()
		);
	}
	
	// Форматированный вывод расчетов описанной окружности
	public void circumScribeInfo() {
		System.out.printf(
			"\nОписаная окружность:\n" + 
			"C = 2 PI * R = 2 * 3.14 * %.2f = %.2f\n",
			this.radiusCircumscribeCircle(),
			this.lengthCircumscribeCircle()
		);
	}
}
