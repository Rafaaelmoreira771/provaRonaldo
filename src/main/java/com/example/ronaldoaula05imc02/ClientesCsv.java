package com.example.ronaldoaula05imc02;

import Cliente.Cliente;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ClientesCsv {

    private static final String FILE_NAME = "clientes.csv";

    // Salva todos os clientes no CSV (sobrescreve)
    public static void salvarDados(List<Cliente> clientes) throws IOException {
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) { // append
            for (Cliente c : clientes) {
                // Formato: id,nome,email
                writer.write(c.getId() + "," + c.getNome() + "," + c.getEmail() + "\n");
            }
        }
    }

    // Carrega todos os clientes do CSV
    public static List<Cliente> carregarDados() throws IOException {
        List<Cliente> clientes = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) return clientes;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty()) continue;

                String[] d = linha.split(",", 3); // 3 colunas: id, nome, email
                if (d.length == 3) {
                    int id        = Integer.parseInt(d[0].trim());
                    String nome   = d[1].trim();
                    String email  = d[2].trim();
                    clientes.add(new Cliente(id, nome, email));
                }
            }
        }
        return clientes;
    }
}