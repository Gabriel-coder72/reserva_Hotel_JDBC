package JDBC_1pratica.Atividade6Hotel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Reserva {

    private static final String URL = "jdbc:mysql://localhost:3306/reserva_hotel";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== SISTEMA DE RESERVA DE HOTEL ===");

        System.out.print("Digite o nome do hóspede: ");
        String nome_hospede = teclado.nextLine();

        System.out.print("Digite o valor da diária: ");
        String preco_diaria = teclado.nextLine();

        System.out.print("Digite o número de dias de estadia: ");
        double dias_estadia = teclado.nextDouble();

        System.out.print("Digite o número do quarto: ");
        int numero_quarto = teclado.nextInt();

        Connection conn = null;
        Statement stmt = null;

        try {

            conn = DriverManager.getConnection(URL, USER, PASSWORD);

            stmt = conn.createStatement();

            String sql = "INSERT INTO reserva (nome_hospede, preco_diaria, dias_estadia, numero_quarto) VALUES ("
                    + "'" + nome_hospede + "', "
                    + "'" + preco_diaria + "', "
                    + dias_estadia + ", "
                    + numero_quarto + ")";


            int linhasAfetadas = stmt.executeUpdate(sql);

            if (linhasAfetadas > 0) {
                System.out.println("\n Sucesso! A reserva do hóspede '" + nome_hospede + "' foi registrada!");
            }

        } catch (SQLException e) {
            System.err.println("\n Erro no banco de dados: " + e.getMessage());
        } finally {

            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexões: " + e.getMessage());
            }
            teclado.close();
        }
    }
}