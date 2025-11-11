package FIG3;

public class Main {
    public static void main(String[] args) {

        Company gameDev = new GameDevCompany();
        System.out.println("GameDev Company Software Creation:");
        gameDev.createSoftware();

        System.out.println("\nOutsourcing Company Software Creation:");
        Company outsource = new OutsourcingCompany();
        outsource.createSoftware();
    }
}
