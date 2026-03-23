package Controler;

import com.example.ronaldoaula05imc02.ArquivoUtil;
import Pessoa.Pessoa;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class HelloController {
    @FXML private TextField txtNome, txtAltura, txtPeso;
    @FXML private Label lblResultado;
    @FXML private TableView<Pessoa> tabela;
    @FXML private TableColumn<Pessoa, String> colNome;
    @FXML private TableColumn<Pessoa, Double> colAltura, colIMC;
    // NOVA COLUNA para Classificação
    @FXML private TableColumn<Pessoa, String> colPeso, colClassificacao;

    private ObservableList<Pessoa> listaPessoas = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Configurar todas as colunas
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colAltura.setCellValueFactory(new PropertyValueFactory<>("altura"));
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));           // NOVA
        colClassificacao.setCellValueFactory(new PropertyValueFactory<>("classificacao")); // NOVA
        colIMC.setCellValueFactory(new PropertyValueFactory<>("imc"));
        tabela.setItems(listaPessoas);
    }

    @FXML
    protected void onCalcularClick() {
        try {
            String nome = txtNome.getText().trim();
            double altura = Double.parseDouble(txtAltura.getText().replace(",", "."));
            double peso = Double.parseDouble(txtPeso.getText().replace(",", "."));

            // Usa o construtor que calcula IMC automaticamente
            Pessoa p = new Pessoa(nome, altura, peso);
            lblResultado.setText(String.format("IMC: %.2f - %s", p.getImc(), p.getClassificacao()));

            listaPessoas.add(p);

            // Limpar campos após adicionar
            limparCampos();

        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Insira valores numéricos válidos!").show();
        }
    }

    private void limparCampos() {
        txtNome.clear();
        txtAltura.clear();
        txtPeso.clear();
        lblResultado.setText("");
    }

    @FXML
    protected void onSalvarClick() {
        try {
            ArquivoUtil.salvarDados(listaPessoas);
            new Alert(Alert.AlertType.INFORMATION, "Dados salvos com sucesso!\n" +
                    "Colunas: Nome, Altura, Peso, Classificação, IMC").show();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Erro ao salvar: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    protected void onCarregarClick() {
        try {
            listaPessoas.setAll(ArquivoUtil.carregarDados());
            new Alert(Alert.AlertType.INFORMATION, "Dados carregados com sucesso!").show();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Erro ao carregar: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }
}