import java.sql.*;
public class Conexao{
	private final static String URL = "jdbc:mysql://localhost/helpdesk";
	private final static String USUARIO = "helpdesk_app";
	private final static String SENHA = "senha_app";
	public Conexao(){}
	public static Connection getConnection(){
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection(URL, USUARIO, SENHA);
		}catch(Exception e){
			e.getStackTrace();
			throw new RuntimeException("Erro ao conectar a base de dados", e);
		}
	}
	public static void fecharConexao(Connection conn){
		if(conn != null){
			try{
				conn.close();
			}catch(Exception e){
				System.out.println("Erro ao fechar conexao com a Base de Dados");
			}
		}
	}
}