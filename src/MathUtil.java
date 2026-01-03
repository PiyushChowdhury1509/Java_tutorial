import java.util.Random;

public class MathUtil {
    public static void main(String[] args) {
        Random random = new Random();

        int diceRoll = random.nextInt(1,7); //7 is exclusive
        System.out.println("your dice roll is: " + diceRoll);
    }
}
