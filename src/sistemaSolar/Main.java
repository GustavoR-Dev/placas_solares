package sistemaSolar;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Bateria bateria = new Bateria();
        Calculador calculador = new Calculador();
        JdbcConnection banco = new JdbcConnection();

        int opcao;
        do {
            System.out.println("\n======= SISTEMA SOLAR RESIDENCIAL =======");
            System.out.println("[1] Inserir dados da residência");
            System.out.println("[2] Calcular produção e consumo");
            System.out.println("[3] Calcular ângulo ideal dos painéis");
            System.out.println("[4] Ver saldo mensal de energia");
            System.out.println("[5] Consultar banco de dados");
            System.out.println("[0] Sair");
            System.out.print("Escolha uma opção: ");

            while (!input.hasNextInt()) {
                System.out.print("Digite uma opção válida: ");
                input.next(); // descarta entrada inválida
            }
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    try {
                        // Entrada de dados para o clima
                        System.out.print("Informe o clima [1-Ensolarado, 2-Nublado, 3-Chuvoso]: ");
                        bateria.setClima(input.nextInt());

                        // Entrada de dados para a residência
                        System.out.print("Quantidade de pessoas na casa: ");
                        bateria.setQtdPessoas(input.nextInt());

                        System.out.print("Consumo médio por pessoa (kWh): ");
                        bateria.setKwhPessoa(input.nextDouble());

                        System.out.print("Quantidade de painéis solares: ");
                        bateria.setQtdPaineis(input.nextInt());

                        System.out.print("Geração média por painel (kWh): ");
                        bateria.setKwhPainel(input.nextDouble());

                        // Taxa de eficiência como double
                        System.out.print("Taxa de eficiência (ex: 0.8): ");
                        String taxaTexto = input.next().replace(",", ".");
                        double taxa = Double.parseDouble(taxaTexto);
                        if (taxa <= 0 || taxa > 1) {
                            System.out.println("Erro: a taxa de eficiência deve ser entre 0 e 1.");
                        } else {
                            bateria.setTaxaE(taxa);
                            System.out.println("Dados inseridos com sucesso!");
                        }
                    } catch (Exception e) {
                        System.out.println("Erro ao inserir dados. Verifique se todos os valores são válidos.");
                        input.nextLine(); // limpa o buffer
                    }
                    break;

                case 2:
                    if (bateria.getQtdPaineis() == 0 || bateria.getKwhPainel() == 0 || bateria.getQtdPessoas() == 0 || bateria.getKwhPessoa() == 0) {
                    System.out.println("Erro: você precisa inserir os dados da residência primeiro (opção 1).");
                    break;
                    }


                    bateria.calcularConsumo();
                    bateria.escolherClima();
                    System.out.println("Produção: " + bateria.getProducao() + " kWh");
                    System.out.println("Consumo: " + bateria.getConsumo() + " kWh");
                    break;

                case 3:
                    try {
                        System.out.print("Informe a latitude: ");
                        double latitude = Double.parseDouble(input.next().replace(",", "."));
                        calculador.setLatitude(latitude);

                        System.out.print("Informe o mês (1-12): ");
                        int mes = input.nextInt() - 1; // Calendar usa 0 a 11
                        calculador.setMes(mes);

                        System.out.print("Informe o hemisfério [Norte/Sul]: ");
                        calculador.setHemisferio(input.next());

                        calculador.CalculadoraAngulo();
                        calculador.ResultadoFinal();
                    } catch (Exception e) {
                        System.out.println("Erro ao calcular ângulo. Verifique os dados inseridos.");
                        input.nextLine();
                    }
                    break;

                case 4:
                    bateria.saldoMensal();
                    double saldo = bateria.getSaldoKWH();
                    System.out.println("Saldo mensal estimado: " + saldo + " kWh");

                    input.nextLine(); // limpar buffer
                    System.out.print("Informe o mês referente ao saldo (ex: Janeiro): ");
                    String mes = input.nextLine();

                    String tipoConsumo = bateria.getTipoConsumo(); // Usa o valor calculado
                    banco.salvarNoBanco(mes, tipoConsumo, saldo); // Salva corretamente
                    break;

                case 5:
                    banco.connectToJDBC();
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        input.close();
    }
}
