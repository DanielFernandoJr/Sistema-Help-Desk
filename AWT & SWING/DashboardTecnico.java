import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.imageio.*;
import java.io.*;
import java.awt.image.*;
import javax.swing.table.*;
import java.sql.*;
import java.util.List;

class PainelAvatar extends JPanel{
	Color cor;
	int tempo1 = 1000;	//primreira vez 1s
	int tempo2 = 1*60*1000;	//executa de 1 em 1min
	private BufferedImage imagem;
	public PainelAvatar(){
		setBackground(new Color(11, 22, 41));
		setLayout(null);
		setPreferredSize(new Dimension(37, 37));
		setMinimumSize(new Dimension(37, 37));
		setMaximumSize(new Dimension(37, 37));
		avatar.start();
		try{
			imagem = ImageIO.read(new File("avatar.png"));
		}catch(IOException e){
			System.out.println("ERRO ao carregar imagem: "+e.getMessage());
		}
	}
	Timer avatar = new Timer(tempo1, new ActionListener(){
		boolean primeiraVez = true;
		@Override
		public void actionPerformed(ActionEvent e){
			if(testarConectividade()){
				cor = Color.green;
			}else{
				cor = Color.red;
			}
			repaint();
			revalidate();
			if(primeiraVez){
				avatar.setDelay(tempo2);
				primeiraVez = false;
			}
		}
	});
	@Override
	protected void paintComponent(Graphics g){
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setColor(Color.white);
		g2.fillOval(1, 2, 33, 33);
		g.drawImage(imagem, 1, -1, 33, 33, null);
		g2.setColor(cor);
		g2.setStroke(new BasicStroke(2f));
		g2.drawOval(0, 0, 34, 34);
	}
	private boolean testarConectividade(){
		boolean isConnected = false;
		Connection conn = Conexao.getConnection();
		if(conn != null){
			isConnected = true;
		}
		return isConnected;
	}
}
class PainelCabecalho extends JPanel{	//altura fixa de 80; a largura acompanha a janela
	JLabel lblSaudacao1, lblSaudacao2;
	String nome;
	public PainelCabecalho(Usuario usuarioLogado){
		nome = usuarioLogado.getNome();
		setLayout(new BorderLayout());
		setBackground(new Color(11, 22, 41));
		setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(26, 58, 110)));
		setPreferredSize(new Dimension(800, 80));
		//lado esquerdo: saudação
		JPanel painelTextos = new JPanel();
		painelTextos.setLayout(new BoxLayout(painelTextos, BoxLayout.Y_AXIS));
		painelTextos.setOpaque(false);
		painelTextos.setBorder(BorderFactory.createEmptyBorder(25, 20, 0, 0));
		lblSaudacao1 = new JLabel("Bem Vindo, "+nome);
		lblSaudacao1.setFont(new Font("Lucida Console", Font.BOLD, 25));
		lblSaudacao1.setForeground(new Color(227, 242, 253));
		lblSaudacao1.setAlignmentX(Component.LEFT_ALIGNMENT);
		painelTextos.add(lblSaudacao1);
		lblSaudacao2 = new JLabel("Aqui está o seu resumo.");
		lblSaudacao2.setFont(new Font("Lucida Console", Font.PLAIN, 12));
		lblSaudacao2.setForeground(new Color(227, 242, 253));
		lblSaudacao2.setAlignmentX(Component.LEFT_ALIGNMENT);
		painelTextos.add(lblSaudacao2);
		add(painelTextos, BorderLayout.WEST);
		//lado direito: perfil + avatar (sempre colado ao canto direito)
		JPanel painelUsuario = new JPanel();
		painelUsuario.setLayout(new BoxLayout(painelUsuario, BoxLayout.X_AXIS));
		painelUsuario.setOpaque(false);
		painelUsuario.setBorder(BorderFactory.createEmptyBorder(25, 0, 0, 23));
		JLabel lblAvatar = new JLabel("Técnico");
		lblAvatar.setFont(new Font("Lucida Console", Font.PLAIN, 15));
		lblAvatar.setForeground(new Color(227, 242, 253));
		painelUsuario.add(lblAvatar);
		painelUsuario.add(Box.createHorizontalStrut(8));
		painelUsuario.add(new PainelAvatar());
		JPanel apoioUsuario = new JPanel(new BorderLayout());
		apoioUsuario.setOpaque(false);
		apoioUsuario.add(painelUsuario, BorderLayout.NORTH);
		add(apoioUsuario, BorderLayout.EAST);
	}
}
class PainelLogo extends JPanel{
	private BufferedImage imagem;
	public PainelLogo(){
		try{
			imagem = ImageIO.read(new File("imagem.png"));
		}catch(IOException e){
			System.out.println("ERRO ao carregar imagem: "+e.getMessage());
		}
	}
	@Override
	protected void paintComponent(Graphics g){
		super.paintComponent(g);
		g.drawImage(imagem, 10, 15, 175, 50, null);
	}
}
class PainelBarraLateral extends JPanel implements ActionListener{
	JButton btnDashboard, btnTicket, btnMeuTicket, btnCliente, btnConfiguracoes, btnSair;
	PainelCentral painelCentral;
	public PainelBarraLateral(PainelCentral painelCentral){
		this.painelCentral = painelCentral;
		setLayout(new BorderLayout());
		setBackground(new Color(11, 22, 41));
		setPreferredSize(new Dimension(200, 600));
		Color corLinha = new Color(26, 58, 110);
		//topo: logotipo + título (tamanho fixo)
		JPanel blocoLogo = new JPanel();
		blocoLogo.setLayout(null);
		blocoLogo.setBackground(new Color(11, 22, 41));
		blocoLogo.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, corLinha));
		blocoLogo.setPreferredSize(new Dimension(200, 120));
		PainelLogo painelLogotipo = new PainelLogo();
		blocoLogo.add(painelLogotipo);
		painelLogotipo.setBackground(new Color(11, 22, 41));
		painelLogotipo.setBounds(5, 5, 190, 70);
		JLabel lblTecnico = new JLabel("Painel do Técnico");
		blocoLogo.add(lblTecnico);
		lblTecnico.setFont(new Font("SansSerif", Font.BOLD, 15));
		lblTecnico.setForeground(new Color(227, 242, 253));
		lblTecnico.setBounds(20, 65, 150, 30);
		Color corBotaoNormal = new Color(11, 22, 41);
		Color corBotaoClicado = new Color(21, 101, 192, 40);
		//menu de navegação: botões de 200x40 empilhados
		JPanel navegacao = new JPanel(new GridLayout(0, 1));
		navegacao.setOpaque(false);
		btnDashboard = new JButton("🏠   Dashboard");
		navegacao.add(btnDashboard);
		btnDashboard.setPreferredSize(new Dimension(200, 40));
		editarBotoes(btnDashboard, true);
		btnDashboard.addActionListener(this);
		btnTicket = new JButton("🎫   Tickets");
		navegacao.add(btnTicket);
		btnTicket.setPreferredSize(new Dimension(200, 40));
		editarBotoes(btnTicket, false);
		btnTicket.addActionListener(this);
		btnMeuTicket = new JButton("🛠   Meus Tickets");
		navegacao.add(btnMeuTicket);
		btnMeuTicket.setPreferredSize(new Dimension(200, 40));
		editarBotoes(btnMeuTicket, false);
		btnMeuTicket.addActionListener(this);
		btnCliente = new JButton("👥   Clientes");
		navegacao.add(btnCliente);
		btnCliente.setPreferredSize(new Dimension(200, 40));
		editarBotoes(btnCliente, false);
		btnCliente.addActionListener(this);
		JPanel topo = new JPanel(new BorderLayout());
		topo.setOpaque(false);
		topo.add(blocoLogo, BorderLayout.NORTH);
		topo.add(navegacao, BorderLayout.CENTER);
		add(topo, BorderLayout.NORTH);
		//meio: espaço elástico (cresce com a janela)
		JPanel meio = new JPanel();
		meio.setBackground(new Color(11, 22, 41));
		meio.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, corLinha));
		add(meio, BorderLayout.CENTER);
		//rodapé: Configurações e Sair sempre no fundo da barra
		JPanel rodape = new JPanel(new GridLayout(0, 1));
		rodape.setOpaque(false);
		btnConfiguracoes = new JButton("⚙   Configurações");
		rodape.add(btnConfiguracoes);
		btnConfiguracoes.setPreferredSize(new Dimension(200, 40));
		editarBotoes(btnConfiguracoes, false);
		btnConfiguracoes.addActionListener(this);
		btnSair = new JButton("🚪   Sair");
		rodape.add(btnSair);
		btnSair.setPreferredSize(new Dimension(200, 40));
		btnSair.setBackground(new Color(183, 28, 28));
		btnSair.setForeground(Color.white);
		btnSair.setFocusPainted(false);
		btnSair.setOpaque(true);
		btnSair.setHorizontalAlignment(SwingConstants.LEFT);
		btnSair.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 5));
		btnSair.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				int resposta = JOptionPane.showConfirmDialog(null, "Deseja terminar a Sessão?", "Log Out", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
				if(resposta == JOptionPane.YES_OPTION){
					Window janela = SwingUtilities.getWindowAncestor(PainelBarraLateral.this);
					janela.dispose();
					new Login();
				}
			}
		});
		add(rodape, BorderLayout.SOUTH);
	}
	private void editarBotoes(JButton botao, boolean clicado){
		if(clicado){
			botao.setHorizontalAlignment(SwingConstants.LEFT);
			botao.setOpaque(true);
			botao.setBackground(new Color(26, 58, 110));
			botao.setForeground(new Color(227, 242, 253));
			botao.setBorder(null);
			botao.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 5, 0, 0, new Color(21, 101, 192)),
				BorderFactory.createEmptyBorder(5, 15, 5, 5)
			));
			botao.setFocusPainted(false);
		}else{
			botao.setHorizontalAlignment(SwingConstants.LEFT);
			botao.setOpaque(true);
			botao.setBackground(new Color(11, 22, 41));
			botao.setForeground(new Color(74, 111, 165));
			botao.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(26, 58, 110)),
				BorderFactory.createEmptyBorder(5, 15, 5, 5)
			));
			botao.setFocusPainted(false);
		}
	}
	public void switchBotoes(JButton botao){
		editarBotoes(btnDashboard, false);
		editarBotoes(btnTicket, false);
		editarBotoes(btnMeuTicket, false);
		editarBotoes(btnCliente, false);
		editarBotoes(btnConfiguracoes, false);
		editarBotoes(botao, true);
	}
	@Override
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == btnDashboard){
			painelCentral.layout.show(painelCentral, "dashboard");
			switchBotoes(btnDashboard);
		}else if(e.getSource() == btnTicket){
			painelCentral.layout.show(painelCentral, "tickets");
			switchBotoes(btnTicket);
		}else if(e.getSource() == btnMeuTicket){
			painelCentral.layout.show(painelCentral, "meusTickets");
			switchBotoes(btnMeuTicket);
		}else if(e.getSource() == btnCliente){
			painelCentral.layout.show(painelCentral, "clientes");
			switchBotoes(btnCliente);
		}else if(e.getSource() == btnConfiguracoes){
			painelCentral.layout.show(painelCentral, "configuracoes");
			switchBotoes(btnConfiguracoes);
		}
	}
}
class PainelCentral extends JPanel{
	CardLayout layout;
	public PainelCentral(){
		layout = new CardLayout();
		setLayout(layout);
		setBackground(Color.black);
	}
}
class PainelGrafico1 extends JPanel{
	private JPanel lista;
	public PainelGrafico1(int idTecnico){
		setBackground(new Color(11, 22, 41));
		setBorder(BorderFactory.createLineBorder(new Color(26, 58, 110)));
		setLayout(new BorderLayout());
		JLabel lblTitulo = new JLabel("Meus Tickets");
		add(lblTitulo, BorderLayout.NORTH);
		lblTitulo.setForeground(new Color(74, 111, 165));
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblTitulo.setBounds(0, 0, 780, 30);
		lblTitulo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(26, 58, 110)),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
		lista = new JPanel(new GridLayout(0, 1, 0, 1));
		lista.setBackground(new Color(11, 22, 41));
		//linhas com altura fixa, alinhadas ao topo; se houver muitas, aparece rolagem
		JPanel apoioLista = new JPanel(new BorderLayout());
		apoioLista.setBackground(new Color(11, 22, 41));
		apoioLista.add(lista, BorderLayout.NORTH);
		JScrollPane scrollLista = new JScrollPane(apoioLista, ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		scrollLista.setBorder(null);
		scrollLista.getViewport().setBackground(new Color(11, 22, 41));
		scrollLista.getVerticalScrollBar().setBackground(new Color(13, 17, 27));
		scrollLista.getVerticalScrollBar().setUnitIncrement(16);
		add(scrollLista, BorderLayout.CENTER);
		carregarTickets(idTecnico);	
	}
	public void carregarTickets(int idTecnico){
		lista.removeAll();
		TicketDAO dao = new TicketDAO();
		List<Ticket> tickets = dao.buscarPorTecnico(idTecnico);
		for(Ticket t : tickets){
			Color cor = switch (t.getPrioridade()){
				case Prioridade.ALTA -> new Color(230, 100, 80);
				case Prioridade.MEDIA -> new Color(220, 170, 50);
				case Prioridade.BAIXA -> new Color(80, 200, 100);
			};
			lista.add(criarItem(t.getTitulo()+" - "+t.getNomeCliente(), cor, t.getStatus()));
		}
		lista.revalidate();
		lista.repaint();
	}
	private JPanel criarItem(String titulo, Color cor, Status status){
		JPanel item = new JPanel(new BorderLayout(8, 0));
        item.setBackground(new Color(13, 31, 60));
        item.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(7, 18, 35)),
            BorderFactory.createEmptyBorder(9, 0, 9, 12)
        ));
        JLabel barra = new JLabel(" ");
        barra.setOpaque(true);
        barra.setBackground(cor);
        barra.setPreferredSize(new Dimension(4, 36));
        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);
        info.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
        JLabel tit = new JLabel(titulo);
        tit.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tit.setForeground(new Color(197, 216, 240));
        info.add(tit);
        item.add(barra, BorderLayout.WEST);
        item.add(info,  BorderLayout.CENTER);
		item.setPreferredSize(new Dimension(0, 62));
		if(status == Status.RESOLVIDO){
			JLabel lblResolvido = new JLabel("✔ Resolvido");
			lblResolvido.setForeground(Color.green);
			lblResolvido.setFont(new Font("SansSerif", Font.BOLD, 12));
			item.add(lblResolvido, BorderLayout.EAST);
		}
        return item;
	}
	@Override
	protected void paintComponent(Graphics g){
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
	}
}
//MENUS
class DashboardHome extends JPanel{	//800*520
	JPanel pnCard1, pnCard2, pnCard3, pnCard4;
	PainelGrafico1 pnGrafico1;
	JLabel lblNumCard1, lblNumCard2, lblNumCard3, lblNumCard4; 
	private int idTecnico;
	public DashboardHome(Usuario usuario){
		this.idTecnico = usuario.getId();
		setBackground(new Color(11, 22, 41));
		//4 cartões com a mesma largura (75 de altura) + painel de tickets que ocupa o resto
		setLayout(new BorderLayout(0, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		JPanel cartoes = new JPanel(new GridLayout(1, 4, 10, 0));
		cartoes.setOpaque(false);
		cartoes.setPreferredSize(new Dimension(0, 75));
		add(cartoes, BorderLayout.NORTH);
		pnCard1 = new JPanel();
		cartoes.add(pnCard1);
		lblNumCard1 = formatarCard(pnCard1, "Tickets Abertos", Color.blue);
		pnCard2 = new JPanel();
		cartoes.add(pnCard2);
		lblNumCard2 = formatarCard(pnCard2, "Tickets Em Andamento", Color.orange);
		pnCard3 = new JPanel();
		cartoes.add(pnCard3);
		lblNumCard3 = formatarCard(pnCard3, "Tickets Resolvidos", Color.green);
		pnCard4 = new JPanel();
		cartoes.add(pnCard4);
		lblNumCard4 = formatarCard(pnCard4, "Tickets Pendentes", Color.red);
		pnGrafico1 = new PainelGrafico1(usuario.getId());
		add(pnGrafico1, BorderLayout.CENTER);
	}
	private JLabel formatarCard(JPanel pnCard, String nome, Color cor){
		pnCard.setLayout(null);
		pnCard.setBackground(new Color(11, 22, 41));
		pnCard.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(26, 58, 110)),
			BorderFactory.createEmptyBorder(10, 10, 10, 10)
		));
		JLabel label1 = new JLabel("...");
		pnCard.add(label1);
		label1.setForeground(cor);
		label1.setFont(new Font("Arial", Font.BOLD, 40));
		label1.setBounds(10, 10, 100, 40);
		JLabel label2 = new JLabel(nome);
		pnCard.add(label2);
		label2.setForeground(new Color(227, 242, 253));
		label2.setBounds(10, 40, 150, 30);
		return label1;
	}
	public void carregarContadores(){
		TicketDAO dao = new TicketDAO();
		SwingUtilities.invokeLater(() -> {
			lblNumCard1.setText(String.valueOf(dao.contarAbertos()));
			lblNumCard2.setText(String.valueOf(dao.contarEmAndamento()));
			lblNumCard3.setText(String.valueOf(dao.contarResolvidosPorTecnico(idTecnico)));
			lblNumCard4.setText(String.valueOf(dao.contarPendentesPorTecnico(idTecnico)));
			pnGrafico1.carregarTickets(idTecnico);
		});
	}
}
class Tickets extends JPanel{
	JTable tabelaTicket;
	DefaultTableModel modeloTabela;
	JTextField txtBusca;
	TableRowSorter<DefaultTableModel> sorter;
	Usuario usuarioLogado;
	public Tickets(Usuario usuarioLogado){
		this.usuarioLogado = usuarioLogado;
		setBackground(new Color(11, 22, 41));
		setLayout(new BorderLayout());
		//topo (120 de altura): título + busca; a tabela ocupa o resto da tela
		JPanel topo = new JPanel(new BorderLayout());
		topo.setOpaque(false);
		JPanel linhaTitulo = new JPanel(new BorderLayout());
		linhaTitulo.setOpaque(false);
		linhaTitulo.setBorder(BorderFactory.createEmptyBorder(20, 20, 0, 20));
		JPanel linhaBusca = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
		linhaBusca.setOpaque(false);
		linhaBusca.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
		topo.add(linhaTitulo, BorderLayout.NORTH);
		topo.add(linhaBusca, BorderLayout.CENTER);
		add(topo, BorderLayout.NORTH);
		JPanel areaTabela = new JPanel(new BorderLayout());
		areaTabela.setOpaque(false);
		areaTabela.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
		add(areaTabela, BorderLayout.CENTER);
		JLabel lblTitulo = new JLabel("🎫 Tickets");
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		lblTitulo.setForeground(new Color(227, 242, 253));
		lblTitulo.setPreferredSize(new Dimension(200, 30));
		linhaTitulo.add(lblTitulo, BorderLayout.WEST);
		JLabel lblBusca = new JLabel("Buscar ticket:");
		lblBusca.setFont(new Font("SansSerif", Font.PLAIN, 12));
		lblBusca.setForeground(new Color(100, 130, 170));
		lblBusca.setPreferredSize(new Dimension(90, 30));
		lblBusca.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
		linhaBusca.add(lblBusca);
		txtBusca = new JTextField("Buscar ticket...", 18);
		txtBusca.setColumns(0);	//com colunas definidas o JTextField ignora a largura pedida
		txtBusca.setPreferredSize(new Dimension(500, 40));
		linhaBusca.add(txtBusca);
		txtBusca.setForeground(new Color(100, 130, 170));
		txtBusca.setBackground(new Color(24, 32, 50));
		txtBusca.setCaretColor(new Color(220, 230, 245));
		txtBusca.setFont(new Font("SansSerif", Font.PLAIN, 12));
		txtBusca.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(30, 45, 75), 1, true),
			BorderFactory.createEmptyBorder(6, 12, 6, 12)
		));
		txtBusca.addFocusListener(new FocusAdapter(){
			@Override
			public void focusGained(FocusEvent e){
				if(txtBusca.getText().equals("Buscar ticket...")){
					txtBusca.setText("");
				}
			};
			public void focusLost(FocusEvent e){
				if(txtBusca.getText().equals("")){
					txtBusca.setText("Buscar ticket...");
				}
			};
		});
		txtBusca.addKeyListener(new KeyAdapter(){
			@Override
			public void keyReleased(KeyEvent e){
				buscarTabela(txtBusca.getText());
			}
		});
		//TABELINHA
		String[] colunas = {"ID", "Titulo", "Cliente", "Prioridade", "Estado", "Técnico", "Data de Abertura", "Ações"};
		Object[][] dados = {
			{"001", "Impressora nao funciona", "Daniel Fernando", "Média", "Aberto", "Não atribuído", "21/05/2026", ""}
		};
		modeloTabela = new DefaultTableModel(dados, colunas){
			public boolean isCellEditable(int r, int c){
				return false;
			}
		};
		sorter = new TableRowSorter<>(modeloTabela);
		tabelaTicket = new JTable(modeloTabela);
		tabelaTicket.setRowSorter(sorter);
		JScrollPane pnTabela = new JScrollPane(tabelaTicket);
		pnTabela.setBorder(BorderFactory.createLineBorder(new Color(30, 45, 75)));
		pnTabela.getViewport().setBackground(new Color(16, 22, 35));
		pnTabela.getVerticalScrollBar().setBackground(new Color(13, 17, 27));
		areaTabela.add(pnTabela, BorderLayout.CENTER);
		tabelaTicket.setBackground(new Color(16, 22, 35));
		tabelaTicket.setForeground(new Color(220, 240, 245));
		tabelaTicket.setFont(new Font("SansSerif", Font.PLAIN, 12));
		tabelaTicket.setRowHeight(42);
		tabelaTicket.setShowGrid(false);
		tabelaTicket.setIntercellSpacing(new Dimension(0, 1));
		tabelaTicket.setSelectionBackground(new Color(21, 101, 192, 80));
		tabelaTicket.setSelectionForeground(new Color(220, 240, 245));
		tabelaTicket.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(
                    JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                JLabel l = new JLabel(v.toString(), SwingConstants.CENTER);
                l.setFont(new Font("SansSerif", Font.BOLD, 11));
                l.setOpaque(true);
                l.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
                switch (v.toString()) {
                    case "Alta":   
						l.setForeground(new Color(230, 100, 80)); 
						break;
                    case "Média":   
						l.setForeground(new Color(220, 170, 50)); 
						break;
                    case "Baixa":  
						l.setForeground(new Color(80,  200, 100)); 
						break;
                }
				l.setBackground(new Color(16, 22, 35)); 
                l.setBackground(sel ? new Color(21, 101, 192, 80) : l.getBackground());
                return l;
            }
        });
		tabelaTicket.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(
                    JTable t, Object v1, boolean sel, boolean foc, int r, int c) {
                String v = new String(String.valueOf(v1));
				JLabel l = new JLabel(v, SwingConstants.CENTER);
                l.setFont(new Font("SansSerif", Font.PLAIN, 12));
                l.setOpaque(true);
                l.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
				l.setForeground(new Color(230, 100, 80));
                if(v.equalsIgnoreCase("null") || v.isEmpty()){
					l.setText("Não atribuído");
					l.setForeground(new Color(80, 160, 240));
					
				}
				l.setBackground(new Color(16, 22, 35)); 
				l.setBackground(sel ? new Color(21, 101, 192, 80) : l.getBackground());
                return l;
            }
        });
		tabelaTicket.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(
                    JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                JLabel l = new JLabel(v.toString(), SwingConstants.CENTER);
                l.setFont(new Font("SansSerif", Font.BOLD, 11));
                l.setOpaque(true);
                l.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
                switch (v.toString()) {
                    case "Aberto":       
						l.setForeground(new Color(80, 160, 240)); 
						break;
                    case "Em Andamento": 
						l.setForeground(new Color(220, 150, 50)); 
						break;
                    //case "Pendente":     l.setBackground(new Color(50, 40, 10));  l.setForeground(new Color(210, 180, 60)); break;
                    case "Resolvido":    
						l.setForeground(new Color(80, 200, 100)); 
						break;
                    case "Fechado":      
						l.setForeground(new Color(130, 130, 130)); 
						break;
                }
				l.setBackground(new Color(16, 22, 35));  
                l.setBackground(sel ? new Color(21, 101, 192, 80) : l.getBackground());
                return l;
            }
        });
		tabelaTicket.getColumnModel().getColumn(7).setCellRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                JLabel l = new JLabel("⋮", SwingConstants.CENTER);
                l.setFont(new Font("SansSerif", Font.BOLD, 18));
                l.setForeground(new Color(100, 130, 170));
                l.setOpaque(true);
				if(sel){
					l.setBackground(new Color(21, 101, 192, 80));
				}else{
					l.setBackground(new Color(16, 22, 35));
				}
                return l;
            }
        });
		tabelaTicket.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tabelaTicket.rowAtPoint(e.getPoint());
                int col = tabelaTicket.columnAtPoint(e.getPoint());
                if (col == 7 && row >= 0) {
                    mostrarMenuAcoesTickets(tabelaTicket, e, row);
                }
            }
        });
		JTableHeader header = tabelaTicket.getTableHeader();
		header.setBackground(new Color(14, 20, 34));
		header.setForeground(new Color(100, 130, 170));
		header.setFont(new Font("SansSerif", Font.BOLD, 12));
		header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(30, 45, 75)));
		header.setPreferredSize(new Dimension(0, 38));
		header.setReorderingAllowed(false);
		int[] larguras = {60, 220, 120, 80, 110, 130, 130, 50};
		for(int i = 0; i<larguras.length; i++){
			tabelaTicket.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
		}
	}
	private void mostrarMenuAcoesTickets(JTable tabela, MouseEvent e, int row){
		JPopupMenu menu = new JPopupMenu();
        menu.setBackground(new Color(18, 24, 38));
        menu.setBorder(BorderFactory.createLineBorder(new Color(30, 45, 75), 1));
		String cod = modeloTabela.getValueAt(row, 0).toString();
		int codTicket = Integer.parseInt(cod);
		Object valor = modeloTabela.getValueAt(row, 5);
		String tecnicoAtual = String.valueOf(valor);
		JMenuItem item = new JMenuItem("👤  Atribuir (Resolver)");
        item.setBackground(new Color(18, 24, 38));
        item.setForeground(new Color(220, 230, 245));
        item.setFont(new Font("SansSerif", Font.PLAIN, 12));
        item.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
		if(tecnicoAtual.equals(usuarioLogado.getNome())){
			item.setEnabled(false);
			item.setText("✔ Já atribuído a si");
		}
        item.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				int confirmacao = JOptionPane.showConfirmDialog(
					null, 
					"Atribuir ticket ID:"+codTicket+" a si mesmo?",
					"Confirmar atribuição", 
					JOptionPane.YES_NO_OPTION
				);
				if(confirmacao == JOptionPane.YES_OPTION){
					TicketDAO dao = new TicketDAO();
					boolean sucesso = dao.atribuirTecnico(codTicket, usuarioLogado.getId());
					if(sucesso){
						JOptionPane.showMessageDialog(
							null, 
							"Ticket ID:"+codTicket+" atribuído a: "+usuarioLogado.getNome(),
							"Sucesso",
							JOptionPane.INFORMATION_MESSAGE
						);
					}else{
						JOptionPane.showMessageDialog(
							null, 
							"Erro ao atribuir o ticket. Tente novamente.", 
							"Erro", 
							JOptionPane.ERROR_MESSAGE
						);
					}
				}
			}
		});
        menu.add(item);
		menu.show(tabelaTicket, e.getX(), e.getY());
	}
	private void buscarTabela(String texto){
		if(txtBusca.getText().isEmpty() || txtBusca.getText().equals("Buscar cliente...")){
			sorter.setRowFilter(null);
		}else{
			sorter.setRowFilter(RowFilter.regexFilter("(?i)"+texto, 0, 1, 2, 3));	//ID, Titulo, NomeCliente e Prioridade
		}
	}
	public void carregarDados(){
		modeloTabela.setRowCount(0);
		TicketDAO dao = new TicketDAO();
		try{
			for(Ticket t : dao.listarTodos()){
				modeloTabela.addRow(new Object[]{
					t.getId(),
					t.getTitulo(),
					t.getNomeCliente(),
					formatarPrioridade(t.getPrioridade().name()),
					formatarStatus(t.getStatus().name()),
					t.getNomeTecnico(),
					t.getDataCriacao().toLocalDate(),
					"⋮"
				});
			}	
		}catch(Exception e){
			e.getMessage();
			System.out.println("PAROOOOOU AQUI");
		}
	}
	private String formatarPrioridade(String p){
		return switch (p){
			case "ALTA" -> "Alta";
			case "MEDIA" -> "Média";
			case "BAIXA" -> "Baixa";
			default -> p;
		};
	}
	private String formatarStatus(String s){
		return switch(s){
			case "ABERTO" -> "Aberto";
			case "EM_ANDAMENTO" -> "Em Andamento";
			case "RESOLVIDO" -> "Resolvido";
			case "FECHADO" -> "Fechado";
			default -> s;
		};
	}
	
}
class MeusTickets extends JPanel{
	private int idTecnico;
	private Usuario usuarioLogado;
	JTable tabelaMeusTickets;
	DefaultTableModel modeloTabela;
	JTextField txtBusca;
	TableRowSorter<DefaultTableModel> sorter;
	private String[][] dados = {
			{"001", "Impressora nao funciona", "Daniel Fernando", "Média", "Aberto", "Não atribuído", "21/05/2026", ""}
	};
	private String[][][] mensagens = {
		{{"cliente","A impressora simplesmente não liga mais."},{"tecnico","Olá! Já verificou se o cabo de energia está bem conectado?"},{"cliente","Sim, já conferi."}},
	};
	public MeusTickets(Usuario usuario){
		this.idTecnico = usuario.getId();
		this.usuarioLogado = usuario;
		setBackground(new Color(11, 22, 41));
		setLayout(new BorderLayout());
		//topo (120 de altura): título + busca; a tabela ocupa o resto da tela
		JPanel topo = new JPanel(new BorderLayout());
		topo.setOpaque(false);
		JPanel linhaTitulo = new JPanel(new BorderLayout());
		linhaTitulo.setOpaque(false);
		linhaTitulo.setBorder(BorderFactory.createEmptyBorder(20, 20, 0, 20));
		JPanel linhaBusca = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
		linhaBusca.setOpaque(false);
		linhaBusca.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
		topo.add(linhaTitulo, BorderLayout.NORTH);
		topo.add(linhaBusca, BorderLayout.CENTER);
		add(topo, BorderLayout.NORTH);
		JPanel areaTabela = new JPanel(new BorderLayout());
		areaTabela.setOpaque(false);
		areaTabela.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
		add(areaTabela, BorderLayout.CENTER);
		JLabel lblTitulo = new JLabel("🛠 Meus Tickets");
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		lblTitulo.setForeground(new Color(227, 242, 253));
		lblTitulo.setPreferredSize(new Dimension(200, 30));
		linhaTitulo.add(lblTitulo, BorderLayout.WEST);
		JLabel lblBusca = new JLabel("Buscar ticket:");
		lblBusca.setFont(new Font("SansSerif", Font.PLAIN, 12));
		lblBusca.setForeground(new Color(100, 130, 170));
		lblBusca.setPreferredSize(new Dimension(90, 30));
		lblBusca.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
		linhaBusca.add(lblBusca);
		txtBusca = new JTextField("Buscar ticket...", 18);
		txtBusca.setColumns(0);	//com colunas definidas o JTextField ignora a largura pedida
		txtBusca.setPreferredSize(new Dimension(500, 40));
		linhaBusca.add(txtBusca);
		txtBusca.setForeground(new Color(100, 130, 170));
		txtBusca.setBackground(new Color(24, 32, 50));
		txtBusca.setCaretColor(new Color(220, 230, 245));
		txtBusca.setFont(new Font("SansSerif", Font.PLAIN, 12));
		txtBusca.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(30, 45, 75), 1, true),
			BorderFactory.createEmptyBorder(6, 12, 6, 12)
		));
		txtBusca.addFocusListener(new FocusAdapter(){
			@Override
			public void focusGained(FocusEvent e){
				if(txtBusca.getText().equals("Buscar ticket...")){
					txtBusca.setText("");
				}
			};
			public void focusLost(FocusEvent e){
				if(txtBusca.getText().equals("")){
					txtBusca.setText("Buscar ticket...");
				}
			};
		});
		txtBusca.addKeyListener(new KeyAdapter(){
			@Override
			public void keyReleased(KeyEvent e){
				buscarTabela(txtBusca.getText());
			}
		});
		String[] colunas = {"ID", "Titulo", "Cliente", "Prioridade", "Estado", "Técnico", "Data de Abertura", "Ações"};
		modeloTabela = new DefaultTableModel(dados, colunas){
			public boolean isCellEditable(int r, int c){
				return false;
			}
		};
		sorter = new TableRowSorter<>(modeloTabela);
		tabelaMeusTickets = new JTable(modeloTabela);
		tabelaMeusTickets.setRowSorter(sorter);
		JScrollPane pnTabela = new JScrollPane(tabelaMeusTickets);
		pnTabela.setBorder(BorderFactory.createLineBorder(new Color(30, 45, 75)));
		pnTabela.getViewport().setBackground(new Color(16, 22, 35));
		pnTabela.getVerticalScrollBar().setBackground(new Color(13, 17, 27));
		areaTabela.add(pnTabela, BorderLayout.CENTER);
		tabelaMeusTickets.setBackground(new Color(16, 22, 35));
		tabelaMeusTickets.setForeground(new Color(220, 240, 245));
		tabelaMeusTickets.setFont(new Font("SansSerif", Font.PLAIN, 12));
		tabelaMeusTickets.setRowHeight(42);
		tabelaMeusTickets.setShowGrid(false);
		tabelaMeusTickets.setIntercellSpacing(new Dimension(0, 1));
		tabelaMeusTickets.setSelectionBackground(new Color(21, 101, 192, 80));
		tabelaMeusTickets.setSelectionForeground(new Color(220, 240, 245));
		tabelaMeusTickets.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(
                    JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                JLabel l = new JLabel(v.toString(), SwingConstants.CENTER);
                l.setFont(new Font("SansSerif", Font.BOLD, 11));
                l.setOpaque(true);
                l.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
                switch (v.toString()) {
                    case "Alta":   
						l.setBackground(new Color(16, 22, 35)); 
						l.setForeground(new Color(230, 100, 80)); 
						break;
                    case "Média":  
						l.setBackground(new Color(16, 22, 35)); 
						l.setForeground(new Color(220, 170, 50)); 
						break;
                    case "Baixa":  
						l.setBackground(new Color(16, 22, 35)); 
						l.setForeground(new Color(80,  200, 100)); 
						break;
                }
                l.setBackground(sel ? new Color(21, 101, 192, 60) : l.getBackground());
                return l;
            }
        });
		tabelaMeusTickets.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(
                    JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                JLabel l = new JLabel(v.toString(), SwingConstants.CENTER);
                l.setFont(new Font("SansSerif", Font.BOLD, 11));
                l.setOpaque(true);
                l.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
                switch (v.toString()) {
                    case "Aberto":       
						l.setBackground(new Color(16, 22, 35));  
						l.setForeground(new Color(80, 160, 240)); 
						break;
                    case "Em Andamento": 
						l.setBackground(new Color(16, 22, 35));  
						l.setForeground(new Color(220, 150, 50)); 
						break;
                    case "Resolvido":    
						l.setBackground(new Color(16, 22, 35));  
						l.setForeground(new Color(80, 200, 100)); 
						break;
                    case "Fechado":      
						l.setBackground(new Color(16, 22, 35));  
						l.setForeground(new Color(130, 130, 130)); 
						break;
                }
                l.setBackground(sel ? new Color(21, 101, 192, 80) : l.getBackground());
                return l;
            }
        });
		tabelaMeusTickets.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(
                    JTable t, Object v1, boolean sel, boolean foc, int r, int c) {
                String v = new String(String.valueOf(v1));
				JLabel l = new JLabel(v+" (eu)", SwingConstants.CENTER);
                l.setFont(new Font("SansSerif", Font.PLAIN, 12));
                l.setOpaque(true);
                l.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
				l.setForeground(new Color(220, 240, 245));
				l.setBackground(new Color(16, 22, 35)); 
				l.setBackground(sel ? new Color(21, 101, 192, 80) : l.getBackground());
                return l;
            }
        });
		tabelaMeusTickets.getColumnModel().getColumn(7).setCellRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                JLabel l = new JLabel("⋮", SwingConstants.CENTER);
                l.setFont(new Font("SansSerif", Font.BOLD, 18));
                l.setForeground(new Color(100, 130, 170));
                l.setOpaque(true);
				if(sel){
					l.setBackground(new Color(21, 101, 192, 80));
				}else{
					l.setBackground(new Color(16, 22, 35));
				}
                return l;
            }
        });
		//clique
		tabelaMeusTickets.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tabelaMeusTickets.rowAtPoint(e.getPoint());
                int col = tabelaMeusTickets.columnAtPoint(e.getPoint());
                if (col == 7 && row >= 0) {
                    mostrarMenuAcoesTickets(tabelaMeusTickets, e, row);
                }
            }
        });
		JTableHeader header = tabelaMeusTickets.getTableHeader();
		header.setBackground(new Color(14, 20, 34));
		header.setForeground(new Color(100, 130, 170));
		header.setFont(new Font("SansSerif", Font.BOLD, 12));
		header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(30, 45, 75)));
		header.setPreferredSize(new Dimension(0, 38));
		header.setReorderingAllowed(false);
		int[] larguras = {60, 220, 120, 80, 110, 130, 130, 50};
		for(int i = 0; i<larguras.length; i++){
			tabelaMeusTickets.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
		}
	}
	public void carregarDados(){
		modeloTabela.setRowCount(0);
		TicketDAO dao = new TicketDAO();
		for(Ticket t : dao.buscarPorTecnico(idTecnico)){
			modeloTabela.addRow(new Object[]{
				t.getId(),
				t.getTitulo(),
				t.getNomeCliente(),
				formatarPrioridade(t.getPrioridade().name()),
				formatarStatus(t.getStatus().name()),
				t.getNomeTecnico(),
				t.getDataCriacao().toLocalDate(),
				"⋮"
			});
		}
	}
	private String formatarPrioridade(String p){
		return switch (p){
			case "ALTA" -> "Alta";
			case "MEDIA" -> "Média";
			case "BAIXA" -> "Baixa";
			default -> p;
		};
	}
	private String formatarStatus(String s){
		return switch(s){
			case "ABERTO" -> "Aberto";
			case "EM_ANDAMENTO" -> "Em Andamento";
			case "RESOLVIDO" -> "Resolvido";
			case "FECHADO" -> "Fechado";
			default -> s;
		};
	}
	private void mostrarMenuAcoesTickets(JTable tabela, MouseEvent e,int row){
		JPopupMenu menu = new JPopupMenu();
        menu.setBackground(new Color(18, 24, 38));
        menu.setBorder(BorderFactory.createLineBorder(new Color(30, 45, 75), 1));
        String titulo = modeloTabela.getValueAt(row, 1).toString();
		JMenuItem item1 = new JMenuItem("👁  Ver Ticket");
        item1.setBackground(new Color(18, 24, 38));
        item1.setForeground(new Color(220, 230, 245));
        item1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        item1.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        item1.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				abrirDetalhes(row);
			}
		});
        menu.add(item1);
		JMenuItem item2 = new JMenuItem("💬  Chat");
        item2.setBackground(new Color(18, 24, 38));
        item2.setForeground(new Color(220, 230, 245));
        item2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        item2.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        item2.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				abrirChat(row);
			}
		});
        menu.add(item2);
        menu.show(tabelaMeusTickets, e.getX(), e.getY());		
	}
	private void abrirChat(int row){
		int modelRow = tabelaMeusTickets.convertRowIndexToModel(row);
		int codTicket = Integer.parseInt(modeloTabela.getValueAt(modelRow, 0).toString());
		String titulo = modeloTabela.getValueAt(modelRow, 1).toString();
		String nomeCliente = modeloTabela.getValueAt(modelRow, 2).toString();
		TicketDAO dao = new TicketDAO();
		MensagemDAO mensagemDAO = new MensagemDAO();
		JDialog dlg = new JDialog();
		dlg.setTitle("Chat TicketID: "+codTicket);
		dlg.setSize(420, 520);
		dlg.setLocationRelativeTo(this);
		dlg.setLayout(new BorderLayout());
		dlg.setResizable(false);
		dlg.setModal(true);
		JPanel cab = new JPanel(new BorderLayout());
        cab.setBackground(new Color(11, 22, 41));
        cab.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createMatteBorder(0,0,1,0,new Color(30, 45, 75)), 
			BorderFactory.createEmptyBorder(14,16,14,16))
		);
        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);
		JLabel lbltitulo = new JLabel(titulo);
		lbltitulo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lbltitulo.setForeground(new Color(220, 230, 245));
        info.add(lbltitulo);
		JPanel painelStatus = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
		painelStatus.setOpaque(false);
		JLabel lblNomeChat = new JLabel("Conversando com: " + nomeCliente);
		lblNomeChat.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblNomeChat.setForeground(new Color(100, 130, 170));
		JLabel bolinha = new JLabel("●");
		bolinha.setFont(new Font("SansSerif", Font.PLAIN, 10));
		JLabel lblOnline = new JLabel();
		lblOnline.setFont(new Font("SansSerif", Font.PLAIN, 10));
		UsuarioDAO usuarioDao = new UsuarioDAO();
		String emailDestinatario = usuarioDao.buscarEmailPorNome(nomeCliente); // ver passo 4
		atualizarIndicador(bolinha, lblOnline, emailDestinatario);
		painelStatus.add(lblNomeChat);
		painelStatus.add(bolinha);
		painelStatus.add(lblOnline);
		info.add(painelStatus);
		Timer timerStatus = new Timer(5_000, ev -> {
			atualizarIndicador(bolinha, lblOnline, emailDestinatario);
		});
		timerStatus.start();
		dlg.addWindowListener(new java.awt.event.WindowAdapter() {
			@Override
			public void windowClosing(java.awt.event.WindowEvent e) {
				timerStatus.stop();
			}
		});
        cab.add(info, BorderLayout.WEST);
		dlg.add(cab, BorderLayout.NORTH);
		JPanel msgArea = new JPanel();
		msgArea.setLayout(new BoxLayout(msgArea, BoxLayout.Y_AXIS));
		msgArea.setBackground(new Color(13, 17, 27));
		msgArea.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
		List<Mensagem> mensagens = mensagemDAO.buscarPorTicket(codTicket);
		for(Mensagem m : mensagens){
			String autor = m.getTipoUsuario().name();	//TECNICO OU CLIENTE
			msgArea.add(criarBalaoMensagem(autor.toLowerCase(), m.getMensagem(), nomeCliente));
			msgArea.add(Box.createVerticalStrut(8));
		}
		JScrollPane scroll = new JScrollPane(msgArea);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(new Color(13, 17, 27));
		dlg.add(scroll, BorderLayout.CENTER);
		JPanel envio = new JPanel(new BorderLayout(8, 0));
        envio.setBackground(new Color(18, 24, 38));
        envio.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createMatteBorder(1,0,0,0,new Color(30, 45, 75)), 
			BorderFactory.createEmptyBorder(12,14,12,14))
		);
        JTextField campoMsg = new JTextField();
        campoMsg.setBackground(new Color(24, 32, 50));
        campoMsg.setForeground(new Color(220, 230, 245));
        campoMsg.setCaretColor(new Color(220, 230, 245));
        campoMsg.setFont(new Font("SansSerif", Font.PLAIN, 12));
        campoMsg.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(30, 45, 75), 1, true), 
			BorderFactory.createEmptyBorder(8, 12, 8, 12))
		);
        JButton btnEnviar = new JButton("Enviar");//botaoPrimario("Enviar");
		btnEnviar.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnEnviar.setBackground(new Color(21, 101, 192));
        btnEnviar.setForeground(Color.WHITE);
        btnEnviar.setBorderPainted(false);
        btnEnviar.setFocusPainted(false);
        btnEnviar.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
		btnEnviar.addActionListener(ev -> {
			String texto = campoMsg.getText().trim();
			if(!texto.isEmpty()){
				Mensagem nova = new Mensagem();
				nova.setTicketId(codTicket);
				nova.setUsuarioId(idTecnico);
				nova.setTipoUsuario(usuarioLogado.getTipo());
				nova.setMensagem(texto);
				mensagemDAO.inserir(nova);
				msgArea.add(criarBalaoMensagem("Tecnico", texto, nomeCliente));
				msgArea.add(Box.createVerticalStrut(8));
				msgArea.revalidate();
				msgArea.repaint();
				campoMsg.setText("");
				SwingUtilities.invokeLater(() ->
					scroll.getVerticalScrollBar().setValue(scroll.getVerticalScrollBar().getMaximum())
				);
			}
		});
		campoMsg.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_ENTER){
					btnEnviar.doClick();
				}
			}
		});
		envio.add(campoMsg, BorderLayout.CENTER);
		envio.add(btnEnviar, BorderLayout.EAST);
		dlg.add(envio, BorderLayout.SOUTH);
		SwingUtilities.invokeLater(() ->
			scroll.getVerticalScrollBar().setValue(scroll.getVerticalScrollBar().getMaximum())
		);
		dlg.setVisible(true);
	}
	private void atualizarIndicador(JLabel bolinha, JLabel lblOnline, String email) {
    boolean online = GerenciadorPresenca.estaOnline(email);
		if(online){
			bolinha.setForeground(new Color(80, 200, 100));
			lblOnline.setText("online");
			lblOnline.setForeground(new Color(80, 200, 100));
		}else{
			bolinha.setForeground(new Color(130, 130, 130));
			lblOnline.setText("offline");
			lblOnline.setForeground(new Color(130, 130, 130));
		}
	}
	private JPanel criarBalaoMensagem(String autor, String texto, String nomeCliente) {
        boolean souEu = autor.equalsIgnoreCase("tecnico");
        JPanel wrap = new JPanel(new FlowLayout(souEu ? FlowLayout.RIGHT : FlowLayout.LEFT, 0, 0));
        wrap.setOpaque(false);
        wrap.setAlignmentX(Component.LEFT_ALIGNMENT);
        wrap.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        JPanel balao = new JPanel();
        balao.setLayout(new BoxLayout(balao, BoxLayout.Y_AXIS));
        balao.setBackground(souEu ? new Color(21, 101, 192) : new Color(24, 32, 50));
        balao.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        balao.setMaximumSize(new Dimension(260, 100));
        JLabel nome = new JLabel();
        if(souEu){
			nome.setText("Você");
			nome.setForeground(new Color(200,220,255));
		}else{
			nome.setText(nomeCliente);
			nome.setForeground(new Color(100, 130, 170));
		}
		nome.setFont(new Font("SansSerif", Font.BOLD, 10));
		JTextArea msg = new JTextArea(texto);
        msg.setFont(new Font("SansSerif", Font.PLAIN, 12));
        msg.setForeground(souEu ? Color.WHITE : new Color(220, 230, 245));
        msg.setBackground(souEu ? new Color(21, 101, 192) : new Color(24, 32, 50));
        msg.setLineWrap(true);
        msg.setWrapStyleWord(true);
        msg.setEditable(false);
        msg.setBorder(null);
        balao.add(nome);
        balao.add(msg);
        wrap.add(balao);
        return wrap;
    }
	private void formatarTexto(JLabel lbl, int i){
		if(i==0){
			lbl.setFont(new Font("SansSerif", Font.PLAIN, 10));
			lbl.setForeground(new Color(100, 130, 170));
		}else{
			lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
			lbl.setForeground(new Color(220, 230, 245));
		}
	}
	private void abrirDetalhes(int row){
		int modelRow = tabelaMeusTickets.convertRowIndexToModel(row);
		int idTicket = Integer.parseInt(modeloTabela.getValueAt(modelRow, 0).toString());
		String titulo = modeloTabela.getValueAt(modelRow, 1).toString();
		String nomeCliente = modeloTabela.getValueAt(modelRow, 2).toString();
		String prioridade = modeloTabela.getValueAt(modelRow, 3).toString();
		String status = modeloTabela.getValueAt(modelRow, 4).toString();
		String nomeTecnico = modeloTabela.getValueAt(modelRow, 5).toString();
		String data = modeloTabela.getValueAt(modelRow, 6).toString();
		TicketDAO dao = new TicketDAO();
		JDialog dlg = new JDialog();
		dlg.setTitle("Detalhes do Ticket");
		dlg.setSize(420, 380);
		dlg.setLocationRelativeTo(this);
		dlg.setResizable(false);
		dlg.setModal(true);
		JPanel p = new JPanel();
		p.setLayout(null);
		p.setPreferredSize(new Dimension(420, 380));
		p.setBackground(new Color(11, 22, 41));
		JLabel lblId = new JLabel(idTicket+"");
		lblId.setForeground(new Color(100, 130, 170));
		lblId.setFont(new Font("SansSerif", Font.PLAIN, 11));
		p.add(lblId);
		lblId.setBounds(50, 15, 200, 30);
		JLabel lblTitulo = new JLabel(titulo);
		lblTitulo.setForeground(new Color(220, 230, 245));
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 17));
		p.add(lblTitulo);
		lblTitulo.setBounds(50, 35, 500, 30);
		JLabel lblStatus = new JLabel(status);
		switch (status){
			case "Fechado" -> lblStatus.setForeground(new Color(130, 130, 130));
			case "Em Andamento" -> lblStatus.setForeground(new Color(220, 150, 50));
			case "Resolvido" -> lblStatus.setForeground(new Color(80, 200, 100));
			default -> lblStatus.setForeground(new Color(80, 160, 240));
		}
		lblStatus.setFont(new Font("SansSerif", Font.BOLD, 10));
		p.add(lblStatus);
		lblStatus.setBounds(50, 60, 90, 20);
		JLabel lblPrioridade = new JLabel(prioridade);
		switch(prioridade){
			case "Alta" -> lblPrioridade.setForeground(new Color(230, 100, 80));
			case "Média" -> lblPrioridade.setForeground(new Color(220, 170, 50));
			case "Baixa" -> lblPrioridade.setForeground(new Color(80, 200, 100));
		}
		lblPrioridade.setFont(new Font("SansSerif", Font.BOLD, 10));
		p.add(lblPrioridade);
		lblPrioridade.setBounds(140, 60, 90, 20);
		JSeparator sep = new JSeparator();
		sep.setForeground(new Color(30, 45, 75));
		p.add(sep);
		sep.setBounds(30, 100, 360, 2);
		JLabel lblCliente = new JLabel("CLIENTE");
		formatarTexto(lblCliente, 0);
		p.add(lblCliente);
		lblCliente.setBounds(50, 120, 70, 10);
		JLabel lblNomeC = new JLabel(nomeCliente);
		formatarTexto(lblNomeC, 1);
		p.add(lblNomeC);
		lblNomeC.setBounds(50, 125, 450, 30);
		JLabel lblDAbert = new JLabel("DATA DE ABERTURA");
		formatarTexto(lblDAbert, 0);
		p.add(lblDAbert);
		lblDAbert.setBounds(50, 160, 200, 10);
		JLabel lblData = new JLabel(data);
		formatarTexto(lblData, 1);
		p.add(lblData);
		lblData.setBounds(50, 165, 450, 30);
		JLabel lblTec = new JLabel("TÉCNICO");
		formatarTexto(lblTec, 0);
		p.add(lblTec);
		lblTec.setBounds(50, 200, 200, 10);
		JLabel lblTecnico = new JLabel(nomeTecnico);
		formatarTexto(lblTecnico, 1);
		p.add(lblTecnico);
		lblTecnico.setBounds(50, 205, 450, 30);
		JButton btnResolvido = new JButton("✔  MARCAR COMO RESOLVIDO");
		btnResolvido.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnResolvido.setBackground(new Color(21, 101, 192));
        btnResolvido.setForeground(Color.WHITE);
        btnResolvido.setBorderPainted(false);
        btnResolvido.setFocusPainted(false);
        btnResolvido.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
		if(status.equals("Resolvido") || status.equals("Fechado")){
			btnResolvido.setEnabled(false);
			btnResolvido.setText("✔ JÁ RESOLVIDO");
		}
		btnResolvido.addActionListener(ev -> {
			boolean sucesso = dao.marcarComoResolvido(idTicket, idTecnico);
			if(sucesso){
				JOptionPane.showMessageDialog(dlg, "Ticket marcado como resolvido!");
				dlg.dispose();
				carregarDados();
			}else{
				JOptionPane.showMessageDialog(dlg, "Erro ao resolver o ticket", "Erro", JOptionPane.ERROR_MESSAGE);
			}
		});
		p.add(btnResolvido);
		btnResolvido.setBounds(30, 320, 360, 30);
		dlg.add(p);
		dlg.pack();
		dlg.setVisible(true);
	}
	private void buscarTabela(String texto){
		if(txtBusca.getText().isEmpty() || txtBusca.getText().equals("Buscar cliente...")){
			sorter.setRowFilter(null);
		}else{
			sorter.setRowFilter(RowFilter.regexFilter("(?i)"+texto, 0, 1, 2, 3));
		}
	}
}
class Clientes extends JPanel{
	JTable tabelaCliente;
	DefaultTableModel modeloTabela;
	JTextField txtBusca;
	TableRowSorter<DefaultTableModel> sorter;
	Usuario usuario;
	public Clientes(Usuario usuario){
		this.usuario = usuario;
		setBackground(new Color(11, 22, 41));
		setLayout(new BorderLayout());
		//topo (120 de altura): título + busca; a tabela ocupa o resto da tela
		JPanel topo = new JPanel(new BorderLayout());
		topo.setOpaque(false);
		JPanel linhaTitulo = new JPanel(new BorderLayout());
		linhaTitulo.setOpaque(false);
		linhaTitulo.setBorder(BorderFactory.createEmptyBorder(20, 20, 0, 20));
		JPanel linhaBusca = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
		linhaBusca.setOpaque(false);
		linhaBusca.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
		topo.add(linhaTitulo, BorderLayout.NORTH);
		topo.add(linhaBusca, BorderLayout.CENTER);
		add(topo, BorderLayout.NORTH);
		JPanel areaTabela = new JPanel(new BorderLayout());
		areaTabela.setOpaque(false);
		areaTabela.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
		add(areaTabela, BorderLayout.CENTER);
		JLabel lblTitulo = new JLabel("👥 Clientes");
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		lblTitulo.setForeground(new Color(227, 242, 253));
		lblTitulo.setPreferredSize(new Dimension(200, 30));
		linhaTitulo.add(lblTitulo, BorderLayout.WEST);
		JLabel lblBusca = new JLabel("Buscar cliente:");
		lblBusca.setFont(new Font("SansSerif", Font.PLAIN, 12));
		lblBusca.setForeground(new Color(100, 130, 170));
		lblBusca.setPreferredSize(new Dimension(90, 30));
		lblBusca.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
		linhaBusca.add(lblBusca);
		txtBusca = new JTextField("Buscar cliente...", 18);
		txtBusca.setColumns(0);	//com colunas definidas o JTextField ignora a largura pedida
		txtBusca.setPreferredSize(new Dimension(500, 40));
		linhaBusca.add(txtBusca);
		txtBusca.setForeground(new Color(100, 130, 170));
		txtBusca.setBackground(new Color(24, 32, 50));
		txtBusca.setCaretColor(new Color(220, 230, 245));
		txtBusca.setFont(new Font("SansSerif", Font.PLAIN, 12));
		txtBusca.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(30, 45, 75), 1, true),
			BorderFactory.createEmptyBorder(6, 12, 6, 12)
		));
		txtBusca.addFocusListener(new FocusAdapter(){
			@Override
			public void focusGained(FocusEvent e){
				if(txtBusca.getText().equals("Buscar cliente...")){
					txtBusca.setText("");
				}
			};
			public void focusLost(FocusEvent e){
				if(txtBusca.getText().equals("")){
					txtBusca.setText("Buscar cliente...");
				}
			};
		});
		txtBusca.addKeyListener(new KeyAdapter(){
			@Override
			public void keyReleased(KeyEvent e){
				buscarTabela(txtBusca.getText());
			}
		});
		String[] colunas = {"ID", "Nome", "E-mail", "Telefone", "Departamento", "Tickets", "Status"};
		Object[][] dados = {
			{"001", "Daniel", "daniel@email.com", 846415160, "TI", 1, "Activo"},
			{"002", "Fernando", "fernando@email.com", 879912204, "RH", 0, "Inactivo"}
		};
		modeloTabela = new DefaultTableModel(dados, colunas){
			public boolean isCellEditable(int r, int c){
				return false;
			}
		};
		sorter = new TableRowSorter<>(modeloTabela);
		tabelaCliente = new JTable(modeloTabela);
		tabelaCliente.setRowSorter(sorter);
		JScrollPane pnTabela = new JScrollPane(tabelaCliente);
		pnTabela.setBorder(BorderFactory.createLineBorder(new Color(30, 45, 75)));
		pnTabela.getViewport().setBackground(new Color(16, 22, 35));
		pnTabela.getVerticalScrollBar().setBackground(new Color(13, 17, 27));
		areaTabela.add(pnTabela, BorderLayout.CENTER);
		tabelaCliente.setBackground(new Color(16, 22, 35));
		tabelaCliente.setForeground(new Color(220, 240, 245));
		tabelaCliente.setFont(new Font("SansSerif", Font.PLAIN, 12));
		tabelaCliente.setRowHeight(42);
		tabelaCliente.setShowGrid(false);
		tabelaCliente.setIntercellSpacing(new Dimension(0, 1));
		tabelaCliente.setSelectionBackground(new Color(21, 101, 192, 80));
		tabelaCliente.setSelectionForeground(new Color(220, 240, 245));
		tabelaCliente.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                JLabel lbl = new JLabel(v.toString(), SwingConstants.CENTER);
                lbl.setFont(new Font("SansSerif", Font.BOLD, 11));
                lbl.setOpaque(true);
                lbl.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
                switch (v.toString()) {
                    case "Activo":    lbl.setBackground(new Color(20,60,30));  lbl.setForeground(new Color(100,220,110)); break;
                    case "Inactivo":  lbl.setBackground(new Color(60,20,20));  lbl.setForeground(new Color(220,170,50));  break;
                }
                lbl.setBackground(sel ? new Color(21,101,192,80) : lbl.getBackground());
                return lbl;
            }
        });
		JTableHeader header = tabelaCliente.getTableHeader();
		header.setBackground(new Color(14, 20, 34));
		header.setForeground(new Color(100, 130, 170));
		header.setFont(new Font("SansSerif", Font.BOLD, 12));
		header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(30, 45, 75)));
		header.setPreferredSize(new Dimension(0, 38));
		header.setReorderingAllowed(false);
		int[] larguras = {60, 140, 180, 130, 100, 70, 90};
		for(int i = 0; i<larguras.length; i++){
			tabelaCliente.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
		}
	}
	private void buscarTabela(String texto){
		if(txtBusca.getText().isEmpty() || txtBusca.getText().equals("Buscar cliente...")){
			sorter.setRowFilter(null);
		}else{
			sorter.setRowFilter(RowFilter.regexFilter("(?i)"+texto, 0, 1, 2));	//ID, NOMe e Email
		}
	}
	public void carregarTabela(){
		modeloTabela.setRowCount(0);
		UsuarioDAO usuarioDao = new UsuarioDAO();
		TicketDAO ticketDao = new TicketDAO();
		for(Usuario u : usuarioDao.listarClientes()){
			int numeroTickets = ticketDao.contarTicketsPorCliente(u.getId());
			modeloTabela.addRow(new Object[]{
				u.getId(),
				u.getNome(),
				u.getEmail(),
				u.getTelefone(),
				u.getDepartamento(),
				numeroTickets,
				formatarStatus(u.isAtivo()),
				"⋮"
			});
		}
	}
	private String formatarStatus(boolean status){
		String isAtivo;
		if(status){
			isAtivo = "Activo";
		}else{
			isAtivo = "Inactivo";
		}
		return isAtivo;
	}
}
class Configuracoes extends JPanel{	//800*520
	Usuario usuarioLogado;
	JLabel lblnome, lblemail, lblnumero;
	JTextField txtnome, txtemail, txtnumero;
	JPasswordField txtSenhaA, txtNSenha;
	public Configuracoes(Usuario usuario){
		this.usuarioLogado = usuario;
		setBackground(new Color(11, 22, 41));
		setLayout(new BorderLayout());
		JLabel lblTitulo = new JLabel("⚙ Configurações");
		lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
		lblTitulo.setForeground(new Color(227, 242, 253));
		lblTitulo.setPreferredSize(new Dimension(200, 30));
		JPanel topo = new JPanel(new BorderLayout());
		topo.setOpaque(false);
		topo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		topo.add(lblTitulo, BorderLayout.WEST);
		add(topo, BorderLayout.NORTH);
		//duas colunas com a mesma largura: Perfil (esquerda) e Segurança (direita)
		JPanel colunas = new JPanel(new GridLayout(1, 2));
		colunas.setOpaque(false);
		add(colunas, BorderLayout.CENTER);
		//----- coluna do perfil
		JPanel colPerfil = criarColuna("👤", "Perfil", "Suas informações pessoais");
		colunas.add(colPerfil);
		lblnome = new JLabel("Nome Completo");
		formatarTexto(lblnome);
		adicionar(colPerfil, lblnome, 1, 0, true);
		txtnome = new JTextField();
		formatarCaixa(txtnome, usuarioLogado.getNome());
		adicionar(colPerfil, txtnome, 2, 0, true);
		lblemail = new JLabel("E-mail (Para mudar entra em contacto com o Administrador)");
		formatarTexto(lblemail);
		lblemail.setForeground(Color.red);
		adicionar(colPerfil, lblemail, 3, 10, true);
		txtemail = new JTextField();
		formatarCaixa(txtemail, usuarioLogado.getEmail());
		txtemail.setEditable(false);
		txtemail.setFocusable(false);
		adicionar(colPerfil, txtemail, 4, 0, true);
		lblnumero = new JLabel("Número");
		formatarTexto(lblnumero);
		adicionar(colPerfil, lblnumero, 5, 10, true);
		txtnumero = new JTextField();
		formatarCaixa(txtnumero, usuarioLogado.getTelefone());
		adicionar(colPerfil, txtnumero, 6, 0, true);
		JButton btn1 = new JButton();
		formatarBotoes(btn1, "Salvar Alterações");
		btn1.setPreferredSize(new Dimension(200, 35));
		adicionar(colPerfil, btn1, 7, 20, false);
		adicionarEspaco(colPerfil, 99);
		btn1.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				String novoNome = txtnome.getText().trim();
				String novoTelefone = txtnumero.getText().trim();
				if(novoNome.isEmpty()){
					JOptionPane.showMessageDialog(Configuracoes.this, "O nome não pode estar vazio");
					return;
				}
				UsuarioDAO dao = new UsuarioDAO();
				boolean sucesso = dao.atualizarPerfil(usuarioLogado.getId(), novoNome, novoTelefone);
				if(sucesso){
					usuarioLogado.setNome(novoNome);
					usuarioLogado.setTelefone(novoTelefone);
					JOptionPane.showMessageDialog(Configuracoes.this, "Perfil atualizado com sucesso!");
				}else{
					JOptionPane.showMessageDialog(Configuracoes.this, "Erro ao atualizar perfil.", "Erro", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		//----- coluna da segurança
		JPanel colSeguranca = criarColuna("🔒", "Segurança", "Suas informações pessoais");
		colunas.add(colSeguranca);
		JLabel lblSenhaA = new JLabel("Senha Actual");
		formatarTexto(lblSenhaA);
		adicionar(colSeguranca, lblSenhaA, 1, 0, true);
		txtSenhaA = new JPasswordField();
		formatarCaixa(txtSenhaA, "");
		adicionar(colSeguranca, txtSenhaA, 2, 0, true);
		JLabel lblNSenha = new JLabel("Nova Senha");
		formatarTexto(lblNSenha);
		adicionar(colSeguranca, lblNSenha, 3, 10, true);
		txtNSenha = new JPasswordField();
		formatarCaixa(txtNSenha, "");
		adicionar(colSeguranca, txtNSenha, 4, 0, true);
		JButton btn2 = new JButton();
		formatarBotoes(btn2, "Alterar Senha");
		btn2.setPreferredSize(new Dimension(200, 35));
		adicionar(colSeguranca, btn2, 5, 20, false);
		adicionarEspaco(colSeguranca, 99);
		btn2.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				String senhaActual = new String(txtSenhaA.getPassword()).trim();
				String novaSenha = new String(txtNSenha.getPassword()).trim();
				if(senhaActual.isEmpty() || novaSenha.isEmpty()){
					JOptionPane.showMessageDialog(Configuracoes.this, "Preencha os dois campos de senha.");
					return;
				}
				if(novaSenha.length() < 4){
					JOptionPane.showMessageDialog(Configuracoes.this, "A nova senha deve ter pelo menos 4 caracteres.");
					return;
				}
				UsuarioDAO dao = new UsuarioDAO();
				Usuario verificado = dao.autenticar(usuarioLogado.getEmail(), senhaActual);
				if(verificado == null){
					JOptionPane.showMessageDialog(Configuracoes.this, "Senha actual incorrecta.", "Erro", JOptionPane.ERROR_MESSAGE);
					return;
				}
				boolean sucesso = dao.atualizarSenha(usuarioLogado.getId(), novaSenha);
				if(sucesso){
					txtSenhaA.setText("");
					txtNSenha.setText("");
					JOptionPane.showMessageDialog(Configuracoes.this, "Senha alterada com sucesso.");
				}else{
					JOptionPane.showMessageDialog(Configuracoes.this, "Erro ao alterar senha.", "Erro", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
	}
	//cabeçalho de cada coluna (ícone + título + subtítulo), 60 de altura
	private JPanel criarColuna(String icone, String titulo, String subtitulo){
		JPanel coluna = new JPanel(new GridBagLayout());
		coluna.setOpaque(false);
		JLabel lblIcone = new JLabel(icone);
		lblIcone.setForeground(new Color(220, 230, 245));
		lblIcone.setFont(new Font("SansSerif", Font.PLAIN, 30));
		lblIcone.setPreferredSize(new Dimension(30, 30));
		JLabel lblTit = new JLabel(titulo);
		lblTit.setForeground(new Color(220, 230, 245));
		lblTit.setFont(new Font("SansSerif", Font.BOLD, 18));
		lblTit.setAlignmentX(Component.LEFT_ALIGNMENT);
		JLabel lblSub = new JLabel(subtitulo);
		lblSub.setForeground(new Color(100, 130, 170));
		lblSub.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblSub.setAlignmentX(Component.LEFT_ALIGNMENT);
		JPanel textos = new JPanel();
		textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
		textos.setOpaque(false);
		textos.add(lblTit);
		textos.add(lblSub);
		JPanel apoioIcone = new JPanel(new BorderLayout());
		apoioIcone.setOpaque(false);
		apoioIcone.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
		apoioIcone.add(lblIcone, BorderLayout.NORTH);
		JPanel apoioTextos = new JPanel(new BorderLayout());
		apoioTextos.setOpaque(false);
		apoioTextos.setBorder(BorderFactory.createEmptyBorder(12, 0, 0, 0));
		apoioTextos.add(textos, BorderLayout.NORTH);
		JPanel cab = new JPanel(new BorderLayout(10, 0));
		cab.setOpaque(false);
		cab.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
		cab.setPreferredSize(new Dimension(0, 60));
		cab.add(apoioIcone, BorderLayout.WEST);
		cab.add(apoioTextos, BorderLayout.CENTER);
		adicionar(coluna, cab, 0, 0, true);
		return coluna;
	}
	//coloca um componente numa linha da coluna (margem de 20 nos dois lados)
	private void adicionar(JPanel coluna, Component c, int linha, int margemTopo, boolean esticar){
		GridBagConstraints g = new GridBagConstraints();
		g.gridx = 0;
		g.gridy = linha;
		g.weightx = 1;
		g.anchor = GridBagConstraints.NORTHWEST;
		g.fill = esticar ? GridBagConstraints.HORIZONTAL : GridBagConstraints.NONE;
		g.insets = new Insets(margemTopo, 20, 0, 20);
		coluna.add(c, g);
	}
	//empurra tudo para o topo da coluna
	private void adicionarEspaco(JPanel coluna, int linha){
		GridBagConstraints g = new GridBagConstraints();
		g.gridx = 0;
		g.gridy = linha;
		g.weighty = 1;
		JPanel espaco = new JPanel();
		espaco.setOpaque(false);
		coluna.add(espaco, g);
	}
	public void formatarBotoes(JButton btn, String titulo){
		btn.setText(titulo);
		btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setBackground(new Color(21, 101, 192));
        btn.setForeground(Color.WHITE);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(200, 36));
	}
	private void formatarCaixa(JTextField txt, String nomeActual){
		txt.setText(nomeActual);
		txt.setPreferredSize(new Dimension(360, 30));
		txt.setBackground(new Color(24, 32, 50));
        txt.setForeground(new Color(220, 230, 245));
        txt.setCaretColor(new Color(220, 230, 245));
        txt.setFont(new Font("SansSerif", Font.PLAIN, 12));
        txt.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(30, 45, 75), 1, true), 
			BorderFactory.createEmptyBorder(7, 10, 7, 10))
		);
	}
	private void formatarTexto(JLabel lbl){
		lbl.setPreferredSize(new Dimension(100, 20));
		lbl.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lbl.setForeground(new Color(100, 130, 170));
	}
}
class DashboardTecnico extends JFrame{
	PainelGrafico1 painelGrafico;
	DashboardHome dashboard1;
	Tickets tickets2;
	MeusTickets meusTickets3;
	Clientes clientes4;
	Configuracoes configuracoes5;
	private Usuario usuarioLogado;
	private Timer timerAtualizacao;
	PainelCentral painelCentral;
	public DashboardTecnico(Usuario usuario){
		super("HyperDesk - Técnico: "+usuario.getNome());
		usuarioLogado = usuario;
		GerenciadorPresenca.iniciarRecepcao();
		GerenciadorPresenca.iniciarEmissao(usuarioLogado.getEmail());
		//1000x600 continua a ser o tamanho de partida (e o mínimo); daí para cima tudo acompanha a janela
		JPanel painelPrincipal = new JPanel(new BorderLayout());
		add(painelPrincipal);
		painelPrincipal.setBackground(Color.black);
		painelPrincipal.setPreferredSize(new Dimension(1000, 600));
		PainelCabecalho painelHeader = new PainelCabecalho(usuarioLogado);
		painelCentral = new PainelCentral();
		PainelBarraLateral painelSideBar = new PainelBarraLateral(painelCentral);
		painelPrincipal.add(painelSideBar, BorderLayout.WEST);
		JPanel painelDireito = new JPanel(new BorderLayout());
		painelDireito.setOpaque(false);
		painelDireito.add(painelHeader, BorderLayout.NORTH);
		painelDireito.add(painelCentral, BorderLayout.CENTER);
		painelPrincipal.add(painelDireito, BorderLayout.CENTER);
		dashboard1 = new DashboardHome(usuario);
		tickets2 = new Tickets(usuario);
		meusTickets3 = new MeusTickets(usuario);
		clientes4 = new Clientes(usuarioLogado);
		configuracoes5 = new Configuracoes(usuario);
		painelCentral.add(dashboard1, "dashboard");
		painelCentral.add(tickets2, "tickets");
		painelCentral.add(meusTickets3, "meusTickets");
		painelCentral.add(clientes4, "clientes");
		painelCentral.add(configuracoes5, "configuracoes");
		painelCentral.layout.show(painelCentral, "dashboard");
		timerAtualizacao = new Timer(30_000, e -> {
			painelGrafico = new PainelGrafico1(usuario.getId());
			painelGrafico.carregarTickets(usuario.getId());
			dashboard1.carregarContadores();
			tickets2.carregarDados();				
			meusTickets3.carregarDados();
			clientes4.carregarTabela();
		});
		timerAtualizacao.setInitialDelay(0);
		timerAtualizacao.start();
		addWindowListener(new WindowAdapter(){
			@Override
			public void windowClosing(WindowEvent e){
				timerAtualizacao.stop();
			}
		});
		initialize();
	}
	private void initialize(){
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setResizable(true);	//activa o botão maximizar/restaurar
		pack();
		setMinimumSize(getSize());	//não deixa encolher abaixo do tamanho original
		setLocationRelativeTo(null);
		setVisible(true);
	}
}