package application;

import entities.Account;
import entities.BusinessAccount;
import entities.SavingsAccount;

public class Program05 {
  static void main(String[] args) {

    Account acc = new Account(1001, 0.0, "Alex");
    BusinessAccount bacc = new BusinessAccount(1002, 0.0, "Maria",500.0);

    // UPCASTING

    Account acc1 = bacc;
    Account acc2 = new BusinessAccount(1003, 0.0, "Bob", 200.0);
    Account acc3 = new SavingsAccount(1004, 0.0, "Rbiana", 0.01);

    // DOWNCASTING

    BusinessAccount acc4 = (BusinessAccount)acc2;
    acc4.emprestimo(100.0);

    // BusinessAccount acc5 = (BusinessAccount)acc3;
    if (acc3 instanceof BusinessAccount) {
      BusinessAccount acc5 = (BusinessAccount)acc3;
      acc5.emprestimo(200.0);
      System.out.println("Emprestimo!");
    }

    if (acc3 instanceof SavingsAccount) {
      SavingsAccount acc5 = (SavingsAccount)acc3;
      acc5.atualizarSaldo();
      System.out.println("Atualização!");
    }
  }
}
