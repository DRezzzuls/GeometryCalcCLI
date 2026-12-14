package main;

import cli.InputProvider;


public class Calculator {
	private InputProvider input;
	private Rectangle rectangle;
	private Triangle triangle;
	private Circle circle;
	
	static int retry = 0;
	static int attempt = 5;
	
	public Calculator(InputProvider input) {
		this.input = input;
		
		System.out.println(
			"========================================\n" + 
			"Rectangle CLI Calculator                \n" + 
			"========================================\n"		
		);
	}
	
	public StateEnum mainPage() {
		try {
			System.out.print(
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
		
			int choice = input.inputInt();
			switch (choice) {
				case 1 -> { return StateEnum.RECTANGLE_PAGE; }
				case 2 -> { return StateEnum.RECTANGLE_PAGE; }
				case 3 -> { return StateEnum.TRIANGLE_PAGE; }
				case 4 -> { return StateEnum.CIRCLE_PAGE; }
				case 5 -> { return StateEnum.TERMINATED; }
				default -> { return retryError(StateEnum.MAIN_MENU_PAGE); }
			}
		} catch (Throwable e) {
			System.out.println(e.getMessage());
			return retryError(StateEnum.MAIN_MENU_PAGE);
		}
	}
	
	public StateEnum rectanglePage() {
		try {
			System.out.print("Введите длину прямоугольника a: ");
			double aSide = input.inputDouble();
			
			System.out.print("Введите ширину прямоугольника b: ");
			double bSide = input.inputDouble();
			
			rectangle = new Rectangle(aSide, bSide);
			return StateEnum.RECTANGLE_CALC;
			
		} catch (Throwable e) {
			System.out.println(e.getMessage());
			return retryError(StateEnum.RECTANGLE_PAGE);
		}
		
	}
	
	public StateEnum trianglePage() {
		try {
			System.out.print("Введите длину треугольника a: ");
			double aSide = input.inputDouble();
			
			System.out.print("Введите ширину треугольника b: ");
			double bSide = input.inputDouble();
			
			System.out.print("Введите ширину треугольника с: ");
			double cSide = input.inputDouble();
			
			triangle = new Triangle(aSide, bSide, cSide);
			return StateEnum.TRIANGLE_CALC;
		
		} catch (Throwable e) {
			System.out.println(e.getMessage());
			return retryError(StateEnum.TRIANGLE_PAGE);
		}
		
	}
	
	public StateEnum circlePage() {
		try {		
			System.out.print("Введите радиус окружности: ");
			double radius = input.inputDouble();
			
			circle = new Circle(radius);
			return StateEnum.CIRCLE_CALC;
		
		} catch (Throwable e) {
			System.out.println(e.getMessage());
			return retryError(StateEnum.CIRCLE_PAGE);
		}
		
	}
	
	public StateEnum rectangleCalc() {	
		try {
			rectangle.info();
			rectangle.menu();
			
			int choice = input.inputInt();
			switch (choice) {
				case 1 -> { rectangle.perimeterInfo(); break; }
				case 2 -> { rectangle.areaInfo(); break; }
				case 3 -> { rectangle.diagonalInfo(); break; }
				case 4 -> { rectangle.circumscribeCircleInfo(); break; }
				case 5 -> { rectangle.inscribeCircleInfo(); break; }
				case 6 -> { return StateEnum.RECTANGLE_PAGE; }
				case 7 -> { return StateEnum.MAIN_MENU_PAGE; }
				default -> { return retryError(StateEnum.RECTANGLE_CALC); }
			}
			
			System.out.println("Нажмите Enter чтобы продолжить");
			input.hasInputAccept();
			
			return StateEnum.RECTANGLE_CALC;
		
		} catch (Throwable e) {
			System.out.println(e.getMessage());
			return retryError(StateEnum.RECTANGLE_CALC);
		}
	}
	
	public StateEnum triangleCalc() {
		try {
			triangle.info();
			triangle.menu();

			int choice = input.inputInt();
			switch (choice) {
				case 1 -> { triangle.perimeterInfo(); break; }
				case 2 -> { triangle.areaInfo(); break; }
				case 3 -> { triangle.circumScribeInfo(); break; }
				case 4 -> { return StateEnum.TRIANGLE_PAGE; }
				case 5 -> { return StateEnum.MAIN_MENU_PAGE; }
				default -> { return retryError(StateEnum.TRIANGLE_CALC); }
			}
			
			System.out.println("Нажмите Enter чтобы продолжить");
			input.hasInputAccept();
			
			return StateEnum.TRIANGLE_CALC;
		
		} catch (Throwable e) {
			System.out.println(e.getMessage());
			return retryError(StateEnum.TRIANGLE_CALC);
		}
	}
	
	public StateEnum circleCalc() {
		try {
			circle.info();
			circle.menu();

			int choice = input.inputInt();
			switch (choice) {
				case 1 -> { circle.lengthCircleInfo(); break; }
				case 2 -> { circle.areaInfo(); break; }
				case 3 -> { circle.diameterInfo(); break; }
				case 4 -> { return StateEnum.CIRCLE_PAGE;}
				case 5 -> { return StateEnum.MAIN_MENU_PAGE;}
				default -> { return retryError(StateEnum.CIRCLE_CALC); }
			}
			
			System.out.println("Нажмите Enter чтобы продолжить");
			input.hasInputAccept();
			
			return StateEnum.CIRCLE_CALC;
		
		} catch (Throwable e) {
			System.out.println(e.getMessage());
			return retryError(StateEnum.CIRCLE_CALC);
		}
	}
	
	public StateEnum retryError(StateEnum stateFrom) {
		retry += 1;

		if (retry >= attempt) {
			System.out.println(
				"Превышен лимит ошибочного ввода!\n" + 
				"Выполнение программы завершено."
			);

			return StateEnum.TERMINATED;
		}

		return stateFrom;
	}
}
