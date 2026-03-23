package HelloApplication;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import Pessoa.Pessoa;
import java.util.List;

public class HelloApplication extends Application {

    private TextField txtNome, txtAltura, txtPeso;
    private Label lblResultado;
    private TableView<Pessoa> tabela;
    private TableColumn<Pessoa, String> colNome, colClassificacao;
    private TableColumn<Pessoa, Double> colAltura, colPeso, colIMC;
    private List<Pessoa> listaPessoas = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        // Campos
        txtNome = new TextField();
        txtAltura = new TextField();
        txtPeso = new TextField();
        lblResultado = new Label("0.00");

        // Layout superior
        VBox form = new VBox(5,
                new Label("Nome"), txtNome,
                new Label("Altura"), txtAltura,
                new Label("Peso"), txtPeso
        );

        HBox top = new HBox(20, form, lblResultado);

        // Botões
        Button btnCalcular = new Button("Calcular");
        Button btnSalvar = new Button("Salvar");
        Button btnCarregar = new Button("Carregar");
        HBox buttons = new HBox(10, btnCalcular, btnSalvar, btnCarregar);

        // Tabela - 5 COLUNAS
        tabela = new TableView<>();
        colNome = new TableColumn<>("Nome");
        colAltura = new TableColumn<>("Altura");
        colPeso = new TableColumn<>("Peso");
        colClassificacao = new TableColumn<>("Classificação");
        colIMC = new TableColumn<>("IMC");

        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colAltura.setCellValueFactory(new PropertyValueFactory<>("altura"));
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        colClassificacao.setCellValueFactory(new PropertyValueFactory<>("classificacao"));
        colIMC.setCellValueFactory(new PropertyValueFactory<>("imc"));

        tabela.getColumns().addAll(colNome, colAltura, colPeso, colClassificacao, colIMC);
        tabela.setItems(FXCollections.observableArrayList(listaPessoas));

        // Layout principal
        VBox root = new VBox(15, top, buttons, tabela);
        root.setPadding(new Insets(20));

        // EVENTOS
        btnCalcular.setOnAction(e -> calcularIMC());
        btnSalvar.setOnAction(e -> salvar());
        btnCarregar.setOnAction(e -> carregar());

        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("🩺 IMC - 5 Colunas");
        stage.setScene(scene);
        stage.show();
    }

    private void calcularIMC() {
        try {
            String nome = txtNome.getText();
            double altura = Double.parseDouble(txtAltura.getText().replace(",", "."));
            double peso = Double.parseDouble(txtPeso.getText().replace(",", "."));

            Pessoa p = new Pessoa(nome, altura, peso);
            lblResultado.setText(String.format("%.2f", p.getImc()));

            listaPessoas.add(p);
            tabela.setItems(FXCollections.observableArrayList(listaPessoas));

        } catch (Exception ex) {
            lblResultado.setText("Erro!");
        }
    }

    private void salvar() {
        try {
            com.example.ronaldoaula05imc02.ArquivoUtil.salvarDados(listaPessoas);
            System.out.println("✅ Salvo com 5 colunas!");
        } catch (Exception e) {
            System.out.println("Erro salvar: " + e.getMessage());
        }
    }

    private void carregar() {
        try {
            listaPessoas.clear();
            listaPessoas.addAll(com.example.ronaldoaula05imc02.ArquivoUtil.carregarDados());
            tabela.setItems(FXCollections.observableArrayList(listaPessoas));
            System.out.println("✅ Carregado!");
        } catch (Exception e) {
            System.out.println("Erro carregar: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch();
    }
}