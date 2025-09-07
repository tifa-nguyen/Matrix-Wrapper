import java.util.Scanner;

public class Project2 {

	public static void main(String[] args) {	// Main method that prompts the user for the size of the matrix.
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number of matrix rows: ");
		int matrixRow = scan.nextInt();
		System.out.println("Enter the number of matrix columns: ");
		int matrixCol = scan.nextInt();
		
		int [][] matrix = new int[matrixRow][matrixCol];	// Creates a matrix based on user input.
				
		for (int i = 0; i < matrixRow; i++)		// For loop to set the array to 0 in all elements.
		{
			for (int j = 0; j < matrixCol; j++)
			{
				matrix[i][j] = 0;
			}
		}
		
		MatrixWrapper myMatrix = new MatrixWrapper(matrixRow, matrixCol);	// Pass the matrix parameters to the MatrixWrapper.
		System.out.println(myMatrix.toString());	// Outputs the current array size and values.
		
		int choices;
		
		while(true) {		// The loop menu to interact with the array.
			System.out.println("Matrix Menu");
			System.out.println("1. Randomize the matrix");
			System.out.println("2. Change the rows and columns of the matrix");
			System.out.println("3. Change the value of a particular row and column");
			System.out.println("4. Display the maximum and minimum value of the matrix");
			System.out.println("5. Transpose the matrix");
			System.out.println("Please select an option:");
		
			choices = scan.nextInt();
			
			switch (choices) {	// The switch case to call the methods to interact with the array.
				case 1: myMatrix.randomMatrix(); System.out.println(myMatrix.toString()); break;
				case 2: myMatrix.changeMatrix(); System.out.println(myMatrix.toString()); break;
				case 3: myMatrix.changeElement(); System.out.println(myMatrix.toString()); break;
				case 4: myMatrix.matrixMinMax(); System.out.println(myMatrix.toString()); break;
				case 5: myMatrix.transpose(); System.out.println(myMatrix.toString()); break;
				default: System.out.println("This is not a valid option. Please select again."); break;
			}
			/* scan.close(); 	Attempted to close the scanner to prevent memory leaks,
			 * 						but closing the scanner causes an exception to be thrown when left active. */
		}
	}
}