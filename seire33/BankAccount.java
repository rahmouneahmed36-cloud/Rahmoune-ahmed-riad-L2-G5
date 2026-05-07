package seire33;

//===== BankAccount.java =====
public class BankAccount {

 // الخصائص الخاصة (private attributes)
 private String ownerName;
 private double balance;

 // Constructor — يُهيّئ الاسم والرصيد عند إنشاء الكائن
 public BankAccount(String ownerName, double balance) {
     this.ownerName = ownerName;
     this.balance = balance;
 }

 // إيداع مبلغ في الحساب
 public void deposit(double amount) {
     if (amount > 0) {
         balance += amount;
     }
 }

 // سحب مبلغ — فقط إذا كان الرصيد كافياً
 public void withdraw(double amount) {
     if (amount > 0 && amount <= balance) {
         balance -= amount;
     } else {
         System.out.println("رصيد غير كافٍ!");
     }
 }

 // Getters
 public double getBalance()   { return balance; }
 public String getOwnerName() { return ownerName; }

 // Setters
 public void setOwnerName(String name)    { this.ownerName = name; }
 public void setBalance(double balance)   { this.balance = balance; }

 // toString — طباعة معلومات الحساب
 @Override
 public String toString() {
     return "Owner: " + ownerName + " | Balance: " + balance;
 }
}

