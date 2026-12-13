package main;

import java.util.Scanner;


// Точка входа в приложение
public class App {
	public static StateEnum currentState = StateEnum.RUN;
	public static StateEnum previousState = StateEnum.RUN;
	public static Scanner scanner = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println(
			"========================================\n" + 
			"Rectangle CLI Calculator                \n" + 
			"========================================\n"		
		);
		
		while (currentState != StateEnum.TERMINATED) {
			switch (currentState) {
			case StateEnum.RUN -> mainMenuPage();
			case StateEnum.MAIN_MENU_PAGE -> mainMenuPage();
			case StateEnum.NEXT_MENU_PAGE -> nextMenuPage();
			case StateEnum.RECTANGLE_PAGE -> rectangleCalc();
			case StateEnum.TRIANGLE_PAGE -> triangleCalc();
			case StateEnum.CIRCLE_PAGE -> circleCalc();
			default -> System.out.println("Неизвестное состояние!");
			}
		}
		
		scanner.close();
	}
	
	private static void nextMenuPage() {
		System.out.println(
			"----------------------------------------\n" + 
			"Хотите продолжить вычисления?           \n" + 
			"----------------------------------------\n" +
			"1) Продолжить\n" +
			"2) Выйти в главное меню\n" +
			"\n" +
			"Ваш выбор: "
		);
		
		int choice = scanner.nextInt();
		switch (choice) {
		case 1 -> currentState = previousState;
		case 2 -> currentState = StateEnum.MAIN_MENU_PAGE;
		}
	}

	private static void mainMenuPage() {
		previousState = currentState;
		
		System.out.println(
			"----------------------------------------\n" + 
			"Выберите геометрическую фигуру:         \n" + 
			"----------------------------------------\n" +
			"1) Прямоугольник\n" +
			"2) Квадрат\n" +
			"3) Треугольник\n" +
			"4) Окружность\n" +
			"5) Выход\n" +
			"\n" +
			"Ваш выбор: "
		);
		
		int choice = scanner.nextInt();
		switch (choice) {
		case 1 -> currentState = StateEnum.RECTANGLE_PAGE;
		case 2 -> currentState = StateEnum.RECTANGLE_PAGE;
		case 3 -> currentState = StateEnum.TRIANGLE_PAGE;
		case 4 -> currentState = StateEnum.CIRCLE_PAGE;
		case 5 -> currentState = StateEnum.TERMINATED;
		default -> System.out.println("Неизвестное состояние!");
		}
	}
	
	public static void rectangleCalc() {
		previousState = currentState;
		
		System.out.print("Введите длину прямоугольника a: ");
		double aSide = scanner.nextDouble();
		
		System.out.print("Введите ширину прямоугольника b: ");
		double bSide = scanner.nextDouble();

		Rectangle rectangle = new Rectangle(aSide, bSide);
		rectangle.info();
		rectangle.menu();
		
		Scanner scanner = new Scanner(System.in);
		int choice = scanner.nextInt();
		switch (choice) {
		case 1 -> rectangle.perimeterInfo();
		case 2 -> rectangle.areaInfo();
		case 3 -> rectangle.diagonalInfo();
		case 4 -> rectangle.circumscribeCircleInfo();
		case 5 -> rectangle.inscribeCircleInfo();
		default -> System.out.println("Неизвестное состояние!");
		}
		
		currentState = StateEnum.NEXT_MENU_PAGE;
	}
	
	private static void triangleCalc() {
		previousState = currentState;
		
		System.out.print("Введите длину прямоугольника a: ");
		double aSide = scanner.nextDouble();
		
		System.out.print("Введите ширину прямоугольника b: ");
		double bSide = scanner.nextDouble();

		System.out.print("Введите ширину прямоугольника b: ");
		double cSide = scanner.nextDouble();
		
		Triangle triangle = new Triangle(aSide, bSide, cSide);
		triangle.info();
		triangle.menu();
		
		Scanner scanner = new Scanner(System.in);
		int choice = scanner.nextInt();
		switch (choice) {
		case 1 -> triangle.perimeter();
		case 2 -> triangle.area();
		case 3 -> triangle.lengthCircumscribeCircle();
		default -> System.out.println("Неизвестное состояние!");
		}
		
		currentState = StateEnum.NEXT_MENU_PAGE;
	}

	private static void circleCalc() {
		previousState = currentState;
		
		System.out.print("Введите радиус окружности a: ");
		double radius = scanner.nextDouble();
		
		Circle circle = new Circle(radius);
		circle.info();
		circle.menu();
		
		Scanner scanner = new Scanner(System.in);
		int choice = scanner.nextInt();
		switch (choice) {
		case 1 -> circle.lengthCircleInfo();
		case 2 -> circle.areaInfo();
		case 3 -> circle.diameterInfo();
		default -> System.out.println("Неизвестное состояние!");
		}
		
		currentState = StateEnum.NEXT_MENU_PAGE;
	}
}
