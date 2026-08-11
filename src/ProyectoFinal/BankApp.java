package ProyectoFinal;

import java.util.Scanner;

public class BankApp {
    private BankAccount account;
    private Scanner scanner;

    public BankApp(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int option;
        do {
            displayMenu();
            option = getUserOption();
            processOption(option);
        } while (option != 4);
    }

    private void displayMenu() {
        System.out.println("\nSelecciona una opcion:");
        System.out.println("1. Depositar dinero");
        System.out.println("2. Retirar  dinero");
        System.out.println("3. Mostrar Saldo");
        System.out.println("4. Salir");
    }

    private int getUserOption() {
        return scanner.nextInt();
    }

    private void handleDeposit() {
        System.out.println("Ingrese el monto a depositar");
        double depositAmount = scanner.nextDouble();
        this.account.deposit(depositAmount);
    }

    private void handleWithdrawal() {
        System.out.println("Ingrese el monto a retirar");
        double withdrawAmount = scanner.nextDouble();
        this.account.withdraw(withdrawAmount);
    }

    private void processOption(int option) {
        switch (option) {
            case 1 -> handleDeposit();
            case 2 -> handleWithdrawal();
            case 3 -> this.account.displayBalance();
            case 4 -> System.out.println("Gracias por utilizar la app");
            default -> System.out.println("Opción no válida");
        }
    }
}
