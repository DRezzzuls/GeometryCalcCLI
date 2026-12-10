package main;
import java.util.Scanner;


// Точка входа в приложение
public class App {	
	static boolean shouldClose = true;
	
	public static void main(String[] args) {
		System.out.println(StateMenu.HEADER.consoleMenu());

		while(shouldClose) {			
			try {
				System.out.println(StateMenu.MENU_FIGURES.consoleMenu());
				System.out.print(StateMenu.MENU_CHOOICE.consoleMenu());
				createObject();		
			} catch (Throwable e) {
				System.out.println("\nНекорректный вод!\n");
			}
		}
	}

	public static void createObject() {
		Scanner inScanner = new Scanner(System.in);
		int chooice = inScanner.nextInt();
		switch (chooice) {
			case 1: { 
				new RectangleCalc(inScanner);
				break;
			}
			case 3: {
				new TriangleCalc(inScanner);
				break;
			}
			case 5:
				shouldClose = false;
				return;
			default: { 
				System.out.println("Такого действия не предусмотрено");
			}
		}
	}
}
