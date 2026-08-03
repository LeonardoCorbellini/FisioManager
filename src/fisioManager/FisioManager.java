package fisioManager;

public class FisioManager {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new fisioManager.telas.TelaLogin().setVisible(true);
        });
        // Teste de conexão
        java.sql.Connection conn = Conexao.conectar();
        if (conn != null) {
            System.out.println("Banco conectado com sucesso!");
        } else {
            System.out.println("Falha na conexão!");
        }
    }
}

