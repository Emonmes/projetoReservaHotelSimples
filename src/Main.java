import java.util.Scanner;

public class Main {
    public static void main (String[] args)  {
        Scanner sc = new Scanner(System.in);
        Reserva [] reservas = new Reserva[10];
        int totalReservas = 0;
        int opcaoEscolhida;

        // reserva aleatoria para ser verificada de primeira para teste
        reservas[totalReservas] = new Reserva("Pedro", "12345678900", "Luxo", 5);
        totalReservas++;







        System.out.println("Seja Bem Vindo ao programa de reservas!");

        // loop para rodar o menu ate o usuario decidir sair
        do {
        System.out.println("Escolha uma das opcoes abaixo: ");
        System.out.println("1.Nova reserva   2.Listar reserva    3.Buscar nome de hosperde    " +
                "4.Ordenar reservas por dias (decrescente)    5.Sair ");

        opcaoEscolhida = sc.nextInt();
        sc.nextLine();

        switch (opcaoEscolhida){
            case 1:
                if (totalReservas >= reservas.length){
                    System.out.println("Limites de reservas atingido!");
                    break;
                }
                System.out.println("Digite o seu nome:  ");
                String nomeHospede = sc.nextLine();

                System.out.println("Digite o seu cpf: ");
                String cpf = sc.nextLine();

                System.out.println("Digite o tipo de quarto: (\"Standard\", \"Luxo\", \"Presidencial\"");
                String tipoQuarto = sc.nextLine();
                if (!tipoQuarto.equalsIgnoreCase("standard") &&
                        !tipoQuarto.equalsIgnoreCase("luxo") &&
                        !tipoQuarto.equalsIgnoreCase("presidencial")) {
                    System.out.println("Erro: tipo de quarto inválido. Escolha entre Standard, Luxo ou Presidencial.");
                    break;
                }

                System.out.println("Digite quantos dias de estadia deseja: (Valor da diaria: 70,50R$) ");
                int numeroDias = sc.nextInt();
                sc.nextLine();
                if (numeroDias <= 0) {
                    System.out.println("Erro: número de dias deve ser maior que zero.");
                    break;
                }

                reservas[totalReservas] = new Reserva(nomeHospede, cpf, tipoQuarto, numeroDias);
                totalReservas++;

                System.out.println(" Reserva Realizada com sucesso!");
                System.out.println(" O total deu: " + reservas[totalReservas - 1].calcularValorTotal());
                break;

            case 2:
                System.out.println("--- LISTA DE RESERVA ---");
                if (totalReservas == 0) {
                    System.out.println("Nenhuma reserva cadastrada.");
                } else {
                    for (int i = 0; i < totalReservas; i++) {
                        System.out.println(reservas[i]);
                    }
                }
                break;

            case 3:
                System.out.println("Digite o nome do hospede que deseja buscar:");

                String buscaNome = sc.nextLine();
                boolean encontrado = false;

                for (int i = 0; i < totalReservas; i++) {
                    if (reservas[i].getNomeHospede().equalsIgnoreCase(buscaNome)) {
                        System.out.println("Reserva encontrada: " + reservas[i]);
                        encontrado = true;
                    }
                }

                if (!encontrado) {
                    System.out.println("Nenhuma reserva encontrada para o nome informado.");
                }
                break;

            case 4:
                if (totalReservas == 0) {
                    System.out.println("Nenhuma reserva cadastrada para ordenar.");
                } else {
                    // Bubble Sort em ordem decrescente
                    for (int i = 0; i < totalReservas - 1; i++) {
                        for (int j = 0; j < totalReservas - i - 1; j++) {
                            if (reservas[j].getNumeroDias() < reservas[j + 1].getNumeroDias()) {
                                // troca
                                Reserva temp = reservas[j];
                                reservas[j] = reservas[j + 1];
                                reservas[j + 1] = temp;
                            }
                        }
                    }
                    System.out.println("--- Reservas ordenadas por dias (decrescente) ---");
                    for (int i = 0; i < totalReservas; i++) {
                        System.out.println(reservas[i]);
                    }
                }
                break;


            case 5:
                System.out.println("Programa finalizado, Até logo!");
                break;

            default:
                System.out.println("Opção inválida! Tente novamente.");
                break;
            }


        }while (opcaoEscolhida != 5);


        sc.close();



        }
    }
