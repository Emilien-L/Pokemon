package test;

import java.util.Random;

public class Pokemon0 {

	private static java.util.Random random = new Random();
	
	public static void main(String [] args) {
		int min = 10;
		int max = 0;
		
		for (int i = 1 ; i <= 20 ; i++) {
			int r = random.nextInt(1,7);
			System.out.println(r + " ");
			if (r<min)
				min = r;
			else if (r>max)
				max = r;
		}
		System.out.println("\n["+ min + " ," + max + "]");
	}
}
