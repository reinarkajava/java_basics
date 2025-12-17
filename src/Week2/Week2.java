package Week2;

 import java.util.Scanner;

public class Week2 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        //  26
        int sum = 0;
        while (true){
            int read = Integer.parseInt(reader.nextLine());
            if (read == 0){ break; }
            sum += read;
            System.out.println("The sum now: " + sum);
        }
        System.out.println("The sum in the end " + sum);

    }
}

