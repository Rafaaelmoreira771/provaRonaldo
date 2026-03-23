package Pessoa;

public class Pessoa {
    private String nome;
    private double altura;
    private double peso;
    private double imc;

    // Construtor principal (com cálculo automático do IMC)
    public Pessoa(String nome, double altura, double peso) {
        this.nome = nome;
        this.altura = altura;
        this.peso = peso;
        this.imc = calcularIMC(); // Calcula automaticamente
    }

    // Construtor para carregar do arquivo
    public Pessoa(String nome, double altura, double peso, double imc) {
        this.nome = nome;
        this.altura = altura;
        this.peso = peso;
        this.imc = imc;
    }

    // Método para calcular IMC
    private double calcularIMC() {
        if (altura > 0) {
            return peso / (altura * altura);
        }
        return 0;
    }

    // Getters
    public String getNome() { return nome; }
    public double getAltura() { return altura; }
    public double getPeso() { return peso; }
    public double getImc() { return imc; }

    // Método para obter classificação (usado no arquivo e tabela)
    public String getClassificacao() {
        if (imc < 18.5) return "Abaixo do peso";
        else if (imc < 25.0) return "Peso Normal";
        else if (imc < 30.0) return "Sobrepeso";
        else if (imc < 35.0) return "Obesidade I";
        else if (imc < 40.0) return "Obesidade II";
        else return "Obesidade III";
    }
}