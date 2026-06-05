import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws Exception {
        Storage storage = new Storage("bank.dat");

        Bank bank;
        if (storage.fileExists()){
            bank = storage.load();
            System.out.println("Банк загружен из файла!");
        }else {
            bank = new Bank("MyBank");
            System.out.println("Создан новый банк!");
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running){
            System.out.println("\n===МЕНЮ===");
            System.out.println("1. Создать счет");
            System.out.println("2. Показать все счета");
            System.out.println("3. Пополнить счет");
            System.out.println("4. Снять деньги");
            System.out.println("5. Перевод между счетами");
            System.out.println("6. История операций");
            System.out.println("0. Выход");
            System.out.println("Выберите пункт: ");

            String choice = scanner.nextLine();
            switch (choice){
                case "1":
                    System.out.println("Имя владельца: ");
                    String owner = scanner.nextLine();
                    System.out.println("Начальный баланс: ");
                    double balance = Double.parseDouble(scanner.nextLine());
                    bank.createAccount(owner, balance);
                    storage.save(bank);
                    break;

                case "2":
                    bank.printAllAccounts();
                    break;

                case "3":
                    System.out.println("Номер счета: ");
                    String depId = scanner.nextLine();
                    BankAccount depAcc = bank.findAccount(depId);
                    if (depAcc != null){
                        System.out.println("Сумма: ");
                        double amount = Double.parseDouble(scanner.nextLine());
                        depAcc.deposit(amount);
                        storage.save(bank);
                    }
                    break;

                case "4":
                    System.out.println("Номер счета: ");
                    String witId = scanner.nextLine();
                    BankAccount witAcc = bank.findAccount(witId);
                    if (witAcc != null){
                        System.out.println("Сумма: ");
                        double amount = Double.parseDouble(scanner.nextLine());
                        witAcc.withdraw(amount);
                        storage.save(bank);
                    }
                    break;

                case "5":
                    System.out.println("Счет отправителя: ");
                    String fromId = scanner.nextLine();
                    System.out.println("Счет получателя: ");
                    String toId = scanner.nextLine();
                    System.out.println("Сумма: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    bank.transfer(fromId, toId, amount);
                    storage.save(bank);
                    break;

                case "6":
                    System.out.println("Номер счета: ");
                    String histId = scanner.nextLine();
                    BankAccount histAcc = bank.findAccount(histId);
                    if(histAcc != null){
                        histAcc.printHistory();
                    }
                    break;

                case "0":
                    running = false;
                    System.out.println("До свидания!");
                    break;

                default:
                    System.out.println("Невыерный пункт!");
            }
        }
        scanner.close();
    }
}