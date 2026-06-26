import java.util.Random;
public class HeadsOrTails {
    public static void main(String[] args){
	System.out.println("Tossing a coin...");
	String[] coinSides = {"Heads", "Tails"};
	Random random = new Random();

	int headsCount = 0;
	int tailsCount = 0;

	for(int i =1; i<=3; i++) {
	    int resultNumber = random.nextInt(2);
	    String result = coinSides[resultNumber];
	    System.out.println("Round " + i + ": " + result);
	    if(result.equals("Heads")){
		headsCount++;
	    } else {
		tailsCount++;
	    }
	}
	System.out.println("Heads: " + headsCount + ", Tails: " + tailsCount);

	if (headsCount > tailsCount) {
            System.out.println("You won");
        } else {
            System.out.println("You lost");
        }
    }
}
