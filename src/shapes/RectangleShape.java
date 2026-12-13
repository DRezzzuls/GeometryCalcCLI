package shapes;


public abstract class RectangleShape extends Shape{
	// Сторона a
	private double aSide;
	// Сторона b
	private double bSide;	
	
	public RectangleShape() {
		this.aSide = 0;
		this.bSide = 0;
	}
	
	public RectangleShape(double aSide, double bSide) {
		this.aSide = aSide;
		this.bSide = bSide;
	}
	
	// Присвоить стороне a значение  
	// TODO: Добавить валидацию аргумента перед присваиванием
	public void setSideA(double aSide) {
		this.aSide = aSide;
	}
	
	// Присвоить стороне b значение 
	// TODO: Добавить валидацию аргумента перед присваиванием
	public void setSideB(double bSide) {
		this.bSide = bSide;
	}
	
	
	// Получить сторону a
	public double getSideA() {
		return this.aSide;
	}
	// Получить сторону b
	public double getSideB() {
		return this.bSide;
	}
	
	
	// Расчет площади
	@Override 
	public double area() {
		return this.aSide * this.bSide;
	}
	
	// Расчет периметра
	@Override 
	public double perimeter() {
		return 2 * (this.aSide + this.bSide);
	}
	
	// Расчет диагонали
	public double diagonal() {
		return Math.sqrt(Math.pow(aSide, 2) + Math.pow(bSide, 2));
	}
	
	// Расчет описанной окружности
	public double circumscribeCircle() {
		return Math.sqrt(Math.pow(aSide, 2) + Math.pow(bSide, 2)) / 2;
	}

	// Расчет вписанной окружности (только для квадрата)
	public double inscribeCircle() {
		return this.aSide / 2;
	}
}
