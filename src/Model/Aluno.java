package Model;

public class Aluno {
    private String nome;
    private int idade;
    private String email;
    private String cpf;
    private String telefone;
    private Endereco endereco;
    private double peso;
    private double altura;
    private double imc;
    private Plano plano;
    private String classificacao;



    public Aluno (String nome, int idade, String email, String cpf, String telefone,Endereco endereco, double peso,
                  double altura, double imc, Plano plano, String classificacao) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.cpf = cpf;
        this.telefone = telefone;
        this.endereco = endereco;
        this.peso = peso;
        this.altura = altura;
        this.imc = imc;
        this.plano = plano;
        this.classificacao = classificacao;

    }

    public String getNome() {
        return nome;
    }
    public int getIdade() {
        return idade;
    }
    public String getEmail() {
        return email;
    }
    public String getCpf() {
        return cpf;
    }
    public double getPeso() {
        return peso;
    }
    public double getAltura() {
        return altura;
    }
    public String getTelefone() {
        return telefone;
    }
    public Endereco getEndereco() {
        return endereco;
    }
    public Plano getPlano() {
        return plano;
    }
    public double getImc() {
        return imc;
    }
    public String getClassificacao() {
        return classificacao;
    }

    @Override
    public String toString() {
        return
                "\n ====== ALUNO ======"+
                        "\nNome: " + nome +
                        "\nIdade: " + idade +
                        "\nemail: " + email +
                        "\nCPF: " + cpf +
                        "\nTelefone: " + telefone +
                        "\nEndereço: " + endereco +
                        "\nPeso: " + peso +
                        "\nAltura: " + altura +
                       "\nPlano: " + plano +
                        "\nIMC: " + imc +
                        "\nClassificacao: " + classificacao;
    }

}
