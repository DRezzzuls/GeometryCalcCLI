package shapes;


public abstract class TriangleShape extends Shape {
	// Сторона a
	private double aSide;
	// Сторона b
	private double bSide;	
	// Сторона c
	private double cSide;	
	
	public TriangleShape() {
		this.aSide = 0;
		this.bSide = 0;
		this.cSide = 0;
	}
	
	public TriangleShape(double aSide, double bSide, double cSide) {
		this.aSide = aSide;
		this.bSide = bSide;
		this.cSide = cSide;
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
	
	// Присвоить стороне c значение 
	// TODO: Добавить валидацию аргумента перед присваиванием
	public void setSideC(double cSide) {
		this.cSide = cSide;
	}
		
	
	// Получить сторону a
	public double getSideA() {
		return this.aSide;
	}
	
	// Получить сторону b
	public double getSideB() {
		return this.bSide;
	}
	
	// Получить сторону b
	public double getSideC() {
		return this.cSide;
	}
	
	// Расчет площади
	@Override 
	public double area() {
		double p = this.seimPerimeter();
		return Math.sqrt(p * (p - this.aSide) * (p - this.bSide) * (p - this.cSide));
	}
	
	// Расчет периметра
	@Override 
	public double perimeter() {
		return this.aSide + this.bSide + this.cSide;
	}
	
	// Расчет полупериметра
	public double seimPerimeter() {
		return this.perimeter() / 2;
	}
	
	// Расчет радиуса описанной окружности
	public double radiusCircumscribeCircle() {
		return (this.aSide * this.bSide * this.cSide) / 4 * this.area();
	}
	
	// Расчет длинны описанной окружности
	public double lengthCircumscribeCircle() {
		return 2 * Math.PI * this.radiusCircumscribeCircle(); 
	}
}
