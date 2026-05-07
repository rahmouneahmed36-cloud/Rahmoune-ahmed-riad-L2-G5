package seire33;

public class TestBankAccount {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Ali", 1000.0);

        account.deposit(500);          // يصبح الرصيد 1500
        account.withdraw(200);         // يصبح الرصيد 1300
        account.withdraw(2000);        // سيطبع "رصيد غير كافٍ!"

        account.setOwnerName("Ahmed"); // تعديل الاسم

        System.out.println(account);   // Ahmed | Balance: 1300.0
        System.out.println("Balance: " + account.getBalance());
    }
}
