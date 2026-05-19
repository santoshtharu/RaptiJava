// 2-dimensional array and for each loop
class TwoD{
	public static void main(String args[]){
		int[][] matrix = {{1,2,3},{9,8,7},{4,5,6}};
		
		// for loop
		System.out.println("Matrix display by for loop:");
		for(int row=0; row<=2; row++){
			for(int col=0; col<=2; col++){
				System.out.print(matrix[row][col]+"\t");
			}
			System.out.println("");
		}
		// for each loop
		System.out.println("Matrix display by for each loop:");
		for(int[] row: matrix){
			for(int col: row) {
				System.out.print(col +"\t");
			}
			System.out.println("");
		}
		
	}
}
