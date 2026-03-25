import java.util.Scanner;

public class BLPInitializer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        printBanner();
        while (true) {
            printOptions();
            System.out.println("\nEnter Choice: ");
            String in = scanner.nextLine().trim();
            
            
            switch (in.toUpperCase()) {
                case "Q":
                    System.out.println("Exiting program....");
                    scanner.close();
                    return;
                case "A":
                    for (int i = 1; i <= 18; i++) {
                        tests(i);
                    }
                    break;
            
                default:
                    int choice = Integer.parseInt(in);
                    // System.out.println(choice);
                    if(choice >= 1 && choice <= 18) tests(choice);
                    else
                    System.out.println("[Error] invalid input. Try again");
                    continue;
            }

        }


    }
    public static void tests(int num){
        BLPModel model = initBlpModel();
        System.out.println("==================== Case # " + num +" ====================");
        switch (num) {
            case 1:
                model.read("Alice","emails.txt");
                break;
            case 2:
                model.read("Alice","password.txt");
                break;
            case 3:
                model.read("Eve","pub.txt");
                break;
            case 4:
                model.read("Eve","emails.txt");
                break;
            case 5:
                model.read("Bob","password.txt");
                break;
            case 6:
                model.read("Alice","emails.txt");
                model.write("Alice", "pub.txt");
                break;
            case 7:
                model.read("Alice","emails.txt");
                model.write("Alice", "password.txt");
                break;
            case 8:
                model.read("Alice","emails.txt");
                model.write("Alice", "emails.txt");
                model.read("Alice","username.txt");
                model.write("Alice", "emails.txt");
                break;
            case 9:
                model.read("Alice","username.txt");
                model.write("Alice", "emails.txt");
                model.read("Alice","password.txt");
                model.write("Alice", "password.txt");
                break;
            case 10:
                model.read("Alice","pub.txt");
                model.write("Alice", "emails.txt");
                model.read("Bob","emails.txt");
                
                break;
            case 11:
                model.read("Alice","pub.txt");
                model.write("Alice", "username.txt");
                model.read("Bob","username.txt");
                break;
            case 12:
                model.read("Alice","pub.txt");
                model.write("Alice", "password.txt");
                model.read("Bob","password.txt");
                break;
            case 13:
                model.read("Alice","pub.txt");
                model.write("Alice", "emails.txt");
                model.read("Eve","emails.txt");
                break;
            case 14:
                model.read("Alice","emails.txt");
                model.write("Alice", "pub.txt");
                model.read("Eve","pub.txt");
                break;
            case 15:
                model.setLevel("Alice", BLPModel.Level.S);
                model.read("Alice", "username.txt");
                break;
            case 16:
                model.read("Alice","emails.txt");
                model.setLevel("Alice", BLPModel.Level.U);
                model.write("Alice", "pub.txt");
                model.read("Eve","pub.txt");
                break;
            case 17:
                model.read("Alice","username.txt");
                model.setLevel("Alice", BLPModel.Level.C);
                model.write("Alice", "emails.txt");
                model.read("Eve","emails.txt");
                break;
                /*
                case 15:
                model.setLevel("Alice", Level.S);
                model.read("Alice", "username.txt");
                break;
            case 16:
                model.read("Alice","emails.txt");
                model.setLevel("Alice", Level.U);
                model.write("Alice", "pub.txt");
                model.read("Eve","pub.txt");
                break;
            case 17:
                model.read("Alice","username.txt");
                model.setLevel("Alice", Level.C);
                model.write("Alice", "emails.txt");
                model.read("Eve","emails.txt");
                break; */
            case 18:
                model.read("Eve","pub.txt");
                model.read("Eve","emails.txt");
                break;
            default:
                break;
           
        }
         model.display();
    }
    public static BLPModel initBlpModel(){
        System.out.println("[System] Initializing Default State ....");
        return new BLPModel();
    }
    public static void printBanner(){
        System.out.println("================================================");
        System.out.println("      Bell-LaPadula (BLP) Simulator CLI          ");
        System.out.println("================================================");
    }
    public static void printOptions(){
        System.out.println("Options");
        System.out.println("    [1-18]  Run a specific test case (1 to 18)");
        System.out.println("    [A]     Run all test cases sequentially");
        System.out.println("    [Q]     Quit");
        

    }
}
