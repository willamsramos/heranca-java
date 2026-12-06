package entities;

public class BusinessAccount extends Account {

  private Double limiteDeEmprestimo;

  public BusinessAccount() {
    super();
  }

  public BusinessAccount(Integer numero, Double saldo, String titular, Double limiteDeEmprestimo) {
    super(numero, saldo, titular);
    this.limiteDeEmprestimo = limiteDeEmprestimo;
  }

  public Double getLimiteDeEmprestimo() {
    return limiteDeEmprestimo;
  }

  public void setLimiteDeEmprestimo(Double limiteDeEmprestimo) {
    this.limiteDeEmprestimo = limiteDeEmprestimo;
  }

  public void emprestimo(Double quantidade) {
    if (quantidade <= limiteDeEmprestimo) {
      saldo = quantidade - 10.0;
    }

  }

}
