package cli;


public interface Inputable {
	public int inputInt() throws Throwable;
	
	public double inputDouble() throws Throwable;

	public boolean hasInputAccept() throws Throwable;
	
	public void terminate() throws Throwable;

}
