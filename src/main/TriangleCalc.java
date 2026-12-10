package main;
import java.util.Scanner;

import shapes.TriangleShape;


public class TriangleCalc extends TriangleShape {
	Scanner inScanner;
	
	public TriangleCalc(Scanner inScanner) {
		this.inScanner = inScanner;
		inputSides();
		showParams();
		chooiceAction();
	}
	
	public void inputSides() {
		System.out.print("Введите длину треугольника a: ");
		double aSide = this.inScanner.nextDouble();
		this.setSideA(aSide);
		
		System.out.print("Введите ширину треугольника b: ");
		double bSide = this.inScanner.nextDouble();
		this.setSideB(bSide);
		
		System.out.print("Введите ширину треугольника b: ");
		double cSide = this.inScanner.nextDouble();
		this.setSideC(cSide);
	}
	
	public void showParams() {
		System.out.printf(
			"\n----------------------------------------\n" +
			"Параметры треугольника: a = %f, b = %f, с = %f\n" +
			"----------------------------------------\n\n", 
			this.getSideA(), this.getSideB(), this.getSideC()
		);
	}
	
	public void chooiceAction() {
		System.out.println(
			"Выберите действие:\n" +
			"1) Периметр P = a + b + c\n" +
			"2) Площадь  S = p * (p − a) * (p − b) * (p − c)\n" +
			"3) Длина описанной окружности C = 2 * π * R\n" +
			"4) Ввести новые параметры\n" +
			"5) Выход\n"
		);
		
		System.out.print("Ваш выбор: ");
		int chooice = this.inScanner.nextInt();

		switch (chooice) {
			case 1: {
				System.out.printf(
					"\nПериметр:\n" +
					"P = a + b + c = %f + %f + %f = %f\n", 
					this.getSideA(), this.getSideB(), this.getSideC(), this.perimeter()
				);
				break;
			}
			case 2: {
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
				break;
			}
			case 3: {
				System.out.printf(
					"\nОписаная окружность:\n" + 
					"C = 2 PI * R = 2 * 3.14 * %f = %f\n",
					this.radiusCircumscribeCircle(),
					this.lengthCircumscribeCircle()
				);
				break;
			}
			case 4: {
				inputSides();
				showParams();
				chooiceAction();
				break;
			}
			case 5: {
				return;
			}
			default: {
				throw new IllegalArgumentException("Unexpected value: " + chooice); 
			}
		}
	}
}
