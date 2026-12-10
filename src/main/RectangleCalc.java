package main;

import java.util.Scanner;
import java.lang.Throwable;
import shapes.RectangleShape;

public class RectangleCalc extends RectangleShape{
	Scanner inScanner;
	
	public RectangleCalc(Scanner inScanner) {
		this.inScanner = inScanner;
		inputSides();
		showParams();
		chooiceAction();
	}
	
	public void inputSides() {
		System.out.print("Введите длину прямоугольника a: ");
		double aSide = this.inScanner.nextDouble();
		this.setSideA(aSide);
		
		System.out.print("Введите ширину прямоугольника b: ");
		double bSide = this.inScanner.nextDouble();
		this.setSideB(bSide);
	}
	
	public void showParams() {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры прямоугольника: a = %f, b = %f\n" +
			"----------------------------------------\n\n", 
			this.getSideA(), this.getSideB()
		);
	}
	
	public void chooiceAction() {
		System.out.println(
			"Выберите действие:\n" +
			"1) Периметр P = 2(a + b)\n" +
			"2) Площадь  S = a * b\n" +
			"3) Диагональ d = sqrt(a^2 + b^2)\n" +
			"4) Длина описанной окружности C = π * d\n" +
			"5) Радиус вписанной окружности R = a / 2 (только квадрат)\n" +
			"6) Ввести новые параметры\n" +
			"7) Выход\n"
		);
		
		System.out.print("Ваш выбор: ");
		int chooice = this.inScanner.nextInt();

		switch (chooice) {
			case 1: {
				System.out.printf(
					"\nПериметр:\n" +
					"P = 2(a + b) = 2(%f + %f) = %f\n", 
					this.getSideA(), this.getSideB(), this.perimeter()
				);
				break;
			}
			case 2: {
				System.out.printf(
					"\nПлощадь:\n" +
					"S = a * b = %f * %f = %f\n", 
					this.getSideA(), this.getSideB(), this.area()
				);
				break;
			}
			case 3: {
				System.out.printf(
					"\nДиагональ:\n" +
					"d = sqrt(a^2 + b^2) = sqrt(%f^2 + %f^2) = %f\n", 
					this.getSideA(), this.getSideB(), this.diagonal()
				);
				break;
			}
			case 4: {
				System.out.printf(
					"\nОписаная окружность:\n" + 
					"C = π * d = π * %f = %f\n",
					this.diagonal(), this.circumscribeCircle()
				);
				break;
			}
			case 5: {
				System.out.printf(
					"\nВписанная окружность:\n" +
					"C = a / 2 = a / %f = %f\n",
					this.getSideA(), this.inscribeCircle()
				);
				break;
			}
			case 6: {
				inputSides();
				showParams();
				chooiceAction();
				break;
			}
			case 7: {
				return;
			}
			default: {
				throw new IllegalArgumentException("Unexpected value: " + chooice); 
			}
		}
	}
}
