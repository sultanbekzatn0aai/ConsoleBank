import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Bank implements Serializable{
    private static final long serialVersionUID = 1L;

    private String name;

    private List<BankAccount> accounts = new ArrayList<>();

    private int accountCounter = 1;

    public Bank(String name){
        this.name = name;
    }

    public BankAccount createAccount(String owner, double initialBalance){

        String id = "ACC-" + String.format("%03d", accountCounter);
        accountCounter++;

        BankAccount account = new BankAccount(id, owner, initialBalance);
        accounts.add(account);

        System.out.println("Счет создан: " + account);
        return account;
    }

    public BankAccount findAccount(String id){
        for (BankAccount account : accounts){
            if (account.getId().equals(id)){
                return account;
            }
        }
        System.out.println("Счет не найден: " + id);
        return null;
    }

    public void transfer(String formId, String toId, double amount){
        BankAccount from = findAccount(formId);
        BankAccount to = findAccount(toId);

        if (from == null || to == null){
            return;
        }

        boolean succes = from.withdraw(amount);
        if (succes){
            to.deposit(amount);
            System.out.println("Перевод выполнен! ");
        }else {
            System.out.println("Перевод отклонен!");
        }
    }

    public void printAllAccounts(){
        System.out.println("=== Все счета банка " + name + "===");
        for (BankAccount account : accounts){
            System.out.println(account);
        }
    }
}
