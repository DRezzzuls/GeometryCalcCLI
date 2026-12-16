package main;


import main.enums.StateEnum;
import main.models.Calculator;
import main.utils.InputProvider;


/* Точка входа в приложение.
 * 1) Создает экземпляр класса InputProvider (обертка вокруг объекта потока Scanner).
 * 2) Инициализирует объект с перечислениями состояний.
 * 3) Задает начальное состояние приложения.
 * 4) Создает сущность калькулятора геометрических фигур.
 * 5) Запускает цикл выполнения приложения.
 * Управление состояниями происходит в цикле пока состояние не TERMINATED.
 */

public class App {
	
	public static StateEnum currentState;
	
	public static void main(String[] args) {
		InputProvider input = new InputProvider();
		Calculator calculator = new Calculator(input);
		
		currentState = StateEnum.RUN;
		
		while (currentState != StateEnum.TERMINATED) {
			switch (currentState) {
				case StateEnum.RUN: { currentState = calculator.mainPage(); break; }
				case StateEnum.MAIN_MENU_PAGE: { currentState = calculator.mainPage(); break; }
				case StateEnum.RECTANGLE_PAGE: { currentState = calculator.rectanglePage(); break; }
				case StateEnum.QUADRATE_PAGE: { currentState = calculator.quadratePage(); break; }
				case StateEnum.TRIANGLE_PAGE: { currentState = calculator.trianglePage(); break; }
				case StateEnum.CIRCLE_PAGE: { currentState = calculator.circlePage(); break; }
				case StateEnum.RECTANGLE_CALC: { currentState = calculator.rectangleCalc(); break; }
				case StateEnum.QUADRATE_CALC: { currentState = calculator.quadrateCalc(); break; }
				case StateEnum.TRIANGLE_CALC: { currentState = calculator.triangleCalc(); break; }
				case StateEnum.CIRCLE_CALC: { currentState = calculator.circleCalc(); break; }
				default: { currentState = calculator.retryError(currentState); break; }
			}
		}
		
		System.out.println("Выполнение программы завершено.");
		input.terminate();
	}
}