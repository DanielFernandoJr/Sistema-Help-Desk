import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class PainelEsquerdo extends JPanel{
	public PainelEsquerdo(){
		setSize(400, 500);
		setLayout(null);
		setBackground(new Color(11, 22, 30));
	}
}
class PainelLogin extends JPanel{
	// JLabel lblLogin, lblEmail, lblSenha;
	JTextField txtEmail;
	JPasswordField txtPassword;
	JButton btnLogin, btnEsqueciSenha;
	public PainelLogin(){
		setBackground(new Color(11, 22, 40));
		setLayout(null);
		// setBorder(BorderFactory.createLineBorder(Color.RED));
		
		//LABELS
		JLabel lblAcesse = new JLabel("Acesse sua Conta");
		JLabel lblEntre = new JLabel("Entre no sistema de suporte");
		lblAcesse.setFont(new Font("Lucida Console", Font.PLAIN, 30));
		// lblAcesse.setFont(new Font("Arial", Font.PLAIN, 30));
		Color corTexto = new Color(74, 111, 165);
		lblAcesse.setForeground(new Color(227, 242, 253));
		lblEntre.setForeground(new Color(74, 111, 165));
		add(lblAcesse);
		add(lblEntre);
		lblAcesse.setBounds(35, 45+15, 300, 20);
		lblEntre.setBounds(35, 75+15, 300, 20);
		//LABEL EMAIL
		JLabel lblEmail = new JLabel("E-MAIL");
		lblEmail.setForeground(corTexto);
		add(lblEmail);
		lblEmail.setBounds(35, 120+15, 100, 30);
		//TEXTFIELD
		txtEmail = new JTextField("nome@email.com");
		txtEmail.setBackground(new Color(13, 31, 60));
		txtEmail.setForeground(new Color(122, 163, 212));
		txtEmail.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(26, 58, 110), 1, true),
			BorderFactory.createEmptyBorder(8, 12, 8, 12)
		));
		add(txtEmail);
		txtEmail.setBounds(35, 150+15, 310, 40);
		txtEmail.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				txtPassword.requestFocus();
			}
		});
		//LABEL PASSOWRD
		JLabel lblSenha = new JLabel("SENHA");
		lblSenha.setForeground(corTexto);
		add(lblSenha);
		lblSenha.setBounds(35, 210, 100, 30);
		
		//PASSWORD FIELD
		txtPassword = new JPasswordField("com");
		txtPassword.setBackground(new Color(13, 31, 60));
		txtPassword.setForeground(new Color(122, 163, 212));
		txtPassword.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(26, 58, 110), 1, true),
			BorderFactory.createEmptyBorder(8, 12, 8, 12)
		));
		add(txtPassword);
		txtPassword.setBounds(35, 240, 310, 40);
		txtPassword.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				btnLogin.requestFocus();
				btnLogin.doClick();
			}
		});
		//BOTAO ESQUECI A SENHA
		btnEsqueciSenha = new JButton("Esqueci a Senha");
		btnEsqueciSenha.setBorderPainted(false);
        btnEsqueciSenha.setFocusPainted(false);
		btnEsqueciSenha.setForeground(new Color(74, 111, 165));
        btnEsqueciSenha.setBackground(new Color(11, 22, 40));
		btnEsqueciSenha.setFont(new Font("SansSerif", Font.PLAIN, 11));
		add(btnEsqueciSenha);
		btnEsqueciSenha.setBounds(/*215*/238, 285, 130, 11);
		btnEsqueciSenha.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				JOptionPane.showMessageDialog(null, "Recurso em Desenvolvimento");
			}
		});
		
		//BOTAO ENTRAR NO SISTEMA
		btnLogin = new JButton("Entrar no Sistema");
		btnLogin.setBorderPainted(false);
		btnLogin.setFocusPainted(false);
		btnLogin.setBackground(new Color(21, 101, 192));
		btnLogin.setForeground(Color.white);
		add(btnLogin);
		btnLogin.setBounds(35, 350-10, 310, 50); //380, 430
		btnLogin.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				System.out.println("TENTAR ENTRAR");
			}
		});
	}
}
class PainelRegistro extends JPanel{
	JTextField txtNome, txtEmail, txtTelefone;
	JPasswordField txtPassword;
	JComboBox cbDepartamento;
	JButton btnCadastrar;
	public PainelRegistro(){
		setBackground(new Color(11, 22, 40));
		setLayout(null);
		// setBorder(BorderFactory.createLineBorder(Color.RED));
		
		//LABEL DO CABECALHO
		JLabel lblCrie = new JLabel("Crie sua Conta");
		JLabel lblPreencha = new JLabel("Preencha os dados para se registrar");
		lblCrie.setFont(new Font("Lucida Console", Font.PLAIN, 30));
		// lblCrie.setFont(new Font("Arial", Font.PLAIN, 30));
		Color corTexto = new Color(74, 111, 165);
		lblCrie.setForeground(new Color(227, 242, 253));
		lblPreencha.setForeground(new Color(74, 111, 165));
		add(lblCrie);
		add(lblPreencha);
		lblCrie.setBounds(35, 10, 300, 20);
		lblPreencha.setBounds(35, 30, 300, 20);
		
		//FORMULARIO
		//NOME, EMAIL, SENHA, TELEFONE, DEPARTAMENTO
		JLabel lblNome = new JLabel("NOME:");
		lblNome.setForeground(corTexto);
		add(lblNome);
		lblNome.setBounds(35, 60, 100, 10);
		txtNome = new JTextField("Nome");
		formatarCampos(txtNome);
		formatarCampos2(txtNome);
		add(txtNome);
		txtNome.setBounds(35, 75, 310, 40);
		txtNome.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				txtEmail.requestFocus();
			}
		});
		JLabel lblEmail = new JLabel("E-MAIL:");
		lblEmail.setForeground(corTexto);
		add(lblEmail);
		lblEmail.setBounds(35, 130, 100, 10);
		txtEmail = new JTextField("nome@email.com");
		formatarCampos(txtEmail);
		formatarCampos2(txtEmail);
		add(txtEmail);
		txtEmail.setBounds(35, 145, 310, 40);
		txtEmail.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				txtPassword.requestFocus();
			}
		});
		JLabel lblSenha = new JLabel("SENHA:");
		lblSenha.setForeground(corTexto);
		add(lblSenha);
		lblSenha.setBounds(35, 190, 100, 10);
		txtPassword = new JPasswordField("****");
		formatarCampos(txtPassword);
		txtPassword.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(26, 58, 110), 1, true),
			BorderFactory.createEmptyBorder(8, 12, 8, 12)
		));
		add(txtPassword);
		txtPassword.setBounds(35, 205, 310, 40);
		txtPassword.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				txtTelefone.requestFocus();
			}
		});
		JLabel lblTelefone = new JLabel("TELEFONE:");
		lblTelefone.setForeground(corTexto);
		add(lblTelefone);
		lblTelefone.setBounds(35, 250, 100, 10);
		txtTelefone = new JTextField("+258841234567");
		formatarCampos(txtTelefone);
		formatarCampos2(txtTelefone);
		add(txtTelefone);
		txtTelefone.setBounds(35, 265, 310, 40);
		txtTelefone.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				cbDepartamento.requestFocus();
			}
		});
		JLabel lblDepartamento = new JLabel("DEPARTAMENTO:");
		lblDepartamento.setForeground(corTexto);
		add(lblDepartamento);
		lblDepartamento.setBounds(35, 310, 100, 10);
		String[] departamentos = {
			"Departamento",
			"ADMINISTRATIVO",
			"FINANCEIRO",
			"RECURSOS HUMANOS",
			"TECNOLOGIAS DE INFORMAÇÃO",
			"MARKETING",
			"PRODUÇÃO",
			"LOGÍSTICA",
			"COMERCIAL",
			"JURÍDICO",
			"COMPRAS"
		};
		cbDepartamento = new JComboBox<>(departamentos);
		formatarCampos(cbDepartamento);
		cbDepartamento.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(26, 58, 110), 1, true),
			BorderFactory.createEmptyBorder(8, 12, 8, 12)
		));
		/*cbDepartamento.setRenderer(new DefaultListCellRenderer(){
			@Override
			public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus){
				super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
				if(index == 0){
					setForeground(Color.RED);
				}else if(isSelected){
					setBackground(new Color(13, 31, 60));
				}
				return this;
			}
		});*/
		add(cbDepartamento);
		cbDepartamento.setBounds(35, 325, 310, 40);
		
		
		//BOTAO CADASTRAR
		btnCadastrar = new JButton("Criar Conta");
		btnCadastrar.setBorderPainted(false);
		btnCadastrar.setFocusPainted(false);
		btnCadastrar.setBackground(new Color(21, 101, 192));
		btnCadastrar.setForeground(Color.white);
		add(btnCadastrar);
		btnCadastrar.setBounds(35, 385, 310, 40);
		btnCadastrar.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				System.out.println("CADASTRO");
			}
		});
	}
	private void formatarCampos(Component c){
		c.setBackground(new Color(13, 31, 60));
		c.setForeground(new Color(122, 163, 212));
	}
	private void formatarCampos2(JTextField c1){
		c1.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(26, 58, 110), 1, true),
			BorderFactory.createEmptyBorder(8, 12, 8, 12)
		));
	}
}
class PainelDireito extends JPanel implements ActionListener{
	//Swing e AWT
	JPanel pnBotao, pnConteudo;
	JButton btnEntrar, btnRegistrar;
	PainelLogin pnLogin;/* = new PainelLogin();*/
	PainelRegistro pnRegistro;/* = new PainelRegistro();*/
	//Outras variaveis
	boolean telaDeLogin = true;
	Color corBotaoPadrao = new Color(13, 31, 60);
	Color corBotaoClicado = new Color(21, 101, 192);
	Color corLetrasBotaoPadrao = new Color(74, 111, 165);
	
	public PainelDireito(){
		setSize(500, 500);
		setLayout(null);
		setBackground(new Color(11, 22, 40));
		
		//PAINEL DOS BOTOES
		pnBotao = new JPanel();
		pnBotao.setBackground(new Color(13, 31, 60));
		pnBotao.setLayout(null);
		add(pnBotao);
		pnBotao.setBounds(70, 10, 260, 50);
		//BOTAO ENTRAR
		btnEntrar = new JButton("ENTRAR");
		btnEntrar.setBorderPainted(false);
		btnEntrar.setFocusPainted(false);
		btnEntrar.setBackground(corBotaoClicado);
		btnEntrar.setForeground(Color.white);
		pnBotao.add(btnEntrar);
		btnEntrar.setBounds(5, 5, 125, 40);
		btnEntrar.addActionListener(this);
		//BOTAO REGISTRAR
		btnRegistrar = new JButton("REGISTRAR");
		btnRegistrar.setBorderPainted(false);
		btnRegistrar.setFocusPainted(false);
		btnRegistrar.setBackground(corBotaoPadrao);
		btnRegistrar.setForeground(corLetrasBotaoPadrao);
		pnBotao.add(btnRegistrar);
		btnRegistrar.setBounds(135, 5, 125, 40);
		btnRegistrar.addActionListener(this);
		
		//PAINEL DO CONTEUDO
		pnLogin = new PainelLogin();
		add(pnLogin);
		pnLogin.setBounds(10, 60, 380, 430);
		pnRegistro = new PainelRegistro();
		/*add(pnRegistro);
		pnRegistro.setBounds(10, 60, 380, 430);*/
	}
	@Override
	protected void paintComponent(Graphics g){
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		g2.setColor(Color.white);
		// g.fillRect(20, 20, 40, 40);
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == btnEntrar){
			System.out.println("ENTRAR");
			if(!telaDeLogin){
				remove(pnRegistro);
				add(pnLogin);
				pnLogin.setBounds(10, 60, 380, 430);
				btnEntrar.setBackground(corBotaoClicado);
				btnEntrar.setForeground(Color.white);
				btnRegistrar.setBackground(corBotaoPadrao);
				btnRegistrar.setForeground(corLetrasBotaoPadrao);
				telaDeLogin = true;
				revalidate();
				repaint();
			}
		}
		if(e.getSource() == btnRegistrar){
			System.out.println("REGISTRAR");
			if(telaDeLogin){
				// removeAll();	//Remove todos os componentes do Container
				remove(pnLogin);
				add(pnRegistro);
				pnRegistro.setBounds(10, 60, 380, 430);
				btnEntrar.setBackground(corBotaoPadrao);
				btnEntrar.setForeground(corLetrasBotaoPadrao);
				btnRegistrar.setBackground(corBotaoClicado);
				btnRegistrar.setForeground(Color.white);
				telaDeLogin = false;
				revalidate();
				repaint();
			}
		}
	}
}

class Login extends JFrame{
	PainelEsquerdo pnEsquerdo;
	PainelDireito pnDireito;
	
	public Login(){
		super("Hello");
		initialize();
		
		JPanel painelPrincipal = new JPanel();
		add(painelPrincipal);
		painelPrincipal.setBackground(Color.black);
		painelPrincipal.setPreferredSize(new Dimension(900, 500));
		painelPrincipal.setLayout(null);
		pack();	//Usado para que o Frame ajuste ao tamanho do Painel
		
		pnEsquerdo = new PainelEsquerdo();
		painelPrincipal.add(pnEsquerdo);
		pnEsquerdo.setBounds(0, 0, 500, 500);
		pnDireito = new PainelDireito();
		painelPrincipal.add(pnDireito);
		pnDireito.setBounds(500, 0, 400, 500);
	}
	private void initialize(){
		setSize(900, 540);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);
		// setLayout(new FlowLayout());
		setVisible(true);
	}
	public static void main(String[] a){
		Login run = new Login();
		
	}
}