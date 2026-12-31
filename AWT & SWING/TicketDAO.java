import java.sql.*;
import java.util.*;
public class TicketDAO{
	public boolean inserir(Ticket t){
		String sql = "INSERT INTO ticket(titulo, descricao, status, prioridade, categoria, cliente_id) "+
		"VALUES(?, ?, ?, ?, ?, ?)";
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, t.getTitulo());
			ps.setString(2, t.getDescricao());
			ps.setString(3, t.getStatus().name());
			ps.setString(4, t.getPrioridade().name());
			ps.setString(5, t.getCategoria().name());
			ps.setInt(6, t.getClienteId());
			return ps.executeUpdate() > 0;
		}catch(Exception e){
			e.getStackTrace();
			return false;
		}
	}
	public List<Ticket> listarTodos() throws SQLException {
        String sql = "SELECT t.*, " +
                     "c.nome AS nome_cliente, " +
                     "tec.nome AS nome_tecnico " +
                     "FROM ticket t " +
                     "JOIN usuario c ON c.id = t.cliente_id " +
                     "LEFT JOIN usuario tec ON tec.id = t.tecnico_id " +
                     "ORDER BY t.data_Criacao DESC";

        return executarLista(sql);
    }
	public int contarAbertos(){
		String sql = "SELECT COUNT(*) FROM ticket WHERE status = 'ABERTO';";
		int count = contar(sql);
		return count;
	}
	public int contarEmAndamento(){
		String sql = "SELECT COUNT(*) FROM ticket WHERE status = 'EM_ANDAMENTO';";
		int count = contar(sql);
		return count;
	}
	public int contarResolvidosPorTecnico(int idTecnico){
		String sql = "SELECT COUNT(*) FROM ticket WHERE status = 'RESOLVIDO' AND tecnico_id = ?;";
		int count = contar2(sql, idTecnico);
		return count;
	}
	public int contarPendentesPorTecnico(int idTecnico){
		String sql = "SELECT COUNT(*) FROM ticket WHERE status = 'EM_ANDAMENTO' AND tecnico_id = ?";
		int count = contar2(sql, idTecnico);
		return count;
	}
	private int contar2(String sql, int id){
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()){
				return rs.getInt(1);
			}
		}catch(Exception e){
			System.out.println("Erro: "+e.getStackTrace());
		}
		return 0;
	}
	private int contar(String sql){
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			if(rs.next()){
				return rs.getInt(1);
			}
		}catch(Exception e){
			System.out.println("Erro: "+e.getMessage());
		}
		return 0;
	}
	public boolean marcarComoResolvido(int idTicket, int idTecnico){
		String sql = "UPDATE ticket SET status = 'RESOLVIDO', data_fechamento = NOW() "+
		"WHERE id = ? AND tecnico_id = ? AND status = 'EM_ANDAMENTO';";
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, idTicket);
			ps.setInt(2, idTecnico);
			return ps.executeUpdate() > 0;
			// Conexao.fecharConexao(conn);
		}catch(Exception e){
			e.printStackTrace();
			return false;
		}
	}
	public List<Ticket> buscarRecentes(int idCliente, int limite){
		List<Ticket> lista = new ArrayList<>();
		String sql = "SELECT t.id, t.cod_ticket, t.titulo, t.status, t.prioridade, t.categoria, t.data_Criacao, "+
		"c.nome AS nome_cliente, "+
		"COALESCE(tc.nome, 'Não atribuído') AS nome_tecnico FROM ticket t "+
		"JOIN usuario c ON t.cliente_id = c.id "+
		"LEFT JOIN usuario tc ON t.tecnico_id = tc.id "+
		"WHERE t.cliente_id = ? ORDER BY t.data_Criacao DESC LIMIT ?";
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, idCliente);
			ps.setInt(2, limite);
			ResultSet rs = ps.executeQuery();
			while(rs.next()){
				lista.add(mapear(rs));
			}
		}catch(SQLException e){
			e.getStackTrace();
		}
		return lista;
	}
	public int contarPorStatus(Status status, int idCliente){
		String sql = "SELECT COUNT(*) FROM ticket WHERE status = ? AND cliente_id = ?";
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, status.name());
			ps.setInt(2, idCliente);
			ResultSet rs = ps.executeQuery();
			if(rs.next()){
				return rs.getInt(1);
			}
		}catch(Exception e){
			e.getStackTrace();
		}
		return 0;
	}
	public boolean marcarComoFechado(int idTicket, int idCliente){
		String sql = "UPDATE ticket SET status = 'FECHADO', data_fechamento = NOW() "+
		"WHERE id = ? AND cliente_id = ?;";
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, idTicket);
			ps.setInt(2, idCliente);
			return ps.executeUpdate() > 0;
		}catch(Exception e){
			e.printStackTrace();
			return false;
		}
	}
	public List<Ticket> buscarPorTecnico(int idTecnico){
		List<Ticket> lista = new ArrayList<>();
		String sql = "SELECT t.id, t.cod_ticket, t.titulo, t.status, t.prioridade, t.categoria, t.data_Criacao, "+
		"c.nome AS nome_cliente, COALESCE(tc.nome, 'Não atribuído') AS nome_tecnico "+
		"FROM ticket t JOIN usuario c ON t.cliente_id = c.id "+
		"LEFT JOIN usuario tc ON t.tecnico_id = tc.id "+
		"WHERE t.tecnico_id = ? ORDER BY t.data_Criacao DESC;";
		
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, idTecnico);
			ResultSet rs = ps.executeQuery();
			while(rs.next()){
				lista.add(mapear(rs));
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return lista;
	}
	public List<Ticket> buscarPorCliente(int idCliente){
		List<Ticket> lista = new ArrayList<>();
		String sql = "SELECT t.id, t.cod_ticket, t.titulo, t.status, t.prioridade, t.categoria, t.data_Criacao, c.nome AS nome_cliente, "+
		"COALESCE(tc.nome, 'Não atribuído') AS nome_tecnico FROM ticket t JOIN usuario c ON t.cliente_id = c.id "+
		"LEFT JOIN usuario tc ON t.tecnico_id = tc.id WHERE t.cliente_id = ? ORDER BY t.data_Criacao DESC";
		try{
			Connection con = Conexao.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, idCliente);
			ResultSet rs = ps.executeQuery();
			while(rs.next()){
				lista.add(mapear(rs));
			}
		}catch(SQLException e){
			e.getStackTrace();
		}
		return lista;
	}
	public boolean atribuirTecnico(int ticketId, int tecnicoId){
        String sql = "UPDATE ticket SET tecnico_id = ?, status='EM_ANDAMENTO' WHERE id=? AND status='ABERTO';";
		boolean sucesso = false;
        try {
			Connection conn = Conexao.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, tecnicoId);
            ps.setInt(2, ticketId);
            int linhasAf = ps.executeUpdate();
			if(linhasAf > 0){
				sucesso = true;
			}
        }catch(Exception e){
			e.getMessage(); e.printStackTrace();
			sucesso = false;
		}
		return sucesso;
    }
	public int contarTicketsPorCliente(int idCliente){
		String sql = "SELECT COUNT(*) FROM ticket WHERE cliente_id = ?;";
		try{
			Connection conn = Conexao.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, idCliente);
			ResultSet rs = ps.executeQuery();
			if(rs.next()){
				return rs.getInt(1);
			}
		}catch(SQLException e){
			e.printStackTrace();
		}
		return 0;
	}
	public String buscarCategoria(int idTicket){
		String sql = "SELECT categoria FROM ticket WHERE id = ?";
		String cat = "";
		try{
			Connection con = Conexao.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, idTicket);
			ResultSet rs = ps.executeQuery();
			while(rs.next()){
				cat = rs.getString(1);
			}
		}catch(SQLException e){
			e.getStackTrace();
		}
		return cat;
	}
	private List<Ticket> executarLista(String sql, Object... params){
        List<Ticket> lista = new ArrayList<>();

        try{
			Connection conn = Conexao.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }

            try{
				ResultSet rs = ps.executeQuery();
                while (rs.next()){
					lista.add(mapear(rs));
				}
            }catch(Exception e){
				e.getMessage();
			}
        }catch(Exception e){
			e.getMessage();
		}
        return lista;
    }
	private Ticket mapear(ResultSet rs) throws SQLException{
		Ticket t = new Ticket();
		t.setId(rs.getInt("id"));
		t.setCodTicket(rs.getString("cod_ticket"));
		t.setTitulo(rs.getString("titulo"));
		t.setStatus(Status.valueOf(rs.getString("status")));
		t.setPrioridade(Prioridade.valueOf(rs.getString("prioridade")));
		t.setCategoria(Categoria.valueOf(rs.getString("categoria")));
		t.setDataCriacao(rs.getTimestamp("data_Criacao").toLocalDateTime());
		t.setNomeCliente(rs.getString("nome_cliente"));
		t.setNomeTecnico(rs.getString("nome_tecnico"));
		return t;
	}
}