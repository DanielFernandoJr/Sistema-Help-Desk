import java.time.LocalDateTime;
public class Usuario{
	private int id;
	private String nome;
	private String email;
	private String senha;
	private Tipo tipo;
	private String telefone;
	private Departamento departamento;
	private boolean ativo;
	private LocalDateTime dataCriacao;
	
	public Usuario(){}
	public Usuario(String nome, String email, String senha, Tipo tipo, String telefone, Departamento departamento){
		this.nome = nome;
		this.email = email;
		this.senha = senha;
		this.tipo = tipo;
		this.telefone = telefone;
		this.departamento = departamento;
		this.ativo = true;
	}

	//getters e setters
	public int getId(){
		return id;
	}
	public void setId(int id){
		this.id = id;
	}
	public String getNome(){
		return nome;
	}
	public void setNome(String nome){
		this.nome = nome;
	}
	public String getEmail(){
		return email;
	}
	public void setEmail(String email){
		this.email = email;
	}
	public String getSenha(){
		return senha;
	}
	public void setSenha(String senha){
		this.senha = senha;
	}
	public Tipo getTipo(){
		return tipo;
	}
	public void setTipo(Tipo tipo){
		this.tipo = tipo;
	}
	public String getTelefone(){
		return telefone;
	}
	public void setTelefone(String telefone){
		this.telefone = telefone;
	}
	public Departamento getDepartamento(){
		return departamento;
	}
	public void setDepartamento(Departamento departamento){
		this.departamento = departamento;
	}
	public boolean isAtivo(){
		return ativo;
	}
	public void setAtivo(boolean ativo){
		this.ativo = ativo;
	}
	public LocalDateTime getDataCriacao(){
		return dataCriacao;
	}
	public void setDataCriacao(LocalDateTime dataCriacao){
		this.dataCriacao = dataCriacao;
	}
	@Override
	public String toString(){
		return "Usuario{id="+id+", nome="+nome+", tipo="+tipo+"}";
	}
}