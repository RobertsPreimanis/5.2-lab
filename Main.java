import java.util.Random;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        double A[] = new double[30];
        Scanner sc = new Scanner(System.in);
        int i, K;
        double c=0, b=0;
        System.out.println("251RDC028 Roberts Preimanis");
        System.out.println("13. variants");

        System.out.print("K=");
        if (sc.hasNextInt())
            K = sc.nextInt();
        else {
            System.out.println("input-output error");
            sc.close();
            return;
        }
        sc.close();

        if (K>=1 && K<=28){
          for(i=0; i<30; i++){
            A[i] = 10 * Math.sin(i + K);
          }
        }
        else{
          Random r = new Random();
          K = 5;
          for(i=0; i <30; i++){
            A[i] = r.nextDouble(10 - 1);
          }
        }
        System.out.println("A:");
        for (i=0; i<30; i++) {
          System.out.printf("%.2f\t", A[i]);
          if (i==14) System.out.println();
        }

        for (i=K+1; i<30; i++){
          b = A[i];
          A[i] = c;
          c = b;
        }
        System.out.println();
        System.out.println("A: ");
        for (i=0; i<30; i++) {
          System.out.printf("%.2f\t", A[i]);
          if (i==14) System.out.println();
        }
        
    }

}