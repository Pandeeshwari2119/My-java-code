//problem 10
import java.util.Scanner;
class floatingpoint {
    public static void main(String[] args) {
        Scanner mp = new Scanner(System.in);
        float Value = mp.nextFloat();
        int precis = mp.nextInt();
                 System.out.printf("%." + precis + "f", Value);
    }
}