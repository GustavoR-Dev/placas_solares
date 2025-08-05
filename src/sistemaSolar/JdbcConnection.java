package sistemaSolar;

import java.sql.*;

public class JdbcConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/resultado_mensal";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public void connectToJDBC() {
        String sql = "SELECT * FROM consumo_mes";

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String mes = rs.getString("mes");
                String tipo = rs.getString("tipo_consumo");
                double kw = rs.getDouble("kilowatts");

                System.out.println("\nMês: " + mes);
                System.out.println("Tipo de consumo: " + tipo);
                System.out.println("Energia consumida: " + kw + " kWh");
            }

        } catch (SQLException e) {
            System.out.println("Erro na conexão ou consulta ao banco:");
            e.printStackTrace();
        }
    }

    public void salvarNoBanco(String mes, String tipoConsumo, double kilowatts) {
        String sql = "INSERT INTO consumo_mes (mes, tipo_consumo, kilowatts) VALUES (?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, mes);
            stmt.setString(2, tipoConsumo);
            stmt.setDouble(3, kilowatts);

            stmt.executeUpdate();
            System.out.println("Dados inseridos com sucesso no banco!");

        } catch (SQLException e) {
            System.out.println("Erro ao salvar no banco:");
            e.printStackTrace();
        }
    }
}
