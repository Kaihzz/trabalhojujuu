package jujutrabalhosjava2anoatividade002;

public class InterfacePrincipal {

	public static void main1(String[] args) {}

	public int menu() {
        System.out.println("");
        System.out.println(" ========== MENU DE OPÇÕES ====================");
        System.out.println("");
        System.out.println("   [ 1 ] - Abrir conta bancária (Máximo 3)");
        System.out.println("   [ 2 ] - Depositar");
        System.out.println("   [ 3 ] - Sacar");
        System.out.println("   [ 4 ] - Transferir");
        System.out.println("   [ 5 ] - Relatório Geral");
        System.out.println("   [ 6 ] - Sair");
        System.out.println("");
        System.out.println(" ============================================== ");
        System.out.print("  Escolha uma opção: ");     
        return new BibliotecaUtil().leInteiro();
}
		    public ContaBancaria leDadosAberturaConta() {
		        System.out.println("");
		        System.out.println(" ========ABERTURA DE CONTA BANCÁRIA============");
		        System.out.println("");
		        System.out.print("  Titular........: ");
		        String titular = new BibliotecaUtil().leString();
		        System.out.print("  Numero da Conta: ");
		        int numeroConta = new BibliotecaUtil().leInteiro();
		        System.out.print("  Digito da Conta: ");
		        int digitoConta = new BibliotecaUtil().leInteiro();

		        ContaBancaria conta = new ContaBancaria();
		        conta.setTitular(titular);
		        conta.setNumeroConta(numeroConta);
		        conta.setDigitoConta(digitoConta);
		        conta.setSaldo(0.0);
		        conta.setContaAtiva(false);

		        return conta;
		    }

		    public ContaBancaria encontraContaBancaria(int numeroConta, int digitoConta,
		            ContaBancaria conta1, ContaBancaria conta2, ContaBancaria conta3) {

		        if (conta1.getNumeroConta() == numeroConta && conta1.getDigitoConta() == digitoConta) {
		            return conta1;
		        }
		        if (conta2.getNumeroConta() == numeroConta && conta2.getDigitoConta() == digitoConta) {
		            return conta2;
		        }
		        if (conta3.getNumeroConta() == numeroConta && conta3.getDigitoConta() == digitoConta) {
		            return conta3;
		        }
		        return null;
		    }

		    public void listaContas(ContaBancaria conta) {
		        if (conta.getNumeroConta() != -1) {
		            System.out.println("  Titular........: " + conta.getTitular());
		            System.out.println("  Conta-Digito...: " + conta.getNumeroConta() + "-" + conta.getDigitoConta());
		            System.out.println("  Situação.......: " + (conta.isContaAtiva() ? "Conta ativa" : "Conta inativa"));
		             System.out.printf("  Saldo..........: R$ %.2f\n", conta.getSaldo());
		        }
		    }

		    public static void main(String[] args) {
		        ContaBancaria contaBancaria1 = new ContaBancaria();
		        ContaBancaria contaBancaria2 = new ContaBancaria();
		        ContaBancaria contaBancaria3 = new ContaBancaria();

		        int opcaoEscolhida;
		        int contConta = 0;
		        InterfacePrincipal menu = new InterfacePrincipal();

		        do {
		            opcaoEscolhida = menu.menu();

		            switch (opcaoEscolhida) {

		                case 1: {
		                    ContaBancaria contaBancaria = new ContaBancaria();

		                    contaBancaria = menu.leDadosAberturaConta();

		                    if (menu.encontraContaBancaria(contaBancaria.getNumeroConta(), contaBancaria.getDigitoConta(),
		                            contaBancaria1, contaBancaria2, contaBancaria3) == null) {

		                        if (contConta == 0) {
		                            contaBancaria1 = contaBancaria;
		                            if (contaBancaria1.abreContaBancaria()) {
		                                System.out.println("\n  --> Abertura da conta "
		                                        + contaBancaria1.getNumeroConta() + "-" +
		                                        contaBancaria1.getDigitoConta() + " realizada " +
		                                        "com sucesso!!!");
		                            } else {
		                                System.out.println("\n  --> Conta já está ativa!!!");
		                            }
		                            contConta++;
		                        } else if (contConta == 1) {
		                            contaBancaria2 = contaBancaria;
		                            if (contaBancaria2.abreContaBancaria()) {
		                                System.out.println("\n  --> Abertura da conta "
		                                        + contaBancaria2.getNumeroConta() + "-" +
		                                        contaBancaria2.getDigitoConta() + " realizada " +
		                                        "com sucesso!!!");
		                            } else {
		                                System.out.println("\n  --> Conta já está ativa!!!");
		                            }
		                            contConta++;
		                        } else if (contConta == 2) {
		                            contaBancaria3 = contaBancaria;
		                            if (contaBancaria3.abreContaBancaria()) {
		                                System.out.println("\n  --> Abertura da conta "
		                                        + contaBancaria3.getNumeroConta() + "-" +
		                                        contaBancaria3.getDigitoConta() + " realizada " +
		                                        "com sucesso!!!");
		                            } else {
		                                System.out.println("\n  --> Conta já está ativa!!!");
		                            }
		                            contConta++;
		                        } else {
		                            System.out.println("\n  --> O máximo de contas que podem ser abertas é 3");
		                        }
		                    } else {
		                        System.out.println("\n  --> Esta conta já está cadastrada!!!");
		                    }

		                    System.out.println("");
		                    System.out.println(" ========TÉRMINO DO PROCESSO DE ABERTURA======");
		                   

		                    break;
		                }
		                case 2: {
		                    System.out.println("");
		                    System.out.println(" ========DEPÓSITO DE CONTA BANCÁRIA============");
		                    System.out.println("");

		                    System.out.print("  Numero da Conta..: ");
		                    int numeroConta = new BibliotecaUtil().leInteiro();

		                    System.out.print("  Digito da Conta..: ");
		                    int digitoConta = new BibliotecaUtil().leInteiro();

		                    System.out.print("  Valor............: ");
		                    double valor = new BibliotecaUtil().leReal();

		                    if (valor > 0.0) {
		                        ContaBancaria contaProcurada = menu.encontraContaBancaria(numeroConta, digitoConta,
		                                contaBancaria1, contaBancaria2, contaBancaria3);

		                        if (contaProcurada == null) {
		                            System.out.println("\n  --> Esta conta não existe!!!");
		                        } else {
		                            if (contaProcurada.deposita(valor)) {
		                                System.out.printf("\n  --> O valor de R$ %,.2f foi depositado na conta! O saldo agora é de R$ %,.2f\n",
		                                        valor, contaProcurada.getSaldo());
		                            } else {
		                                System.out.println("\n  --> Conta inativa ou operação inválida!!!");
		                            }
		                        }
		                    } else {
		                        System.out.printf("\n  --> Esta operação não permite valores negativos ou o valor ZERO!\n");
		                    }

		                    System.out.println("");
		                    System.out.println(" ========TÉRMINO DO PROCESSO DE DEPÓSITO======");
		                    System.out.println("");

		                    break;
		                }
		                case 3: {
		                    System.out.println("");
		                    System.out.println(" ========SAQUE DE CONTA BANCÁRIA============");
		                    System.out.println("");

		                    System.out.print("  Numero da Conta..: ");
		                    int numeroConta = new BibliotecaUtil().leInteiro();

		                    System.out.print("  Digito da Conta..: ");
		                    int digitoConta = new BibliotecaUtil().leInteiro();

		                    System.out.print("  Valor............: ");
		                    double valor = new BibliotecaUtil().leReal();

		                    if (valor > 0.0) {
		                        ContaBancaria contaProcurada = menu.encontraContaBancaria(numeroConta, digitoConta,
		                                contaBancaria1, contaBancaria2, contaBancaria3);

		                        if (contaProcurada == null) {
		                            System.out.println("\n  --> Esta conta não existe!!!");
		                        } else {
		                            if (contaProcurada.saca(valor)) {
		                                System.out.printf("\n  --> O valor de R$ %,.2f foi retirado da conta! O saldo agora é de R$ %,.2f\n",
		                                        valor, contaProcurada.getSaldo());
		                            } else {
		                                if (!contaProcurada.isContaAtiva()) {
		                                    System.out.println("\n  --> Conta inativa!!!");
		                                } else {
		                                    System.out.printf("\n  --> Saldo da conta é inválido. A conta possui o montante de R$ %,.2f\n",
		                                            contaProcurada.getSaldo());
		                                }
		                            }
		                        }
		                    } else {
		                        System.out.printf("\n  --> Esta operação não permite valores negativos ou o valor ZERO!\n");
		                    }

		                    System.out.println("");
		                    System.out.println(" ========TÉRMINO DO PROCESSO DE SAQUE======");
		                    System.out.println("");
		                    break;
		                }
		                case 4: {
		                    System.out.println("");
		                    System.out.println(" ========TRANSFERÊNCIA DE CONTA BANCÁRIA============");
		                    System.out.println("");
		                    System.out.print("  Numero da Conta de origem...: ");
		                    int numeroContaOrigem = new BibliotecaUtil().leInteiro();

		                    System.out.print("  Digito da Conta de origem...: ");
		                    int digitoContaOrigem = new BibliotecaUtil().leInteiro();

		                    System.out.print("  Numero da Conta de destino...: ");
		                    int numeroContaDestino = new BibliotecaUtil().leInteiro();

		                    System.out.print("  Digito da Conta de destino...: ");
		                    int digitoContaDestino = new BibliotecaUtil().leInteiro();

		                    System.out.print("  Valor.......................: ");
		                    double valor = new BibliotecaUtil().leReal();

		                    if (valor > 0.0) {
		                        ContaBancaria contaProcuradaOrigem = menu.encontraContaBancaria(numeroContaOrigem, digitoContaOrigem,
		                                contaBancaria1, contaBancaria2, contaBancaria3);

		                        ContaBancaria contaProcuradaDestino = menu.encontraContaBancaria(numeroContaDestino, digitoContaDestino,
		                                contaBancaria1, contaBancaria2, contaBancaria3);

		                        if (contaProcuradaOrigem == null) {
		                            System.out.println("\n  --> A conta de origem não existe!!!");
		                        } else if (contaProcuradaDestino == null) {
		                            System.out.println("\n  --> A conta de destino não existe!!!");
		                        } else {
		                            double saldoContaOrigemAntesT = contaProcuradaOrigem.getSaldo();
		                            double saldoContaDestinoAntesT = contaProcuradaDestino.getSaldo();

		                            if (contaProcuradaOrigem.transfere(contaProcuradaDestino, valor)) {
		                                System.out.printf("\n  --> Saldo de origem antes da transferência...: R$ %,.2f\n", saldoContaOrigemAntesT);
		                                System.out.printf("  --> Saldo de destino antes da transferência...: R$ %,.2f\n", saldoContaDestinoAntesT);
		                                System.out.printf("  --> Saldo de origem depois da transferência...: R$ %,.2f\n", contaProcuradaOrigem.getSaldo());
		                                System.out.printf("  --> Saldo de destino depois da transferência...: R$ %,.2f\n", contaProcuradaDestino.getSaldo());
		                            } else {
		                                if (!contaProcuradaOrigem.isContaAtiva() || !contaProcuradaDestino.isContaAtiva()) {
		                                    System.out.println("\n  --> Conta inativa!!!");
		                                } else {
		                                    System.out.printf("\n  --> Saldo da conta de origem é inválido. A conta possui o montante de R$ %,.2f\n",
		                                            saldoContaOrigemAntesT);
		                                }
		                            }
		                        }
		                    } else {
		                        System.out.printf("\n  --> Esta operação não permite valores negativos ou o valor ZERO!\n");
		                    }

		                    System.out.println("");
		                    System.out.println(" ========TÉRMINO DO PROCESSO DE TRANSFERÊNCIA======");
		                    System.out.println("");
		                    break;
		                }
		                case 5: {
		                    System.out.println("");
		                    System.out.println("");
		                    System.out.println(" ========LISTAGEM DE CONTAS BANCÁRIAS============");  
		                    System.out.println("");
		                    boolean temConta = contaBancaria1.getNumeroConta() != -1 ||
		                                       contaBancaria2.getNumeroConta() != -1 ||
		                                       contaBancaria3.getNumeroConta() != -1;
		                    
		                    if (!temConta) {
		                        System.out.println("  Não há contas bancárias cadastradas!!!");
		                    } else {
		                        if (contaBancaria1.getNumeroConta() != -1) {
		                            menu.listaContas(contaBancaria1);
		                            System.out.println("");
		                        }
		                        if (contaBancaria2.getNumeroConta() != -1) {
		                            menu.listaContas(contaBancaria2);
		                            System.out.println("");
		                        }
		                        if (contaBancaria3.getNumeroConta() != -1) {
		                            menu.listaContas(contaBancaria3);
		                        }
		                    }
		                    System.out.println("");
		                    System.out.println(" =======TÉRMINO DO PROCESSO DE LISTAGEM=======");
		                    break;
		                }
		            }
		        } while (opcaoEscolhida != 6);
		}
}