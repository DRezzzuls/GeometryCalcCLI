package main.models.AbstractShapes;


/* Абстрактный класс Shape.
 * Объявляет контракт на реализацию методов, являющихся общими для геометрических фигур.
 */

abstract public class Shape {	
	
	// Расчет площади
	public abstract double area(); 
	
	// Расчет периметра
	public abstract double perimeter(); 
	
}
