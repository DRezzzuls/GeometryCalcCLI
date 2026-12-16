package main.models;


import main.enums.StateEnum;
import main.utils.InputProvider;


/* Класс калькулятор геометрических фигур.
 * Инкапсулирует бизнес-логику приложения:
 * 1) Главное меню.
 * 2) Меню по расчетам.
 * 3) Ввод параметров.
 * 4) Прерывание между операциями расчетов.
 * 4) Обработку ошибочного ввода.
 * 5) Задает количество попыток ошибочного ввода.
 * Ввод происходит посредством переданной, в конструктор класса, обертки вокруг Scanner (смотреть точку входа App.java) 
 */

public class Calculator {
	
	private InputProvider input;
	
	private Rectangle rectangle;
	private Triangle triangle;
	private Circle circle;
	
	static int retry = 0;
	static int attempt = 5;
	
	public Calculator(InputProvider input) {
		this.input = input;
	}
	
	// Реализация главного меню
	public StateEnum mainPage() {
		try {
			System.out.print(
				"========================================\n" + 
				"Rectangle CLI Calculator                \n" + 
				"========================================\n" +
				"\n" +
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
				case 1: { return StateEnum.RECTANGLE_PAGE; }
				case 2: { return StateEnum.RECTANGLE_PAGE; }
				case 3: { return StateEnum.TRIANGLE_PAGE; }
				case 4: { return StateEnum.CIRCLE_PAGE; }
				case 5: { return StateEnum.TERMINATED; }
				default: { return retryError(StateEnum.MAIN_MENU_PAGE); }
			}
		} catch (Throwable e) {
			System.out.println(e.getMessage());
			return retryError(StateEnum.MAIN_MENU_PAGE);
		}
	}
	
	
	/* Методы ввода параметров геометрических фигур
	 * Вызов происходит через машину состояния, с целью отслеживания состояний
	 * Реализованы:
	 * 1) Прямоугольник
	 * 2) Квадрат (через реализацию прямоугольника)
	 * 3) Треугольник
	 * 4) Окружность
	 */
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
	
	
	/* Меню расчетов по геометрическим фигурам
	 * 1) Прямоугольник
	 * 2) Треугольник
	 * 3) Окружность
	 * 4) Квадрат реализован через проверку длин сторон прямоугольника
	*/
	public StateEnum rectangleCalc() {	
		try {
			rectangle.info();
			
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
			
			int choice = input.inputInt();
			switch (choice) {
				case 1: { rectangle.perimeterInfo(); break; }
				case 2: { rectangle.areaInfo(); break; }
				case 3: { rectangle.diagonalInfo(); break; }
				case 4: { rectangle.circumscribeCircleInfo(); break; }
				case 5: { rectangle.inscribeCircleInfo(); break; }
				case 6: { return StateEnum.RECTANGLE_PAGE; }
				case 7: { return StateEnum.MAIN_MENU_PAGE; }
				default: { return retryError(StateEnum.RECTANGLE_CALC); }
			}
			
			System.out.println("\nНажмите Enter чтобы продолжить\n");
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
			
			System.out.print(
				"Выберите действие:\n" +
				"1) Периметр P = a + b + c\n" +
				"2) Площадь  S = p * (p − a) * (p − b) * (p − c)\n" +
				"3) Длина описанной окружности C = 2 * π * R\n" +
				"4) Ввести новые параметры\n" +
				"5) Выход\n" +
				"\n" +
				"Ваш выбор: "
			);

			int choice = input.inputInt();
			switch (choice) {
				case 1: { triangle.perimeterInfo(); break; }
				case 2: { triangle.areaInfo(); break; }
				case 3: { triangle.circumScribeInfo(); break; }
				case 4: { return StateEnum.TRIANGLE_PAGE; }
				case 5: { return StateEnum.MAIN_MENU_PAGE; }
				default: { return retryError(StateEnum.TRIANGLE_CALC); }
			}
			
			System.out.println("\nНажмите Enter чтобы продолжить\n");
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
			
			System.out.print(
				"Выберите действие:\n" +
				"1) Длинна окружности P = 2(a + b)\n" +
				"2) Площадь  S = a * b\n" +
				"3) Диаметр d = r^2\n" +
				"4) Ввести новые параметры\n" +
				"5) Выход\n" +
				"\n" +
				"Ваш выбор: "
			);

			int choice = input.inputInt();
			switch (choice) {
				case 1: { circle.lengthCircleInfo(); break; }
				case 2: { circle.areaInfo(); break; }
				case 3: { circle.diameterInfo(); break; }
				case 4: { return StateEnum.CIRCLE_PAGE; }
				case 5: { return StateEnum.MAIN_MENU_PAGE; }
				default: { return retryError(StateEnum.CIRCLE_CALC); }
			}
			
			System.out.println("\nНажмите Enter чтобы продолжить");
			input.hasInputAccept();
			
			return StateEnum.CIRCLE_CALC;
		
		} catch (Throwable e) {
			System.out.println(e.getMessage());
			return retryError(StateEnum.CIRCLE_CALC);
		}
	}
	
	
	/* Метод обработки ошибочного ввода
	 * В качестве аргумента принимает состояние из которого вызвано исключение
	 * 1) OK ->  Возвращает состояние из аргумента
	 * 2) NOT -> Возвращает состояние завершения работы
	 */
	public StateEnum retryError(StateEnum stateFrom) {
		retry += 1;

		if (retry >= attempt) {
			System.out.println("Превышен лимит ошибочного ввода!\n");
			
			return StateEnum.TERMINATED;
		}

		return stateFrom;
	}
}
