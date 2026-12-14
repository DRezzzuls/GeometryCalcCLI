package main;


import shapes.RectangleShape;


public class Rectangle extends RectangleShape {
	public Rectangle(double aSide, double bSide) {
		super(aSide, bSide);
		
	}
	
	public void info() {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры прямоугольника: a = %f, b = %f\n" +
			"----------------------------------------\n\n", 
			this.getSideA(), this.getSideB()
		);
	}
	
	public void menu() {
		System.out.print(
			"Выберите действие:\n" +
			"1) Периметр P = 2(a + b)\n" +
			"2) Площадь  S = a * b\n" +
			"3) Диагональ d = sqrt(a^2 + b^2)\n" +
			"4) Длина описанной окружности C = π * d\n" +
			"5) Радиус вписанной окружности R = a / 2 (только квадрат)\n" +
			"6) Ввести новые параметры\n" +
			"7) Выход\n" +
			"\n" +
			"Ваш выбор: "
		);
	}
	
	public void areaInfo() {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = a * b = %f * %f = %f\n", 
			this.getSideA(), this.getSideB(), this.area()
		);
	}

	public void perimeterInfo() {
		System.out.printf(
			"\nПериметр:\n" +
			"P = 2(a + b) = 2(%f + %f) = %f\n", 
			this.getSideA(), this.getSideB(), this.perimeter()
		);
	}
	
	public void diagonalInfo() {
		System.out.printf(
			"\nДиагональ:\n" +
			"d = sqrt(a^2 + b^2) = sqrt(%f^2 + %f^2) = %f\n", 
			this.getSideA(), this.getSideB(), this.diagonal()
		);
	}
	
	public void circumscribeCircleInfo() {
		System.out.printf(
			"\nОписаная окружность:\n" + 
			"C = π * d = π * %f = %f\n",
			this.diagonal(), this.circumscribeCircle()
		);
	}
	
	public void inscribeCircleInfo() {
		System.out.printf(
			"\nВписанная окружность:\n" +
			"C = a / 2 = a / %f = %f\n",
			this.getSideA(), this.inscribeCircle()
		);
	}	
}
