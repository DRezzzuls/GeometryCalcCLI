package main.utils;


/* Интерфейс Inputable
 * Объявляет контракты на реализацию методов, назначением которых
 * является работа с объектом Scanner.
 */

public interface Inputable {
	
	public int inputInt();
	
	public double inputDouble();

	public boolean hasInputAccept();
	
	public void terminate();
}
