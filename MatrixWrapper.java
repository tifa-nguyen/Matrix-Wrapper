import java.util.Random;
import java.util.Scanner;

public class MatrixWrapper {

	private int[][] tempMatrix;
	private int row;
	private int col;
	
	public MatrixWrapper(int row, int col) {
		this.row = row;
		this.col = col;
		this.tempMatrix = new int[row][col];
	}
	
	public String toString() {	// Convert the int array values into string.
		StringBuilder stringArr = new StringBuilder();
		stringArr = stringArr.append("Matrix:\n");
		for (int i = 0; i < this.row; i++)
		{
			for (int j = 0; j < this.col; j++)
			{
				stringArr = stringArr.append(this.tempMatrix[i][j] + " ");
			}
			stringArr = stringArr.append("\n");
		}
		return stringArr.toString();
	}
	
	public void randomMatrix() { // Loop option 1 - Randomize the matrix by setting every element from 0 to 99.
		Random rand = new Random();
		for (int i = 0; i < this.row; i++)
		{
			for (int j = 0; j < this.col; j++)
			{
				int randomValue = rand.nextInt(100);
				tempMatrix[i][j] = randomValue;
			}
		}
		
	}
	
	public void changeMatrix() {	// Loop option 2 - Change the rows and columns of the matrix (and reinitialize all the values to 0)
		Scanner userInput = new Scanner(System.in);
		System.out.println("Enter the number of matrix rows you wish to change to: ");
		this.row = userInput.nextInt();
		System.out.println("Enter the number of matrix columns you wish to change to: ");
		this.col = userInput.nextInt();
		
		int[][] tempArr = new int[row][col];
		
		tempMatrix = tempArr;
		
		for (int i = 0; i < this.row; i++)
		{
			for (int j = 0; j < this.col; j++)
			{
				tempMatrix[i][j] = 0;
			}
		}
		/* userInput.close(); 	Attempted to close the scanner to prevent memory leaks,
		 * 						but closing the scanner causes an exception to be thrown when left active. */
	}
	
	public void changeElement() {	// Loop option 3 - Allow the user to change a particular row and column of the matrix.
		Scanner changeInput = new Scanner(System.in);
		System.out.println("What is the row of the number you want to change? ");
		int selectRow = changeInput.nextInt();
		System.out.println("What is the column of the number you want to change? ");
		int selectCol = changeInput.nextInt();
		System.out.println("Please enter the number you wish to set: ");
		int newValue = changeInput.nextInt();
		tempMatrix[selectRow - 1][selectCol - 1] = newValue;
		/* changeInput.close(); 	Attempted to close the scanner to prevent memory leaks,
		 * 						but closing the scanner causes an exception to be thrown when left active. */
	}
	
	public void matrixMinMax() {	// Loop option 4 - Display the maximum and minimum value of the matrix.
		int max = 0;
		int min = 1000;
		for (int i = 0; i < this.row; i++)
		{
			for (int j = 0; j < this.col; j++)
			{
				if (tempMatrix[i][j] > max)
				{
					max = tempMatrix[i][j];
				}
				if (tempMatrix[i][j] < min)
				{
					min = tempMatrix[i][j];
				}
			}
		}
		System.out.println("The maximum value of the matrix is [ " + max + " ] and the minimum value of the matrix is [ " + min + " ].");
	}
	
	public void transpose() {	// Loop option 5 - Flip the matrix over its diagonal (the transpose of a matrix).
		int[][] transposeArr = new int[this.col][this.row];
		for (int i = 0; i < this.row; i++)
		{
			for (int j = 0; j < this.col; j++)
			{
				transposeArr[j][i] = tempMatrix[i][j];
			}
		}
		
		int tempValue = this.row;
		this.row = this.col;
		this.col = tempValue;
		
		tempMatrix = new int[this.row][this.col];
		
		for (int i = 0; i < this.row; i++)
		{
			for (int j = 0; j < this.col; j++)
			{
				tempMatrix[i][j] = transposeArr[i][j];
			}
		}
	}
}