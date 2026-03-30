package HelloApplication;

import com.example.ronaldoaula05imc02.ClientesCsv;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import Cliente.Cliente;

public class HelloApplication extends Application {

    private TextField txtId, txtNome, txtEmail;
    private Label lblResultado;
    private TableView<Cliente> tabela;
    private TableColumn<Cliente, Integer> colId;
    private TableColumn<Cliente, String>  colNome, colEmail;

    // ObservableList para a tabela atualizar automaticamente
    private ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {

        // ── Campos de entrada ──────────────────────────────────
        txtId    = new TextField();
        txtNome  = new TextField();
        txtEmail = new TextField();

        txtId.setPromptText("Ex: 1");
        txtNome.setPromptText("Ex: João Silva");
        txtEmail.setPromptText("Ex: joao@email.com");

        lblResultado = new Label("");

        VBox form = new VBox(5,
                new Label("ID:"),    txtId,
                new Label("Nome:"),  txtNome,
                new Label("Email:"), txtEmail,
                lblResultado
        );
        form.setPrefWidth(280);

        // ── Botões ─────────────────────────────────────────────
        Button btnSalvar    = new Button("Salvar Cliente");
        Button btnCarregar  = new Button("Carregar");
        HBox buttons = new HBox(10, btnSalvar, btnCarregar);

        // ── Tabela ─────────────────────────────────────────────
        tabela   = new TableView<>();
        colId    = new TableColumn<>("ID");
        colNome  = new TableColumn<>("Nome");
        colEmail = new TableColumn<>("Email");

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        colId.setPrefWidth(60);
        colNome.setPrefWidth(200);
        colEmail.setPrefWidth(240);

        tabela.getColumns().addAll(colId, colNome, colEmail);
        tabela.setItems(listaClientes);
        tabela.setPlaceholder(new Label("Nenhum cliente cadastrado."));

        // ── Layout principal ───────────────────────────────────
        VBox root = new VBox(15, form, buttons, tabela);
        root.setPadding(new Insets(20));

        // ── Eventos ────────────────────────────────────────────
        btnSalvar.setOnAction(e -> salvarCliente());
        btnCarregar.setOnAction(e -> carregar());

        Scene scene = new Scene(root, 560, 520);
        stage.setTitle("Cadastro de Clientes");
        stage.setScene(scene);
        stage.show();
    }

    // ── Salvar cliente ─────────────────────────────────────────
    private void salvarCliente() {
        String idTexto    = txtId.getText().trim();
        String nomeTexto  = txtNome.getText().trim();
        String emailTexto = txtEmail.getText().trim();

        // Validação: campos vazios
        if (idTexto.isEmpty() || nomeTexto.isEmpty() || emailTexto.isEmpty()) {
            mostrarMensagem("⚠ Todos os campos são obrigatórios!", Color.RED);
            return;
        }

        // Validação: ID numérico
        int id;
        try {
            id = Integer.parseInt(idTexto);
        } catch (NumberFormatException e) {
            mostrarMensagem("⚠ ID deve ser um número inteiro!", Color.RED);
            return;
        }

        // Validação: ID duplicado
        boolean duplicado = listaClientes.stream().anyMatch(c -> c.getId() == id);
        if (duplicado) {
            mostrarMensagem("⚠ ID " + id + " já existe!", Color.RED);
            return;
        }

        // Criar cliente e adicionar na lista/tabela
        Cliente cliente = new Cliente(id, nomeTexto, emailTexto);
        listaClientes.add(cliente);

        // Salvar no CSV
        try {
            ClientesCsv.salvarDados(listaClientes);
            mostrarMensagem("✔ Cliente salvo com sucesso!", Color.GREEN);
        } catch (Exception e) {
            mostrarMensagem("✗ Erro ao salvar: " + e.getMessage(), Color.RED);
            return;
        }

        // Limpar campos
        txtId.clear();
        txtNome.clear();
        txtEmail.clear();
        txtId.requestFocus();
    }

    // ── Carregar do CSV ────────────────────────────────────────
    private void carregar() {
        try {
            listaClientes.setAll(ClientesCsv.carregarDados());
            mostrarMensagem("✔ Dados carregados com sucesso!", Color.GREEN);
        } catch (Exception e) {
            mostrarMensagem("✗ Erro ao carregar: " + e.getMessage(), Color.RED);
        }
    }

    private void mostrarMensagem(String texto, Color cor) {
        lblResultado.setText(texto);
        lblResultado.setTextFill(cor);
    }

    public static void main(String[] args) {
        launch();
    }
}