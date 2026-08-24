public class Funcionarios implements Imprimel {
    private String nome;
    private String cargo;

    public Funcionarios(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }

    public String getNome() { return nome; }

    @Override
    public void mostrarDados() {
        System.out.println("Nome: " + nome + " | Cargo: " + cargo);
    }
}