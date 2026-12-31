import java.util.*;
import java.sql.*;
public class MensagemDAO{
	public boolean inserir(Mensagem m) {
    String sql = "INSERT INTO mensagem (ticket_id, usuario_id, usuario_tipo, mensagem) VALUES (?, ?, ?, ?)";
		try{
			Connection con = Conexao.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, m.getTicketId());
			ps.setInt(2, m.getUsuarioId());
			ps.setString(3, m.getTipoUsuario().name());
			ps.setString(4, m.getMensagem());
			return ps.executeUpdate() > 0;
		}catch(SQLException e){
			e.printStackTrace(); 
			return false;
		}
	}
	public List<Mensagem> buscarPorTicket(int idTicket) {
		List<Mensagem> lista = new ArrayList<>();
		String sql = "SELECT * FROM mensagem WHERE ticket_id = ? ORDER BY data_envio ASC";
		try (
			Connection con = Conexao.getConnection();
			PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, idTicket);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Mensagem m = new Mensagem();
				m.setId(rs.getInt("id"));
				m.setTicketId(rs.getInt("ticket_id"));
				m.setUsuarioId(rs.getInt("usuario_id"));
				m.setTipoUsuario(Tipo.valueOf(rs.getString("usuario_tipo")));
				m.setMensagem(rs.getString("mensagem"));
				m.setDataEnvio(rs.getTimestamp("data_envio").toLocalDateTime());
				lista.add(m);
			}
		} catch (SQLException e){
			e.printStackTrace(); 
		}
		return lista;
	}
	private Mensagem mapear(ResultSet rs){
        Mensagem m = new Mensagem();
        try{
			m.setId(rs.getInt("id"));
			m.setTicketId(rs.getInt("ticket_id"));
			m.setUsuarioId(rs.getInt("usuario_id"));
			m.setMensagem(rs.getString("mensagem"));
			Timestamp envio = rs.getTimestamp("data_envio");
			if (envio != null){
				m.setDataEnvio(envio.toLocalDateTime());
			}			
		}catch(Exception e){
			e.getMessage();
		}
        return m;
    }
}