import java.time.LocalDateTime;
public class Mensagem{
	private int id;
	private int ticketId;
	private int usuarioId;
	private Tipo tipoUsuario;
	private String mensagem;
	private LocalDateTime dataEnvio;
	private String nomeUsuario;
	public Mensagem(){}
	public Mensagem(int ticketId, int usuarioId, String mensagem){
		this.ticketId = ticketId;
		this.usuarioId = usuarioId;
		this.mensagem = mensagem;
	}
	//getters e setters
	public int getId(){
		return id;
	}
	public void setId(int id){
		this.id = id;
	}
	public int getTicketId(){
		return ticketId;
	}
	public void setTicketId(int ticketId){
		this.ticketId = ticketId;
	}
	public int getUsuarioId(){
		return usuarioId;
	}
	public void setUsuarioId(int usuarioId){
		this.usuarioId = usuarioId;
	}
	public Tipo getTipoUsuario(){
		return tipoUsuario;
	}
	public void setTipoUsuario(Tipo tipoUsuario){
		this.tipoUsuario = tipoUsuario;
	}
	public String getMensagem(){
		return mensagem;
	}
	public void setMensagem(String mensagem){
		this.mensagem = mensagem;
	}
	public LocalDateTime getDataEnvio(){
		return dataEnvio;
	}
	public void setDataEnvio(LocalDateTime dataEnvio){
		this.dataEnvio = dataEnvio;
	}
	public String getNomeUsuario(){
		return nomeUsuario;
	}
	public void setNomeUsuario(String nomeUsuario){
		this.nomeUsuario = nomeUsuario;
	}
	@Override
	public String toString(){
		return "Mensagem{id="+id+", ticketId="+ticketId+", usuario="+usuarioId+"}";
	}
}