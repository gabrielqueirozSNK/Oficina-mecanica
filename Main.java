import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Veiculo> veiculos = new ArrayList<>();
        ArrayList<Funcionarios> funcionarios = new ArrayList<>();
        int op = 0;

        while (op != 7) {
            System.out.println("\n--- MENU DA OFICINA ---");
            System.out.println("1 - Cadastrar novo veiculo");
            System.out.println("2 - Cadastrar funcionario");
            System.out.println("3 - Anotar um servico");
            System.out.println("4 - Colocar mecanico num carro");
            System.out.println("5 - Ver ficha de um carro");
            System.out.println("6 - Listar a equipe");
            System.out.println("7 - Sair do programa");
            System.out.print("O que deseja fazer? ");
            
            op = sc.nextInt();
            sc.nextLine();

            if (op == 1) {
                System.out.print("Placa do carro: ");
                String pl = sc.nextLine();
                System.out.print("Modelo: ");
                String mod = sc.nextLine();
                System.out.print("Ano de fabricacao: ");
                int ano = sc.nextInt();
                sc.nextLine();
                System.out.print("Qual o motor: ");
                String mot = sc.nextLine();
                System.out.print("Quantos cavalos: ");
                int cv = sc.nextInt();
                
                Veiculo v = new Veiculo(pl, mod, ano, mot, cv);
                veiculos.add(v);
                System.out.println("Carro salvo no sistema!");
            } 
            else if (op == 2) {
                System.out.print("Nome do funcionario: ");
                String nome = sc.nextLine();
                System.out.print("Cargo dele: ");
                String cargo = sc.nextLine();
                
                funcionarios.add(new Funcionarios(nome, cargo));
                System.out.println("Funcionario adicionado!");
            }
            else if (op == 3) {
                System.out.print("Qual a placa do carro? ");
                String busca = sc.nextLine();
                Veiculo achado = null;
                
                for(Veiculo v : veiculos) {
                    if(v.getPlaca().equalsIgnoreCase(busca)) achado = v;
                }
                
                if(achado != null) {
                    System.out.print("O que foi feito no carro? ");
                    String serv = sc.nextLine();
                    achado.addServico(serv);
                    System.out.println("Servico gravado.");
                } else {
                    System.out.println("Placa nao encontrada.");
                }
            }
            else if (op == 4) {
                System.out.print("Placa do carro: ");
                String placaBuscada = sc.nextLine();
                Veiculo carroAchei = null;
                
                for(Veiculo v : veiculos) {
                    if(v.getPlaca().equalsIgnoreCase(placaBuscada)) carroAchei = v;
                }

                if(carroAchei != null) {
                    System.out.print("Nome do mecanico/funcionario: ");
                    String nomeBusca = sc.nextLine();
                    Funcionarios funcAchei = null;
                    
                    for(Funcionarios f : funcionarios) {
                        if(f.getNome().equalsIgnoreCase(nomeBusca)) funcAchei = f;
                    }

                    if(funcAchei != null) {
                        carroAchei.addFuncionario(funcAchei);
                        System.out.println("Mecanico colocado no servico do carro.");
                    } else {
                        System.out.println("Funcionario nao existe no sistema.");
                    }
                } else {
                    System.out.println("Placa nao encontrada.");
                }
            }
            else if (op == 5) {
                System.out.print("Digita a placa pra buscar: ");
                String busca = sc.nextLine();
                boolean encontrou = false;
                
                for(Veiculo v : veiculos) {
                    if(v.getPlaca().equalsIgnoreCase(busca)) {
                        v.mostrarDados();
                        encontrou = true;
                    }
                }
                if(!encontrou) System.out.println("Carro nao ta cadastrado.");
            }
            else if (op == 6) {
                System.out.println("\n--- EQUIPE DA OFICINA ---");
                if (funcionarios.isEmpty()) {
                    System.out.println("Ninguem cadastrado ainda.");
                } else {
                    for(Funcionarios f : funcionarios) {
                        f.mostrarDados();
                    }
                }
            }
            else if (op == 7) {
                System.out.println("Fechando tudo... flw");
            }
            else {
                System.out.println("Opcao invalida, digita de novo.");
            }
        }
        sc.close();
    }
}