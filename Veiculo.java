import java.util.ArrayList;

public class Veiculo implements Imprimel {
    private String placa;
    private String modelo;
    private int ano;
    private Motor motor; 
    private ArrayList<Funcionarios> funcionariosAlocados;
    private ArrayList<String> listaServicos;

    public Veiculo(String placa, String modelo, int ano, String descMotor, int cv) {
        this.placa = placa;
        this.modelo = modelo;
        this.ano = ano;
        this.motor = new Motor(descMotor, cv); 
        this.funcionariosAlocados = new ArrayList<>();
        this.listaServicos = new ArrayList<>();
    }

    public String getPlaca() { return placa; }

    public void addFuncionario(Funcionarios f) {
        funcionariosAlocados.add(f);
    }

    public void addServico(String s) {
        listaServicos.add(s);
    }

    @Override
    public void mostrarDados() {
        System.out.println("\n== DADOS DO VEICULO ==");
        System.out.println("Placa: " + placa + " - Carro: " + modelo + " (" + ano + ")");
        System.out.println("Motor: " + motor.getModelo() + " - " + motor.getPotencia() + "cv");
        
        System.out.println("\nServicos feitos:");
        if (listaServicos.isEmpty()) {
            System.out.println("Nenhum servico registrado");
        } else {
            for(String serv : listaServicos) {
                System.out.println("-> " + serv);
            }
        }

        System.out.println("\nMecanicos que mexeram:");
        if (funcionariosAlocados.isEmpty()) {
            System.out.println("Ninguem alocado ainda");
        } else {
            for(Funcionarios f : funcionariosAlocados) {
                System.out.println("-> " + f.getNome());
            }
        }
    }
}