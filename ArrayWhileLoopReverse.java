class ArrayWhileLoopReverse{
	public static void main(String args[]){
		
		int[] y = {10,20,30,40,50};
		
		int i = y.length - 1;
		while (i >= 0) {
				System.out.println(y[i]);
				i--;
		}
	}
}