import java.sql.*;
import java.time.*;
import java.util.*;
public class UsuarioDAO{
	public Usuario autenticar(String email, String senha){
		Usuario usuario = buscaPorEmail(email);
		if(usuario == null){
			return null;
		}
		if(!usuario.getSenha().equals(senha)){
			return null;
		}
		return usuario;
	}
	public boolean inserir(Usuario u){
		String sql = "INSERT INTO usuario(nome, email, senha, tipo, telefone, departamento) VALUES(?, ?, ?, ?, ?, ?);";
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, u.getNome());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getSenha());
			ps.setString(4, u.getTipo().name());
			ps.setString(5, u.getTelefone());
			ps.setString(6, u.getDepartamento().name());
			ps.executeUpdate();
			try{
				ResultSet rs = ps.getGeneratedKeys();
				if(rs.next()){
					u.setId(rs.getInt(1));
				}
			}catch(Exception e){
				System.out.println("Erro ao inserir Usuario!\n"+e.getMessage());
			}
			return true;
		}catch(Exception e){
			System.out.println("Erro: "+e.getMessage());
			return false;
		}
	}
	public String buscarEmailPorNome(String nome) {
    String sql = "SELECT email FROM usuario WHERE nome = ? LIMIT 1";
		try{
			Connection con = Conexao.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, nome);
			ResultSet rs = ps.executeQuery();
			if(rs.next()){
				return rs.getString("email");
			}
		}catch(SQLException e){
			e.printStackTrace(); 
		}
		return "";
	}
	public List<Usuario> listarClientes(){
		return listarPorTipo(Tipo.CLIENTE);
	}
	private List<Usuario> listarPorTipo(Tipo tipo){
		String sql = "SELECT * FROM usuario WHERE tipo = ? ORDER BY nome";	//apresentar ate os inativos
		List<Usuario> lista = new ArrayList<>();
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, tipo.name());
			try{
				ResultSet rs = ps.executeQuery();
				while(rs.next()){
					lista.add(mapear(rs));
				}
			}catch(Exception e){
				System.out.println("Erro: "+e.getStackTrace());
			}
		}catch(Exception e){
			e.getMessage();
		}
		return lista;
	}
	public boolean atualizarPerfil(int id, String novoNome, String novoTelefone){
		String sql = "UPDATE usuario SET nome = ?, telefone = ? WHERE id = ?";
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, novoNome);
			ps.setString(2, novoTelefone);
			ps.setInt(3, id);
			return ps.executeUpdate() > 0;
		}catch(Exception e){
			e.getStackTrace();
			return false;
		}
	}
	public boolean atualizarSenha(int id, String novaSenha){
		String sql = "UPDATE usuario SET senha = ? WHERE id = ?";
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, novaSenha);
			ps.setInt(2, id);
			return ps.executeUpdate() > 0;
		}catch(Exception e){
			e.getStackTrace();
			return false;
		}
	}
	public Usuario buscaPorEmail(String email){
		String sql = "SELECT * FROM usuario WHERE email = ? AND ativo = TRUE";
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, email);
			try{
				ResultSet rs = ps.executeQuery();
				if(rs.next()){
					return mapear(rs);
				}
			}catch(Exception e){
				System.out.println("Erro: "+e.getMessage());
			}
		}catch(Exception e){
			System.out.println("Erro");
		}
		return null;
	}
	private Usuario mapear(ResultSet rs){
		Usuario u = new Usuario();
		try{
			u.setId(rs.getInt("id"));
			u.setNome(rs.getString("nome"));
			u.setEmail(rs.getString("email"));
			u.setSenha(rs.getString("senha"));
			u.setTipo(Tipo.valueOf(rs.getString("tipo")));
			u.setTelefone(rs.getString("telefone"));
			u.setDepartamento(Departamento.valueOf(rs.getString("departamento")));
			u.setAtivo(rs.getBoolean("ativo"));
			u.setDataCriacao(rs.getTimestamp("data_Criacao").toLocalDateTime());
			
		}catch(Exception e){
			System.out.println("Erro aqui: "+e.getMessage()+"\n");
			e.getStackTrace();
		}
		return u;
	}
}