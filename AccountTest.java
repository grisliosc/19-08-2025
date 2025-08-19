public class AccountTest {
    public static void main(String[] args) {

        
        SavingsAccount sa0001 = new SavingsAccount();
        sa0001.balance = 1500;
        sa0001.name = "Grisli";
        sa0001.interestRate = 0.02; 
        sa0001.displayCustomer();

        System.out.println("");

        SavingsAccount sa0002 = new SavingsAccount();
        sa0002.balance = 2000;
        sa0002.name = "Raihan";
        sa0002.displayCustomer();

        System.out.println("");

        SavingsAccount sa0003 = new SavingsAccount();
        sa0003.balance = 4000;
        sa0003.name = "Amalia";
        sa0003.interestRate = 0.05;
        sa0003.displayCustomer();
    }
}