import java.util.ArrayList;

public class Digits {
    private ArrayList<Integer> digitList;

    // Constructor from your code
    public Digits(int num) {
        this.digitList = new ArrayList<Integer>();

        if (num == 0) {
            digitList.add(0);
        }

        while (num > 0) {
            digitList.add(0, num % 10);
            num /= 10;
        }
    }

    public ArrayList<Integer> print_digits() {
        return this.digitList;
    }

    public static void main(String[] args) {
        Digits d1 = new Digits(15704);
        System.out.println("The digits of 15704 are: " + d1.print_digits());

        Digits d2 = new Digits(0);
        System.out.println("The digits of 0 are: " + d2.print_digits());
    }
}
