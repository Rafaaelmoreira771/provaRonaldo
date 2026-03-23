package com.example.ronaldoaula05imc02;

import Pessoa.Pessoa;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoUtil {
    private static final String FILE_NAME = "dados_pessoas.txt";

    public static void salvarDados(List<Pessoa> pessoas) throws IOException {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            for (Pessoa p : pessoas) {
                // Salva 5 colunas: Nome | Altura | Peso | Classificação | IMC
                writer.write(p.getNome() + "\t" +
                        p.getAltura() + "\t" +
                        p.getPeso() + "\t" +
                        p.getClassificacao() + "\t" +
                        p.getImc() + "\n");
            }
        }
    }

    public static List<Pessoa> carregarDados() throws IOException {
        List<Pessoa> pessoas = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return pessoas;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] d = linha.split("\t");
                if (d.length >= 5) { // Agora espera 5 colunas
                    pessoas.add(new Pessoa(
                            d[0].trim(),           // Nome
                            Double.parseDouble(d[1].trim()), // Altura
                            Double.parseDouble(d[2].trim()), // Peso
                            Double.parseDouble(d[4].trim())  // IMC (índice 4)
                    ));
                }
            }
        }
        return pessoas;
    }
}