package jujutrabalhosjava2anoatividade002;

	public class ContaBancaria {
	    private String titular;
	    private double saldo;
	    private int numeroConta;
	    private int digitoConta;
	    private boolean isContaAtiva;

	    // Construtor padrão
	    public ContaBancaria() {
	        this.titular = "";
	        this.saldo = 0.0;
	        this.numeroConta = -1;
	        this.digitoConta = -1;
	        this.isContaAtiva = false;
	    }

	    // Construtor com parâmetros
	    public ContaBancaria(String titular, double saldo, int numeroConta, int digitoConta, boolean isContaAtiva) {
	        this.titular = titular;
	        this.saldo = saldo;
	        this.numeroConta = numeroConta;
	        this.digitoConta = digitoConta;
	        this.isContaAtiva = isContaAtiva;
	    }

	    // get set (67)
	    public String getTitular() {
	        return titular;
	    }

	    public void setTitular(String titular) {
	        this.titular = titular;
	    }

	    public double getSaldo() {
	        return saldo;
	    }

	    public void setSaldo(double saldo) {
	        this.saldo = saldo;
	    }

	    public int getNumeroConta() {
	        return numeroConta;
	    }

	    public void setNumeroConta(int numeroConta) {
	        this.numeroConta = numeroConta;
	    }

	    public int getDigitoConta() {
	        return digitoConta;
	    }

	    public void setDigitoConta(int digitoConta) {
	        this.digitoConta = digitoConta;
	    }

	    public boolean isContaAtiva() {
	        return isContaAtiva;
	    }

	    public void setContaAtiva(boolean isContaAtiva) {
	        this.isContaAtiva = isContaAtiva;
	    }

	    // Métodos de negócio
	    public boolean abreContaBancaria() {
	        if (!this.isContaAtiva) {
	            this.isContaAtiva = true;
	            return true;
	        }
	        return false;
	    }

	    public boolean deposita(double valor) {
	        if (this.isContaAtiva && valor > 0) {
	            this.saldo += valor;
	            return true;
	        }
	        return false;
	    }

	    public boolean saca(double valor) {
	        if (this.isContaAtiva && valor > 0 && this.saldo >= valor) {
	            this.saldo -= valor;
	            return true;
	        }
	        return false;
	    }

	    public boolean transfere(ContaBancaria destino, double valor) {
	        if (this.saca(valor)) {
	            destino.deposita(valor);
	            return true;
	        }
	        return false;
	    }
	}
