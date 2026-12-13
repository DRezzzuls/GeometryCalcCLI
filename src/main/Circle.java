package main;

import java.util.Scanner;

import shapes.CircleShape;

public class Circle extends CircleShape{
	Scanner inScanner;
	
	public Circle(double radius) {
		super(radius);
	}
	
	public void info() {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры окружности: R = %f\n" +
			"----------------------------------------\n\n", 
			this.getRadius()
		);
	}
	
	public void menu() {
		System.out.println(
			"Выберите действие:\n" +
			"1) Длинна окружности P = 2(a + b)\n" +
			"2) Площадь  S = a * b\n" +
			"3) Диаметр d = r^2\n" +
			"4) Ввести новые параметры\n" +
			"5) Выход\n" +
			"\n" +
			"Ваш выбор: "
		);
	}

	public void areaInfo() {
		System.out.printf(
			"\nПлощадь:\n" +
			"S = PI * r^2 = 3.14 * %f^2 = %f\n", 
			this.getRadius(), this.area()
		);
	}
	
	public void lengthCircleInfo() {
		System.out.printf(
			"\nДлинна окружности:\n" +
			"С = 2 * PI * r = 2 * 3.14 * %f = %f\n", 
			this.getRadius(), this.lengthCircle()
		);
	}
	
	
	public void diameterInfo() {
		System.out.printf(
			"\nДиаметр:\n" +
			"d = r^2 = %f^2 = %f\n", 
			this.getRadius(), this.diamerer()
		);
	}
}
