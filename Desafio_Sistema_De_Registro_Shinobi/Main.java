package Desafio_Sistema_De_Registro_Shinobi;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ShinobiRepositorio repositorio = new ShinobiRepositorio();
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        boolean usandoSistema = true;

        while (usandoSistema) {
            System.out.println("=== Sistema de Registro de Usuários ===");
            System.out.println("1. Adicionar novo usuário");
            System.out.println("2. Listar todos os usuários");
            System.out.println("3. Buscar usuário...");
            System.out.println("4. Editar usuário");
            System.out.println("5. Excluir usuário");
            System.out.println("0. Sair do sistema");

            System.out.print("Escolha uma opção: ");
            int resposta;
            try {
                resposta = scanner.nextInt();
            } catch (InputMismatchException e) {
                resposta = -1;
            }
            scanner.nextLine();

            switch (resposta) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Senha: ");
                    String senha = scanner.nextLine();

                    System.out.print("Habilidades (separadas por vírgula): ");
                    String textoHabilidades = scanner.nextLine();

                    List<String> habilidades = new ArrayList<>();
                    for (String habilidade : textoHabilidades.split(",")) {
                        habilidades.add(habilidade.trim());
                    }

                    Shinobi novo = new Shinobi(nome, email, senha, habilidades);
                    repositorio.adicionarShinobi(novo);

                    System.out.println("Shinobi registrado com ID " + novo.getId() + "!");
                    break;

                case 2:
                    List<Shinobi> lista = repositorio.listarShinobis();

                    if (lista.isEmpty()) {
                        System.out.println("Nenhum usuário cadastrado.");
                    } else {
                        for (Shinobi ninja : lista) {
                            System.out.println(ninja);
                        }
                    }

                    break;

                case 3:
                    boolean buscando = true;

                    while (buscando) {
                        System.out.println("--- Opções de Busca ---");
                        System.out.println("1. Buscar por ID");
                        System.out.println("2. Buscar por Nome");
                        System.out.println("3. Buscar por Email");
                        System.out.println("4. Buscar por Data de Cadastro (ex: 15/11/2025)");
                        System.out.println("0. Voltar ao menu principal");

                        System.out.print("Escolha uma opção: ");
                        int opcaoBusca;
                        try {
                            opcaoBusca = scanner.nextInt();
                        } catch (InputMismatchException e) {
                            opcaoBusca = -1;
                        }
                        scanner.nextLine();

                        switch (opcaoBusca) {
                            case 1:
                                System.out.print("ID: ");
                                long idBusca;
                                try {
                                    idBusca = scanner.nextLong();
                                } catch (InputMismatchException e) {
                                    idBusca = -1;
                                }
                                scanner.nextLine();

                                Shinobi encontrado = repositorio.buscarPorId(idBusca);

                                if (encontrado == null) {
                                    System.out.println("Nenhum usuário encontrado.");
                                } else {
                                    System.out.println(encontrado);
                                }
                                break;

                            case 2:
                                System.out.print("Nome (ou parte dele): ");
                                String nomeBusca = scanner.nextLine();

                                List<Shinobi> porNome = repositorio.buscarPorNome(nomeBusca);

                                if (porNome.isEmpty()) {
                                    System.out.println("Nenhum usuário encontrado.");
                                } else {
                                    for (Shinobi ninja : porNome) {
                                        System.out.println(ninja);
                                    }
                                }
                                break;

                            case 3:
                                System.out.print("Email: ");
                                String emailBusca = scanner.nextLine();

                                List<Shinobi> porEmail = repositorio.buscarPorEmail(emailBusca);

                                if (porEmail.isEmpty()) {
                                    System.out.println("Nenhum usuário encontrado.");
                                } else {
                                    for (Shinobi ninja : porEmail) {
                                        System.out.println(ninja);
                                    }
                                }
                                break;

                            case 4:
                                System.out.print("Data (dd/MM/aaaa): ");
                                String textoData = scanner.nextLine();

                                try {
                                    LocalDate dataBusca = LocalDate.parse(textoData, formatoData);
                                    List<Shinobi> porData = repositorio.buscarPorDataCadastro(dataBusca);

                                    if (porData.isEmpty()) {
                                        System.out.println("Nenhum usuário encontrado.");
                                    } else {
                                        for (Shinobi ninja : porData) {
                                            System.out.println(ninja);
                                        }
                                    }
                                } catch (DateTimeParseException e) {
                                    System.out.println("Data inválida. Use o formato dd/MM/aaaa.");
                                }
                                break;

                            case 0:
                                buscando = false;
                                break;

                            default:
                                System.out.println("Essa opção não existe...");
                                break;
                        }
                    }

                    break;

                case 4:
                    System.out.print("ID do usuário que será editado: ");
                    long idEditar;
                    try {
                        idEditar = scanner.nextLong();
                    } catch (InputMismatchException e) {
                        idEditar = -1;
                    }
                    scanner.nextLine();

                    if (repositorio.buscarPorId(idEditar) == null) {
                        System.out.println("Nenhum usuário encontrado.");
                    } else {
                        System.out.print("Novo nome: ");
                        String novoNome = scanner.nextLine();

                        System.out.print("Novo email: ");
                        String novoEmail = scanner.nextLine();

                        System.out.print("Nova senha: ");
                        String novaSenha = scanner.nextLine();

                        repositorio.editarShinobi(idEditar, novoNome, novoEmail, novaSenha);
                        System.out.println("Usuário editado!");
                    }

                    break;

                case 5:
                    System.out.print("ID do usuário que será excluído: ");
                    long idExcluir;
                    try {
                        idExcluir = scanner.nextLong();
                    } catch (InputMismatchException e) {
                        idExcluir = -1;
                    }
                    scanner.nextLine();

                    if (repositorio.excluirShinobi(idExcluir)) {
                        System.out.println("Usuário excluído!");
                    } else {
                        System.out.println("Nenhum usuário encontrado.");
                    }

                    break;

                case 0:
                    System.out.println("FECHANDO SISTEMA...");
                    usandoSistema = false;
                    break;

                default:
                    System.out.println("Essa opção não existe...");
                    break;
            }
        }
        scanner.close();

    }
}
