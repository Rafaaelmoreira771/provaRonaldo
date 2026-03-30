package Cliente;

public class Cliente {

    private int id;
    private String nome;
    private String email;

    // Construtor principal
    public Cliente(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    // Getters
    public int getId()       { return id; }
    public String getNome()  { return nome; }
    public String getEmail() { return email; }

    // Método para salvar no CSV: id,nome,email
    public String toCsvLine() {
        return id + "," + nome + "," + email;
    }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nome='" + nome + "', email='" + email + "'}";
    }
}