import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.imageio.*;
import java.io.*;
import java.awt.image.*;
import java.sql.*;

class PainelTentarConectar extends JPanel{
	JLabel lblTexto;
	public PainelTentarConectar(){
		setLayout(null);
		setBackground(new Color(9, 17, 30));
		lblTexto = new JLabel("Verificando...");
		lblTexto.setFont(new Font("SansSerif", Font.BOLD, 12));
		lblTexto.setForeground(Color.orange);
		add(lblTexto);
		lblTexto.setBounds(5, 0, 550, 20);
		
	}
	public void atualizarStatus(boolean conectado){
		if(conectado){
			lblTexto.setText("Conectado");
			lblTexto.setForeground(Color.green.darker());
			repaint();
		}else{
			lblTexto.setText("Desconectado");
			lblTexto.setForeground(Color.red);
			repaint();
		}
	}
}
class MonitorBD implements Runnable{
	PainelTentarConectar painel;
	public MonitorBD(PainelTentarConectar painel){
		this.painel = painel;
	}
	@Override
	public void run(){
		while(true){
			try{
				boolean conectado;
				if(Conexao.getConnection() != null){
					conectado = true;
				}else{
					conectado = false;
				}
				painel.atualizarStatus(conectado);
				Thread.sleep(5000);
			}catch(Exception e){
				break;
			}
		}
	}
}
class PainelLogotipo extends JPanel{
	private BufferedImage imagem;
	public PainelLogotipo(){
		try{
			imagem = ImageIO.read(new File("imagem.png"));
		}catch(IOException e){
			e.printStackTrace();
			System.out.println("ERRO AO CARREGAR IMAGEM: "+e.getMessage());
		}
		setBackground(new Color(9, 17, 30));
	}
	@Override
	protected void paintComponent(Graphics g){
		super.paintComponent(g);
		g.drawImage(imagem, 0, 87, 350, 75, null);
	}
}
class PainelEsquerdo extends JPanel{
	public PainelEsquerdo(){
		setSize(500, 500);
		setLayout(null);
		setBackground(new Color(9, 17, 30));
		PainelLogotipo painelLogotipo = new PainelLogotipo();
		add(painelLogotipo);
		painelLogotipo.setBounds(75, 125, 350, 155);
		JLabel slogan = new JLabel("Gestão Inteligente de Suporte");
		slogan.setFont(new Font("Arial", Font.BOLD, 20));
		slogan.setForeground(new Color(227, 242, 253));
		add(slogan);
		slogan.setBounds(110, 285, 300, 30);
		PainelTentarConectar painelConexao = new PainelTentarConectar();
		add(painelConexao);
		painelConexao.setBounds(5, 475, 85, 20);
		Thread monitor = new Thread(new MonitorBD(painelConexao));
		monitor.start();
	}
}
class PainelLogin extends JPanel{
	JTextField txtEmail;
	JPasswordField txtPassword;
	JButton btnLogin, btnEsqueciSenha;
	public PainelLogin(){
		setBackground(new Color(11, 22, 40));
		setLayout(null);
		JLabel lblAcesse = new JLabel("Acesse sua Conta");
		JLabel lblEntre = new JLabel("Entre no sistema de suporte");
		lblAcesse.setFont(new Font("Lucida Console", Font.PLAIN, 30));
		Color corTexto = new Color(74, 111, 165);
		lblAcesse.setForeground(new Color(227, 242, 253));
		lblEntre.setForeground(new Color(74, 111, 165));
		add(lblAcesse);
		add(lblEntre);
		lblAcesse.setBounds(35, 45+15, 300, 20);
		lblEntre.setBounds(35, 75+15, 300, 20);
		JLabel lblEmail = new JLabel("E-MAIL");
		lblEmail.setForeground(corTexto);
		add(lblEmail);
		lblEmail.setBounds(35, 120+15, 100, 30);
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
		txtEmail.addFocusListener(new FocusListener(){
			@Override
			public void focusGained(FocusEvent e){
				if(txtEmail.getText().equals("") || txtEmail.getText().equals("nome@email.com")){
					txtEmail.setText("");					
				}
			}
			public void focusLost(FocusEvent e){
				if(txtEmail.getText().equals("")){
					txtEmail.setText("nome@email.com");					
				}
			}
		});
		JLabel lblSenha = new JLabel("SENHA");
		lblSenha.setForeground(corTexto);
		add(lblSenha);
		lblSenha.setBounds(35, 210, 100, 30);
		txtPassword = new JPasswordField("][-0");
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
		txtPassword.addFocusListener(new FocusListener(){
			@Override
			public void focusGained(FocusEvent e){
				char[] senha = txtPassword.getPassword();
				String password = String.valueOf(senha);
				if(password.equals("") || password.equals("][-0")){
					txtPassword.setText("");					
				}
			}
			public void focusLost(FocusEvent e){
				char[] senha = txtPassword.getPassword();
				String password = String.valueOf(senha);
				if(password.equals("")){
					txtPassword.setText("][-0");					
				}
			}
		});
		btnEsqueciSenha = new JButton("Esqueci a Senha");
		btnEsqueciSenha.setBorderPainted(false);
        btnEsqueciSenha.setFocusPainted(false);
		btnEsqueciSenha.setForeground(new Color(74, 111, 165));
        btnEsqueciSenha.setBackground(new Color(11, 22, 40));
		btnEsqueciSenha.setFont(new Font("SansSerif", Font.PLAIN, 11));
		add(btnEsqueciSenha);
		btnEsqueciSenha.setBounds(238, 285, 130, 11);
		btnEsqueciSenha.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				JOptionPane.showMessageDialog(null, "Entre em contacto com o Administrador.");
			}
		});
		btnLogin = new JButton("Entrar no Sistema");
		btnLogin.setBorderPainted(false);
		btnLogin.setFocusPainted(false);
		btnLogin.setBackground(new Color(21, 101, 192));
		btnLogin.setForeground(Color.white);
		add(btnLogin);
		btnLogin.setBounds(35, 350-10, 310, 50);
		btnLogin.addActionListener(new ActionListener(){
			@Override
			public void actionPerformed(ActionEvent e){
				String email = txtEmail.getText().trim();
				String password = new String(txtPassword.getPassword());
				if(email.isEmpty() || password.isEmpty() || email.equals("nome@email.com") || password.equals("][-0")){
					JOptionPane.showMessageDialog(PainelLogin.this, "Preencha todos os campos");
					return;
				}
				UsuarioDAO usuarioDAO = new UsuarioDAO();
				Usuario usuario = usuarioDAO.autenticar(email, password);
				if(usuario == null){
					JOptionPane.showMessageDialog(PainelLogin.this, "Email ou senha incorrectos. Contacte o Administrador!");
				}else{
					Window janela = SwingUtilities.getWindowAncestor(PainelLogin.this);
					if(usuario.getTipo() == Tipo.TECNICO){
						janela.dispose();
						JOptionPane.showMessageDialog(janela, "Bem vindo ao sistema, "+usuario.getNome(), "HYPERDESK", JOptionPane.INFORMATION_MESSAGE);
						new DashboardTecnico(usuario);
					}else if(usuario.getTipo() == Tipo.CLIENTE){
						janela.dispose();
						JOptionPane.showMessageDialog(janela, "Bem vindo ao sistema, "+usuario.getNome(), "HYPERDESK", JOptionPane.INFORMATION_MESSAGE);
						new DashboardCliente(usuario);
					}else if(usuario.getTipo() == Tipo.ADMIN){
						JOptionPane.showMessageDialog(janela, "Administrador não permitido!");
						return;
					}
				}
				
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
		JLabel lblCrie = new JLabel("Crie sua Conta");
		JLabel lblPreencha = new JLabel("Preencha os dados para se registrar");
		lblCrie.setFont(new Font("Lucida Console", Font.PLAIN, 30));
		Color corTexto = new Color(74, 111, 165);
		lblCrie.setForeground(new Color(227, 242, 253));
		lblPreencha.setForeground(new Color(74, 111, 165));
		add(lblCrie);
		add(lblPreencha);
		lblCrie.setBounds(35, 10, 300, 30);
		lblPreencha.setBounds(35, 30, 300, 20);
		JLabel lblNome = new JLabel("NOME:");
		lblNome.setForeground(corTexto);
		add(lblNome);
		lblNome.setBounds(35, 60, 100, 10);
		txtNome = new JTextField();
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
		txtEmail = new JTextField();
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
		txtPassword = new JPasswordField();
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
		txtTelefone = new JTextField();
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
		cbDepartamento = new JComboBox<>(Departamento.values());
		formatarCampos(cbDepartamento);
		cbDepartamento.setBorder(BorderFactory.createCompoundBorder(
			BorderFactory.createLineBorder(new Color(26, 58, 110), 1, true),
			BorderFactory.createEmptyBorder(8, 12, 8, 12)
		));
		add(cbDepartamento);
		cbDepartamento.setBounds(35, 325, 310, 40);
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
				String nome = txtNome.getText().trim();
				String email = txtEmail.getText().trim();
				String senha = new String(txtPassword.getPassword());
				String telefone = "";
				String departamento = cbDepartamento.getSelectedItem().toString();
				if(nome.isEmpty() || email.isEmpty() || senha.isEmpty()){
					JOptionPane.showMessageDialog(PainelRegistro.this, "Nome, email e senha são campos obrigatórios.");
					return;					
				}
				if(!txtTelefone.getText().isEmpty()){
					try{
						int nr = Integer.parseInt(txtTelefone.getText().trim());
						telefone = txtTelefone.getText().trim();
					}catch(Exception erro){
						JOptionPane.showMessageDialog(PainelRegistro.this, "Telefone inválido!");
						return;
					}					
				}
				Usuario novoUsuario = new Usuario();
				novoUsuario.setNome(nome);
				novoUsuario.setEmail(email);
				novoUsuario.setSenha(senha);
				novoUsuario.setTipo(Tipo.CLIENTE);
				novoUsuario.setTelefone(telefone);
				Departamento depSelecionado = (Departamento) cbDepartamento.getSelectedItem();
				novoUsuario.setDepartamento(depSelecionado);
				UsuarioDAO usuarioDAO = new UsuarioDAO();

				if(usuarioDAO.inserir(novoUsuario)){
					JOptionPane.showMessageDialog(PainelRegistro.this, "Conta criada com sucesso! Faça o login.");
					limpar();
				}else{
					JOptionPane.showMessageDialog(PainelRegistro.this, "Erro ao criar conta! Email já em uso.");
				}
			}
		});
	}
	private void limpar(){
		txtNome.setText("");
		txtEmail.setText("");
		txtPassword.setText("");
		txtTelefone.setText("");
		cbDepartamento.setSelectedIndex(0);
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
	JPanel pnBotao, pnConteudo;
	JButton btnEntrar, btnRegistrar;
	PainelLogin pnLogin;
	PainelRegistro pnRegistro;
	JPanel painelCardLayout;
	CardLayout layout;
	boolean telaDeLogin = true;
	Color corBotaoPadrao = new Color(13, 31, 60);
	Color corBotaoClicado = new Color(21, 101, 192);
	Color corLetrasBotaoPadrao = new Color(74, 111, 165);
	public PainelDireito(){
		setSize(500, 500);
		setLayout(null);
		setBackground(new Color(11, 22, 40));
		pnBotao = new JPanel();
		pnBotao.setBackground(new Color(13, 31, 60));
		pnBotao.setLayout(null);
		add(pnBotao);
		pnBotao.setBounds(70, 10, 260, 50);
		btnEntrar = new JButton("ENTRAR");
		btnEntrar.setBorderPainted(false);
		btnEntrar.setFocusPainted(false);
		btnEntrar.setBackground(corBotaoClicado);
		btnEntrar.setForeground(Color.white);
		pnBotao.add(btnEntrar);
		btnEntrar.setBounds(5, 5, 125, 40);
		btnEntrar.addActionListener(this);
		btnRegistrar = new JButton("REGISTRAR");
		btnRegistrar.setBorderPainted(false);
		btnRegistrar.setFocusPainted(false);
		btnRegistrar.setBackground(corBotaoPadrao);
		btnRegistrar.setForeground(corLetrasBotaoPadrao);
		pnBotao.add(btnRegistrar);
		btnRegistrar.setBounds(130, 5, 125, 40);
		btnRegistrar.addActionListener(this);
		pnLogin = new PainelLogin();
		pnLogin.setBounds(0, 0, 380, 430);
		pnRegistro = new PainelRegistro();
		pnLogin.setBounds(0, 0, 380, 430);
		painelCardLayout = new JPanel();
		layout = new CardLayout();
		painelCardLayout.setLayout(layout);
		add(painelCardLayout);
		painelCardLayout.setBounds(10, 60, 380, 430);
		painelCardLayout.add(pnLogin, "login");
		painelCardLayout.add(pnRegistro, "registro");
		layout.show(painelCardLayout, "login");
	}
	private void formatarBotao(JButton botao, boolean estaClicado){
		if(estaClicado){
			botao.setBackground(corBotaoClicado);
			botao.setForeground(Color.white);
		}else{
			botao.setBackground(corBotaoPadrao);
			botao.setForeground(corLetrasBotaoPadrao);
		}
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == btnEntrar){
			layout.show(painelCardLayout, "login");
			formatarBotao(btnEntrar, true);
			formatarBotao(btnRegistrar, false);
		}
		if(e.getSource() == btnRegistrar){
			layout.show(painelCardLayout, "registro");
			formatarBotao(btnRegistrar, true);
			formatarBotao(btnEntrar, false);
		}
	}
}
class Login extends JFrame{
	PainelEsquerdo pnEsquerdo;
	PainelDireito pnDireito;
	JPanel painelPrincipal;
	public Login(){
		super("Bem - Vindo");
		initialize();
		painelPrincipal = new JPanel();
		add(painelPrincipal);
		painelPrincipal.setBackground(Color.black);
		painelPrincipal.setPreferredSize(new Dimension(900, 500));
		painelPrincipal.setLayout(null);
		pack();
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
		setVisible(true);
	}
	public static void main(String[] a){
		Login run = new Login();
	}
}