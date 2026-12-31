import java.time.LocalDateTime;
public class Ticket{
	private int id;
	private String codTicket;
	private String titulo;
	private String descricao;
	private Status status;
	private Prioridade prioridade;
	private Categoria categoria;
	private int clienteId;
	private Integer tecnicoId; //Integer suporta null
	private LocalDateTime dataCriacao;
	private LocalDateTime dataFechamento;
	private String nomeCliente;
	private String nomeTecnico;
	public Ticket(){}
	public Ticket(String titulo, String descricao, Status status, Prioridade prioridade, Categoria categoria, int clienteId){
		this.titulo = titulo;
		this.descricao = descricao;
		this.status = status.ABERTO;
		this.prioridade = prioridade;
		this.categoria = categoria;
		this.clienteId = clienteId;
	}
	
	//getters e setters
	public int getId(){
		return id;
	}
	public void setId(int id){
		this.id = id;
	}
	public String getCodTicket(){
		return codTicket;
	}
	public void setCodTicket(String codTicket){
		this.codTicket = codTicket;
	}
	public String getTitulo(){
		return titulo;
	}
	public void setTitulo(String titulo){
		this.titulo = titulo;
	}
	public String getDescricao(){
		return descricao;
	}
	public void setDescricao(String descricao){
		this.descricao = descricao;
	}
	public Status getStatus(){
		return status;
	}
	public void setStatus(Status status){
		this.status = status;
	}
	public Prioridade getPrioridade(){
		return prioridade;
	}
	public void setPrioridade(Prioridade prioridade){
		this.prioridade = prioridade;
	}
	public Categoria getCategoria(){
		return categoria;
	}
	public void setCategoria(Categoria categoria){
		this.categoria = categoria;
	}
	public int getClienteId(){
		return clienteId;
	}
	public void setClienteId(int clienteId){
		this.clienteId = clienteId;
	}
	public Integer getTecnicoId(){
		return tecnicoId;
	}
	public void setTecnicoId(Integer tecnicoId){
		this.tecnicoId = tecnicoId;
	}
	public LocalDateTime getDataCriacao(){
		return dataCriacao;
	}
	public void setDataCriacao(LocalDateTime dataCriacao){
		this.dataCriacao = dataCriacao;
	}
	public LocalDateTime getDatafechamento(){
		return dataFechamento;
	}
	public void setDataFechamento(LocalDateTime dataFechamento){
		this.dataFechamento = dataFechamento;
	}
	public String getNomeCliente(){
		return nomeCliente;
	}
	public void setNomeCliente(String nomeCliente){
		this.nomeCliente = nomeCliente;
	}
	public String getNomeTecnico(){
		return nomeTecnico;
	}
	public void setNomeTecnico(String nomeTecnico){
		this.nomeTecnico = nomeTecnico;
	}
	@Override
	public String toString(){
		return "Ticket{id="+id+", titulo="+titulo+", status="+status+"}";
	}
}