import java.util.Scanner;

public class conditi{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int button = sc.nextInt();

        //if (button):j


        switch (button) {
            case 1:System.out.println("mabbuulu");
                break;
            case 2:System.err.println("megh");
                break;
            case 3:System.out.println("badal");
                break;
            case 4:System.out.println("clouds");
                break;

            default:System.out.println("invalid button");
                break;
        }
    }
    
}
