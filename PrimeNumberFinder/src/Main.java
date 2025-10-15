import java.util.Arrays;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
       findPrimeNumbers(Integer.parseInt(JOptionPane.showInputDialog("Input upper limit for prime number searching:")));
    }
    public static void findPrimeNumbers(int limit){

        boolean[] primeNumber = new boolean[limit+1];
        Arrays.fill(primeNumber,true);
        int threshHold = (int)Math.sqrt(limit); // only multiples of prime numbers less than the square root of the upper limit are required to eliminate non-prime numbers

        if (limit >= 0) primeNumber[0] = false; // 0 and 1 are by definition not prime numbers
        if (limit >= 1) primeNumber[1] = false;

        for (int i = 2; i < threshHold; i++) { // There are more optimized algorithms such as Eratosthenes method, this is just to get to something that works.
            for (int j = 2; j < limit; j++) {
                if (!(i*j>limit)){
                    primeNumber[j*i] = false;
                }
            }
        }

        System.out.println("The prime numbers from 0 to "+limit + " are:");
        for (int i = 0; i < primeNumber.length; i++) {
            if (primeNumber[i]){
                System.out.println(i);
            }
        }
    }
}
