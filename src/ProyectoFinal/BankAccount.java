package ProyectoFinal;

public class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Depósito exitoso!!!");
        } else {
            System.out.println("El monto ingresado no es correcto");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            System.out.println("Extracción exitosa!!!");
        } else {
            System.out.println("Fondos insuficientes o monto inválido!!!");
        }
    }

    public void displayBalance() {
        System.out.println("Saldo: " + this.balance);
    }
}
