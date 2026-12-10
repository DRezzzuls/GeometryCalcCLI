package shapes;

public abstract class CircleShape extends Shape {
	// Сторона a
	double radius;
	
	// Присвоить радиус окружности  
	// TODO: Добавить валидацию аргумента перед присваиванием
	public void setRadius(double radius) {
		this.radius = radius;
	}
	
	// Получить радиус окружности
	public double getRadius() {
		return this.radius;
	}
	
	// Расчитать диаметр окружности
	public abstract double diamerer();

}
