import java.time.LocalDate;
import java.util.ArrayList;
//import java.util.Calendar;
//
//--------------------------------------------------------------------CLASSE USUARIO
abstract class Usuario{
    //Atributos
    private int idUsuario;
    private String nome;
    private String email;
    private String senha;
    private int telefone;
    private boolean activo;
    //Construtores
    public Usuario(){}
    public Usuario(String nome, String email, String senha, int telefone, boolean activo){
        setIdUsuario(idUsuario);
        setNome(nome);        
        setEmail(email);        
        setSenha(senha);
        setTelefone(telefone);
        setActivo(activo);
    }
    //Metodos
    public boolean login(String email, String senha){
        if (email.equals(getEmail()) && senha.equals(getSenha()) && getActivo() == true) {
            return true;
        }
        return false;
    }
    public void logout(){
        System.out.println(getNome()+"Terminou Sessão!");
    }
    public boolean alterarSenha(String senha, String novaSenha){
        if (this.getSenha().equals(senha)) {
            this.setSenha(novaSenha);
            return true;
        }
        return false;
    }
    //Metodos (getters e setters)
    public int getIdUsuario(){
        return idUsuario;
    }
    public void setIdUsuario(int idUsuario){
        this.idUsuario = idUsuario;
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
    public int getTelefone(){
        return telefone;
    }
    public void setTelefone(int telefone){
        this.telefone = telefone;
    }
    public boolean getActivo(){
        return activo;
    }
    public void setActivo(boolean activo){
        this.activo = activo;
    }
}

//-----------------------------------------------------------------CLASSE CLIENTE
enum Departamento{
    ADMINISTRATIVO,
    FINANCEIRO,
    RECURSOS_HUMANOS,
    TECNOLOGIAS_DE_INFORMACAO,
    MARKETING,
    PRODUCAO,
    LOGISTICA,
    COMERCIAL,
    JURIDICO,
    COMPRAS,
    VENDAS
}
class Cliente extends Usuario{
    //Atributos
    private Departamento departamento;
    //Construtores
    public Cliente(){}
    public Cliente(String nome, String email, String senha, int telefone, boolean activo, Departamento departamento){
        super(nome, email, senha, telefone, activo);
        setDepartamento(departamento);
    }
    //Metodos (getters e setters)
    public Departamento getDepartamento(){
        return departamento;
    }
    public String getDepartamentoString(){
        return departamento.name();
    }
    public void setDepartamento(Departamento departamento){
        this.departamento = departamento;
    }
}

//----------------------------------------------------------------CLASSE TECNICO
enum Especialidade{
    DESENVOLVIMENTO_DE_SOFTWARE,
    REDES_E_INFRAESTRUTURA,
    SEGURANCA_DA_INFORMACAO,
    BASE_DE_DADOS,
    INTELIGENCIA_ARTIFICIAL,
    CIENCIA_DE_DADOS,
    COMPUTACAO_EM_NUVEM,
    ANALISE_DE_SISTEMAS,
    GESTAO_DE_TI,
    DEVS_OPS,
    UX_E_UI_DESIGN,
    SUPORTE_TECNICO
}
enum Nivel{
    JUNIOR,
    PLENO,
    SENIOR
}
class Tecnico extends Usuario{
    //Atributos
    private Especialidade especialidade;
    private Nivel nivel;
    private boolean disponivel;
    //Construtores
    public Tecnico(){}
    public Tecnico(String nome, String email, String senha, int telefone, boolean activo, Especialidade especialidade, Nivel nivel, boolean disponivel){
        super(nome, email, senha, telefone, activo);
        setEspecialidade(especialidade);
        setNivel(nivel);
        setDisponivel(disponivel);
    }
    //Metodos (getters e setters)
    public String getEspecialidadeString(){
        return especialidade.name();
    }
    public Especialidade getEspecialidade(){
        return especialidade;
    }
    public void setEspecialidade(Especialidade especialidade){
        this.especialidade = especialidade;
    }
    public void setNivel(Nivel nivel){
        this.nivel = nivel;
    }
    public Nivel getNivel(){
        return nivel;
    }
    public String getNivelString(){
        return nivel.name();
    }
    public boolean getDisponivel(){
        return disponivel;
    }
    public boolean isDisponivel(){
        return disponivel;
    }
    public void setDisponivel(boolean disponivel){
        this.disponivel = disponivel;
    }
}

//------------------------------------------------------------CLASSE TICKET
enum Prioridade{
    BAIXA,
    MEDIA,
    ALTA
}
enum Estado{
    ABERTO,
    EM_ANDAMENTO,
    FECHADO
}
class Ticket {
    //Atributos
    private int idTicket;
    private String titulo;
    private String descricao;
    private Estado estado;
    private Prioridade prioridade;
    private LocalDate dataDeCriacao;
    private LocalDate dataDeFechamento;
    private Cliente cliente;
    private Tecnico tecnico;
    ArrayList <Resposta> respostas;
    
    //Construtores
    public Ticket(){
        this.respostas = new ArrayList<>();
    }
    public Ticket(int idTicket, String titulo, String descricao, Estado estado, Prioridade prioridade, Cliente cliente){
        setIdTicket(idTicket);
        setTitulo(titulo);
        setDescricao(descricao);
        setEstado(estado);
        setPrioridade(prioridade);
        setDataDeCriacao();
        setCliente(cliente);
        this.respostas = new ArrayList<>();
    }
    //Metodos
    public void abrirTicket(){

    }
    public void fecharTicket(){
        this.estado = Estado.FECHADO;
        dataDeFechamento = LocalDate.now();
    }
    public void atribuirTecnico(Tecnico tecnico){
        this.tecnico = tecnico;
        this.estado = Estado.EM_ANDAMENTO;
    }
    public void adicionarResposta(Resposta resposta){
        respostas.add(resposta);
    }
    public ArrayList <Resposta> getRespostas(){
        return respostas;
    }

    //Metodos (getters e setters)
    public int getIdTicket(){
        return idTicket;
    }
    public void setIdTicket(int id){
        this.idTicket = id;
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
    public Prioridade getPrioridade(){
        return prioridade;
    }
    public String getPrioridadeString(){
        return prioridade.name();
    }
    public void setPrioridade(Prioridade prioridade){
        this.prioridade = prioridade;
    }
    public Estado getEstado(){
        return estado;
    }
    public String setEstadoString(){
        return estado.name();
    }
    public void setEstado(Estado estado){
        this.estado = estado;
    }
    public void setDataDeCriacao(){
        this.dataDeCriacao = LocalDate.now();
    }
    public LocalDate getDataDeCriacao(){
        return dataDeCriacao;
    }
    public void setDataDeFechamento(){
        this.dataDeFechamento = LocalDate.now();
    }
    public void setCliente(Cliente cliente){
        this.cliente = cliente;
    }
    public Usuario getCliente(){
        return cliente;
    }
    public void setTecnico(Tecnico tecnico){
        this.tecnico = tecnico;
    }
}

//----------------------------------------------------------------CLASSE HELPDESK
/*class HelpDesk {
    ArrayList <Ticket> tickets = new ArrayList<>();
    void actualizarListaTickets(){

    }
    void adicionarTicket(Ticket ticket){
        tickets.add(ticket);
    }
    void adicionarTicket(){

    }
}*/
class Resposta{
    private int idResposta;
    private String mensagem;
    private LocalDate dataResposta;
    private Usuario autor;
    //Construtor
    public Resposta(){}
    public Resposta(int idResposta, String mensagem, LocalDate dataResposta, Usuario autor){
        setIdResposta(idResposta);
        setMensagem(mensagem);
        setDataResposta(dataResposta);
        setAutor(autor);
    }
    //Metodos (getters e setters)
    public void setIdResposta(int idResposta){
        this.idResposta = idResposta;
    }
    public int getIdResposta(){
        return idResposta;
    }
    public void setMensagem(String mensagem){
        this.mensagem = mensagem;
    }
    public String getMensagem(){
        return mensagem;
    }
    public void setDataResposta(LocalDate dataResposta){
        this.dataResposta = dataResposta;
    }
    public LocalDate getDataResposta(){
        return dataResposta;
    }
    public void setAutor(Usuario autor){
        this.autor = autor;
    }
    public Usuario getAutor(){
        return autor;
    }
}
public class Main {
    public static void main (String[] a){
        //Ticket ticket = new Ticket();
        /*Cliente c1 = new Cliente("Da", "dan@gmail", "asas", 8415, true, Departamento.ADMINISTRATIVO);
        Cliente c2 = new Cliente("Fe", "fern@gmail", "asaas", 8799, true, Departamento.ADMINISTRATIVO);
        Tecnico tec1 = new Tecnico();
        Ticket t1 = new Ticket("Falha do processador", "Meu computador falhou", Prioridade.BAIXA, Estado.ABERTO, c1);

        c1.t.adicionarTickete(t1);
        c1.t.mostrarTickets();
        c2.t.adicionarTickete(t1);
        c2.t.mostrarTickets();*/

        //TESTES
        Cliente cliente1 = new Cliente("Danuiel", "daniel@gmail.com", "1234", 846415160, true, Departamento.MARKETING);
        Tecnico tecnico1 = new Tecnico("Carlos", "carlos@gmail.com", "4321", 879912204, true, Especialidade.DESENVOLVIMENTO_DE_SOFTWARE, Nivel.PLENO, true);
        Ticket ticket1 = new Ticket(1, "Internet nao funciona", "A internet caiu no escritorio", Estado.ABERTO, Prioridade.ALTA, cliente1);
        ticket1.atribuirTecnico(tecnico1);
        Resposta respostaCliente = new Resposta(1, "A net caiu desde manha", LocalDate.now(), cliente1);
        ticket1.adicionarResposta(respostaCliente);
        Resposta respostaTecnico = new Resposta(2, "Estamos analisando", LocalDate.now(), tecnico1);
        ticket1.adicionarResposta(respostaTecnico);
        ticket1.fecharTicket();
        System.out.println(ticket1.getTitulo());
        System.out.println(ticket1.getEstado());
        System.out.println(ticket1.getCliente().getNome());
        for(Resposta respostas : ticket1.getRespostas()){
            System.out.println(respostas.getAutor().getNome());
            System.out.println(respostas.getMensagem());
        }
    }
}
