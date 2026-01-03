import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        if(name.isEmpty()) System.out.println("you entered empty name");
        else if(name.charAt(0)=='p') System.out.println("your name starts with p");
        else System.out.println("you have a name that doesnt start with p");

        scanner.close();
    }
}
