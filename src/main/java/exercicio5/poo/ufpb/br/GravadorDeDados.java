package exercicio5.poo.ufpb.br;


import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class GravadorDeDados {

    public static final String ARQUIVO_FUNCIONARIOS = "funcionarios.dat";


    @SuppressWarnings("unchecked")
    public static HashMap<String, Funcionario> recuperarFuncionarios() throws IOException {
        File arquivo = new File(ARQUIVO_FUNCIONARIOS);
        if (!arquivo.exists()) {
            return new HashMap<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (HashMap<String, Funcionario>) ois.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("Erro ao desserializar os funcionários: " + e.getMessage(), e);
        }
    }

    public static void salvarFuncionarios(Map<String, Funcionario> funcionarios) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_FUNCIONARIOS))) {
            oos.writeObject(new HashMap<>(funcionarios));
        }
    }
}

