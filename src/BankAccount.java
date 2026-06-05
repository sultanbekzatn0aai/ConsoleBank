import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class BankAccount implements Serializable{
    private static final long serialVersionUID = 1L;
    private String id;
    private String owner;
    private double balance;
    private List<Transaction> transactions = new ArrayList<>();

    public BankAccount(String id, String owner, double balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

        public String getId(){
            return id;
        }

        public String getOwner(){
            return owner;
        }

        public double getBalance(){
            return balance;
        }

        public void printHistory(){
            System.out.println("История операций по счету " + id + ";");

            if (transactions.isEmpty()){
                System.out.println("Операций нет");
                return;
            }

            for (Transaction t : transactions){
                System.out.println(t);
            }
        }

    public void deposit(double amount){
        if (amount <= 0){
            System.out.println("Сумма должны быть больше 0");
            return;
        }

        balance = balance + amount;
        transactions.add(new Transaction("Пополнение", amount));
        System.out.println("Счет пополнен на " + amount + ". Новый баланс: " + balance);
    }

    public boolean withdraw(double amount){
            if (amount <= 0){
                System.out.println("Сумма должны быть больше 0");
                return false;
            }

            if (amount > balance){
                System.out.println("Недостаточно средств! Баланс: " + balance);
                return false    ;
            }

        balance = balance - amount;
        transactions.add(new Transaction("Снятие", amount));
        System.out.println("Снято " + amount + ". Новый баланс: " + balance);
        return true;
    }
    @Override
    public String toString(){
        return "Счет: [" + id + "] Владелец: " + owner + " |Баланс: " + balance;
    }
}
