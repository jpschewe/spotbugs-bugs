import java.sql.*;

public class PreparedStatementNonConstant {

  public static void method(final Connection connection,
                       final String tablename,
                       final int tournament) throws SQLException {
    try(PreparedStatement prep = connection.prepareStatement(String.format("SELET * FROM %s where tournament = ?", tablename))) {
      prep.setInt(1, tournament);
      try(ResultSet rs = prep.executeQuery()) {
        System.out.println(rs.getString(1));
      }
    }
  }

}
