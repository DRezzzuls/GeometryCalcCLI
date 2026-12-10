package main;

enum StateMenu { 
	HEADER,
	MENU_FIGURES,
	MENU_CHOOICE;

	public String consoleMenu() {
		return switch(this) {
			case HEADER: {
				String messageString = 
					"========================================\n" + 
					"Rectangle CLI Calculator                \n" + 
					"========================================\n";
				yield messageString;
			}
			
			case MENU_FIGURES: {
				String messageString = 
					"----------------------------------------\n" + 
					"Выберите геометрическую фигуру:         \n" + 
					"----------------------------------------\n\n" +
					"1) Прямоугольник\n" +
					"2) Квадрат\n" +
					"3) Треугольник\n" +
					"4) Окружность\n" +
					"5) Выход\n";
				yield messageString;
			}
			
			case MENU_CHOOICE: {
				String messageString = "Ваш выбор: ";
				yield messageString;
			}
			
			default: {
				throw new IllegalArgumentException("Unexpected value: " + this);
			}
		};	
	}
}
