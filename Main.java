package workshop6;

public class Main {
	public static void main(String[] args) {
		GradeCalculator g1 = new GradeCalculator();
		
		double average = g1.calculateAverage(80,75,90);
		System.out.println("Average grade of this student is: " + average);
	}
}
