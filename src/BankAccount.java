import java.util.Scanner;
public class BankAccount {
    String accountHolder;
    double balance;
    BankAccount(String name,double amount){
        accountHolder=name;
        balance=amount;
    }
    public static void main(String[] args){
        BankAccount obj=new BankAccount("prathima",50000);
        BankAccount obj2=new BankAccount("sakhi",10000);
        System.out.println(obj.accountHolder+"---"+obj.balance);
        System.out.println(obj2.accountHolder+"---"+obj2.balance);


    }
}
