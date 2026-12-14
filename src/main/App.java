package main;

import java.util.Scanner;

import cli.InputProvider;


// Точка входа в приложение
public class App {
	public static InputProvider input = new InputProvider(new Scanner(System.in));
	public static StateEnum currentState;
	
	public static void main(String[] args) {
		Calculator calculator = new Calculator(input);
		
		currentState = StateEnum.RUN;
		
		while (currentState != StateEnum.TERMINATED) {
			switch (currentState) {
				case StateEnum.RUN -> { currentState = calculator.mainPage(); break; }
				case StateEnum.MAIN_MENU_PAGE -> { currentState = calculator.mainPage(); break; }
				case StateEnum.RECTANGLE_PAGE -> { currentState = calculator.rectanglePage(); break; }
				case StateEnum.TRIANGLE_PAGE -> { currentState = calculator.trianglePage(); break; }
				case StateEnum.CIRCLE_PAGE -> { currentState = calculator.circlePage(); break; }
				case StateEnum.RECTANGLE_CALC -> { currentState = calculator.rectangleCalc(); break; }
				case StateEnum.TRIANGLE_CALC -> { currentState = calculator.triangleCalc(); break; }
				case StateEnum.CIRCLE_CALC -> { currentState = calculator.circleCalc(); break; }
				case StateEnum.RETRY_ERROR -> { currentState = calculator.retryError(currentState); break; }
				default -> { currentState = StateEnum.RETRY_ERROR; break; }
			}
		}
		
		input.terminate();
	}
}