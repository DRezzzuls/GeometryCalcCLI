package cli;

import java.util.Scanner;


public class InputProvider implements Inputable {
	private final Scanner scanner;
	
	public InputProvider(Scanner scanner) {
		this.scanner = scanner;
	}
	
	@Override
	public int inputInt() throws Throwable {
		while (true) {
			try {
				return scanner.nextInt();
				
			} catch (Throwable e) {
				scanner.nextLine();
				throw new Throwable("Ошибочный ввод!\nТребуется целое число!");
			}
		}
	}
	
	@Override
	public double inputDouble() throws Throwable {
		while (true) {
			try {
				return scanner.nextDouble();					
			
			} catch (Throwable e) {
				scanner.nextLine();
				throw new Throwable("Ошибочный ввод!\nТребуется целое или дробное число!");
			}
		}
	}
	
	@Override
	public boolean hasInputAccept() throws Throwable {
		while (true) {
			try {
				scanner.nextLine();
				return scanner.nextLine().isEmpty();
				
			} catch (Throwable e) {
				scanner.nextLine();
				throw new Throwable("Ошибочный ввод!");
			}
		}
	}
	
	@Override
	public void terminate() {
		scanner.close();
	}
}
