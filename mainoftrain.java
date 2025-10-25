import java.util.Scanner;

class trainsearch {
    public void train(int trainno) {
        System.out.println("Train found successfully using number...!!");
    }

    public void train(String trainName) {
        System.out.println("Train found successfully using name...!!");
    }
}

class mainoftrain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        trainsearch ts = new trainsearch();

        System.out.println("Choose an option:");
        System.out.println("1. Search by train number");
        System.out.println("2. Search by train name");

        int choice = sc.nextInt();
        sc.nextLine(); // to clear the newline after nextInt

        switch (choice) {
            case 1:
                System.out.print("Enter train number: ");
                int trainno = sc.nextInt();
                ts.train(trainno);
                break;

            case 2:
                System.out.print("Enter train name: ");
                String trainName = sc.nextLine();
                ts.train(trainName);
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}