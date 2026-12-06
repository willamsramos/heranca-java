package entities;

public class SavingsAccount extends Account {

  private Double taxaDeJuros;

  public SavingsAccount() {
    super();
  }

  public SavingsAccount(Integer numero, Double saldo, String titular, Double taxaDeJuros) {
    super(numero, saldo, titular);
    this.taxaDeJuros = taxaDeJuros;
  }

  public Double getTaxaDeJuros() {
    return taxaDeJuros;
  }

  public void setTaxaDeJuros(Double taxaDeJuros) {
    this.taxaDeJuros = taxaDeJuros;
  }

  public void atualizarSaldo() {
    saldo += saldo * taxaDeJuros;
  }

}
