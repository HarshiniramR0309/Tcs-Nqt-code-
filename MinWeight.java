import java.util.*;
public class MinWeight {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter W: ");
	        int W = sc.nextInt();
	        int[] weights = {2,3,5,10,20,30,50,90,100,1000};

	        List<Integer> used = new ArrayList<>();

	        // greedy selection
	        for (int i = weights.length - 1; i >= 0; i--) {
	            while (W >= weights[i]) {
	                W -= weights[i];
	                used.add(weights[i]);
	            }
	        }

	        if (used.isEmpty()) {
	            System.out.println("Not possible");
	        } else {
	            // find minimum weight used
	            int min = Collections.min(used);
	            System.out.println("Output: " + min);
	        }
	    }
	}