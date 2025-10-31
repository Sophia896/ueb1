package h3;

public class H3_main {

	public static void main(String[] args) {
	int i = 3, j = 5, k = 6;
	k = -10;
	boolean a, b, c;
	a = (i > j);
	b = (i > 200);
	c = (j > 100);
	if (a && !b && !c) {
		k = 1;
	} else if (a && b && !c) {
		k = 2;
	} else if (a && b && c) {
		k = 3;
	} else if (!a && !b && !c) {
		k = 4;
	} else {
		k = -10;
	}
	System.out.println(k);
	}
}
