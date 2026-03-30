package Controler;

import com.example.ronaldoaula05imc02.ClientesCsv;
import Cliente.Cliente;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class HelloController {

    // ── Campos do formulário ──────────────────────────────────
    @FXML private TextField txtId;
    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private Label lblResultado;

    // ── TableView ─────────────────────────────────────────────
    @FXML private TableView<Cliente> tabela;
    @FXML private TableColumn<Cliente, Integer> colId;
    @FXML private TableColumn<Cliente, String>  colNome;
    @FXML private TableColumn<Cliente, String>  colEmail;

    private ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        tabela.setItems(listaClientes);
    }

    // ── Botão: Salvar Cliente ─────────────────────────────────
    @FXML
    protected void onSalvarClick() {

        String idTexto    = txtId.getText().trim();
        String nomeTexto  = txtNome.getText().trim();
        String emailTexto = txtEmail.getText().trim();

        // Validação: campos vazios
        if (idTexto.isEmpty() || nomeTexto.isEmpty() || emailTexto.isEmpty()) {
            mostrarErro("Todos os campos são obrigatórios!");
            return;
        }

        // Validação: ID numérico
        int id;
        try {
            id = Integer.parseInt(idTexto);
        } catch (NumberFormatException e) {
            mostrarErro("ID deve ser um número inteiro!");
            return;
        }

        // Validação: ID duplicado
        boolean idDuplicado = listaClientes.stream().anyMatch(c -> c.getId() == id);
        if (idDuplicado) {
            mostrarErro("ID " + id + " já está cadastrado!");
            return;
        }

        // Criar e adicionar cliente
        Cliente cliente = new Cliente(id, nomeTexto, emailTexto);
        listaClientes.add(cliente);

        // Salvar direto no CSV
        try {
            ClientesCsv.salvarDados(listaClientes);
        } catch (Exception e) {
            mostrarErro("Erro ao salvar: " + e.getMessage());
            return;
        }

        // Feedback e limpeza
        lblResultado.setStyle("-fx-text-fill: green;");
        lblResultado.setText("Cliente salvo com sucesso!");
        limparCampos();
    }

    // ── Botão: Carregar CSV ───────────────────────────────────
    @FXML
    protected void onCarregarClick() {
        try {
            listaClientes.setAll(ClientesCsv.carregarDados());
            lblResultado.setStyle("-fx-text-fill: green;");
            lblResultado.setText("Dados carregados com sucesso!");
        } catch (Exception e) {
            mostrarErro("Erro ao carregar: " + e.getMessage());
        }
    }

    // ── Helpers ───────────────────────────────────────────────
    private void limparCampos() {
        txtId.clear();
        txtNome.clear();
        txtEmail.clear();
        txtId.requestFocus();
    }

    private void mostrarErro(String mensagem) {
        lblResultado.setStyle("-fx-text-fill: red;");
        lblResultado.setText("⚠ " + mensagem);
    }
}