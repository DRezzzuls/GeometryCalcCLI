package main.models;


import main.models.AbstractShapes.CircleShape;


/* Класс Circle родительский абстрактный класс CircleShape.
 * 1) Использует методы родительского класса для расчетов.
 * 2) Проверяет возможность существования геометрической фигуры с введенными параметрами.
 * 3) Предоставляет методы форматированного вывода расчетов.
 * с указанием формул, параметров, учавствующих в расчетах, результат расчетов.
 */

public class Circle extends CircleShape {
	
	public Circle(double radius) {
		super(radius);
		this.validAboveZero(radius);
	}
	
	// Форматированный вывод параметров фигуры
	public void info() {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры окружности: R = %.2f\n" +
			"----------------------------------------\n\n", 
			this.getRadius()
		);
	}

	// Форматированный вывод расчетов площади
	public void areaInfo() {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = PI * r ^ 2 = 3.14 * %.2f ^ 2 = %.2f\n", 
			this.getRadius(), this.area()
		);
	}
	
	// Форматированный вывод расчетов длинны
	public void lengthCircleInfo() {
		System.out.printf(
			"\nДлинна окружности:\n" +
			"С = 2 * PI * r = 2 * 3.14 * %.2f = %.2f\n", 
			this.getRadius(), this.lengthCircle()
		);
	}
	
	// Форматированный вывод расчетов диаметра
	public void diameterInfo() {
		System.out.printf(
			"\nДиаметр:\n" +
			"d = 2 * r = 2 * %.2f = %.2f\n", 
			this.getRadius(), this.diamerer()
		);
	}
}
