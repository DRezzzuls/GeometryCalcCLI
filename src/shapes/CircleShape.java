package shapes;


public class CircleShape extends Shape {
	// Радиус окружности
	private double radius;
	
	public CircleShape() {
		this.radius = 0;
	}
	
	public CircleShape(double radius) {
		this.radius = radius;
	}
	
	// Присвоить радиус окружности  
	public void setRadius(double radius) {
		this.radius = radius;
	}
	
	// Получить радиус окружности
	public double getRadius() {
		return this.radius;
	}
	
	
	// Расчет площади окружности
	@Override
	public double area() {
		return Math.PI * Math.pow(this.radius, 2);
	}
	
	// Расчет периметра окружности
	@Override
	public double perimeter() {
		return 0;
	}

	// Расчет длинны окружности
	public double lengthCircle() {
		return 2 * Math.PI * this.radius;
	}
	
	// Расчитать диаметр окружности
	public double diamerer() {
		 return this.radius;
	}

}
