import java.util.Scanner;
import java.util.Random;
public class Guess {
    public void guessingNumber() {
        Scanner sc = new Scanner(System.in);

        Random random = new Random();
        int secret = random.nextInt(100) + 1;
        int k = 8;
        for (int i = 1; i <= k; i++) {
            int guess = sc.nextInt();
            if (guess > secret) {
                System.out.println(" Guess is too high!");
            } else if (guess < secret) {
                System.out.println("Guess is too low!");
            } else {
                System.out.println("Correct Guess!");
                return; // end the entire program
            }
        }
        }

        public static void main(String[] args)
        {
            Guess g= new Guess();
            g.guessingNumber();
        }
    }

