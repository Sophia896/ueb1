package h2;

public class H2_main {

	public static void main(String[] args) {
		int i = 2, j = 5, k = 6, min = 10, max = 3;
	
	  min = Math.min(Math.min(i, j),k);
	  max = Math.max(Math.max(i,j), k);
	  System.out.println("min = " + min);
	  System.out.println("max = " +max);
		

	}

}
