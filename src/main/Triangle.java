package main;

import shapes.TriangleShape;


public class Triangle extends TriangleShape {
	
	public Triangle(double aSide, double bSide, double cSide) {
		super(aSide, bSide, cSide); 
	}
	
	public void info() {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры треугольника: a = %f, b = %f, с = %f\n" +
			"----------------------------------------\n\n", 
			this.getSideA(), 
			this.getSideB(), 
			this.getSideC()
		);
	}
	
	public void menu() {
		System.out.println(
			"Выберите действие:\n" +
			"1) Периметр P = a + b + c\n" +
			"2) Площадь  S = p * (p − a) * (p − b) * (p − c)\n" +
			"3) Длина описанной окружности C = 2 * π * R\n" +
			"4) Ввести новые параметры\n" +
			"5) Выход\n" +
			"\n" +
			"Ваш выбор: "
		);
	}
		
	public void perimeterInfo() {
		System.out.printf(
			"\nПериметр:\n" +
			"P = a + b + c = %f + %f + %f = %f\n", 
			this.getSideA(), 
			this.getSideB(), 
			this.getSideC(), 
			this.perimeter()
		);
	}
	
	public void areaInfo() {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = p * (p − a) * (p − b) * (p − c) = p * (p − a) * (p − b) * (p − c) = %f\n", 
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
	
	public void circumScribeInfo() {
		System.out.printf(
			"\nОписаная окружность:\n" + 
			"C = 2 PI * R = 2 * 3.14 * %f = %f\n",
			this.radiusCircumscribeCircle(),
			this.lengthCircumscribeCircle()
		);
	}
}
