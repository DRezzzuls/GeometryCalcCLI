package main.models;


import main.models.AbstractShapes.RectangleShape;


/* Класс Rectangle родительский абстрактный класс RectangleShape.
 * 1) Использует методы родительского класса для расчетов.
 * 2) Проверяет возможность существования геометрической фигуры с введенными параметрами.
 * 3) Предоставляет методы форматированного вывода расчетов.
 * с указанием формул, параметров, учавствующих в расчетах, результат расчетов.
 */

public class Rectangle extends RectangleShape {
	
	public Rectangle(double aSide, double bSide) {
		super(aSide, bSide);
		this.validAboveZero(aSide, bSide);
	}
	
	// Форматированный вывод параметров фигуры
	public void info() {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры прямоугольника: a = %.2f, b = %.2f\n" +
			"----------------------------------------\n\n", 
			this.getSideA(), this.getSideB()
		);
	}
	
	// Форматированный вывод расчетов площади
	public void areaInfo() {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = a * b = %.2f * %.2f = %.2f\n", 
			this.getSideA(), this.getSideB(), this.area()
		);
	}

	// Форматированный вывод расчетов периметра	
	public void perimeterInfo() {
		System.out.printf(
			"\nПериметр:\n" +
			"P = 2(a + b) = 2(%.2f + %.2f) = %.2f\n", 
			this.getSideA(), this.getSideB(), this.perimeter()
		);
	}
	
	// Форматированный вывод расчетов диагонали
	public void diagonalInfo() {
		System.out.printf(
			"\nДиагональ:\n" +
			"d = sqrt(a^2 + b^2) = sqrt(%.2f^2 + %.2f^2) = %.2f\n", 
			this.getSideA(), this.getSideB(), this.diagonal()
		);
	}
	
	// Форматированный вывод расчетов описанной окружности
	public void circumscribeCircleInfo() {
		System.out.printf(
			"\nОписанная окружность:\n" + 
			"C = π * d = π * %.2f = %.2f\n",
			this.diagonal(), this.circumscribeCircle()
		);
	}
	
	// Форматированный вывод расчетов вписанной окружности
	public void inscribeCircleInfo() {
		this.validQuadrate(getSideB(), getSideA());	
		System.out.printf(
			"\nВписанная окружность:\n" +
			"R = a / 2 = a / %.2f = %.2f\n",
			this.getSideA(), this.inscribeCircle()
		);
	}
}
