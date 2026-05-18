import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class TelaLogin extends JFrame {

    // Cores do sistema
    private static final Color COR_FUNDO      = new Color(245, 240, 232);
    private static final Color COR_CARD       = new Color(254, 252, 248);
    private static final Color COR_PRIMARIA   = new Color(44,  44,  44);
    private static final Color COR_CAMPO      = new Color(245, 240, 232);
    private static final Color COR_BORDA      = new Color(232, 224, 212);
    private static final Color COR_TEXTO_LEVE = new Color(160, 144, 128);

    private JPanel painelCampos;
    private boolean modoLogin = true;

    public TelaLogin() {
        setTitle("DeskOS — HelpDesk");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 520);
        setLocationRelativeTo(null);
        setResizable(false);

        // Painel principal com fundo
        JPanel painelPrincipal = new JPanel(new GridBagLayout());
        painelPrincipal.setBackground(COR_FUNDO);
        add(painelPrincipal);

        // Card central
        JPanel card = criarCard();
        painelPrincipal.add(card);

        setVisible(true);
    }

    private JPanel criarCard() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(COR_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COR_BORDA, 1, true),
            new EmptyBorder(36, 36, 32, 36)
        ));
        card.setPreferredSize(new Dimension(360, 460));

        // Logo
        card.add(criarLogo());
        card.add(Box.createVerticalStrut(16));

        // Abas Login / Registrar
        card.add(criarAbas());
        card.add(Box.createVerticalStrut(20));

        // Painel de campos (troca conforme a aba)
        painelCampos = new JPanel();
        painelCampos.setLayout(new BoxLayout(painelCampos, BoxLayout.Y_AXIS));
        painelCampos.setBackground(COR_CARD);
        card.add(painelCampos);

        carregarCamposLogin();

        return card;
    }

    private JPanel criarLogo() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painel.setBackground(COR_CARD);

        JLabel logo = new JLabel("⬡  DeskOS");
        logo.setFont(new Font("Serif", Font.BOLD, 18));
        logo.setForeground(COR_CARD);
        logo.setOpaque(true);
        logo.setBackground(COR_PRIMARIA);
        logo.setBorder(new EmptyBorder(8, 16, 8, 16));

        painel.add(logo);
        return painel;
    }

    private JPanel criarAbas() {
        JPanel painel = new JPanel(new GridLayout(1, 2, 4, 0));
        painel.setBackground(new Color(238, 233, 224));
        painel.setBorder(new EmptyBorder(4, 4, 4, 4));
        painel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        JButton btnLogin     = criarBotaoAba("Entrar",     true);
        JButton btnRegistrar = criarBotaoAba("Registrar",  false);

        btnLogin.addActionListener(e -> {
            if (!modoLogin) {
                modoLogin = true;
                btnLogin.setBackground(COR_CARD);
                btnLogin.setForeground(COR_PRIMARIA);
                btnRegistrar.setBackground(new Color(238, 233, 224));
                btnRegistrar.setForeground(COR_TEXTO_LEVE);
                carregarCamposLogin();
                revalidate();
                repaint();
            }
        });

        btnRegistrar.addActionListener(e -> {
            if (modoLogin) {
                modoLogin = false;
                btnRegistrar.setBackground(COR_CARD);
                btnRegistrar.setForeground(COR_PRIMARIA);
                btnLogin.setBackground(new Color(238, 233, 224));
                btnLogin.setForeground(COR_TEXTO_LEVE);
                carregarCamposRegistro();
                revalidate();
                repaint();
            }
        });

        painel.add(btnLogin);
        painel.add(btnRegistrar);
        return painel;
    }

    private JButton criarBotaoAba(String texto, boolean ativo) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        if (ativo) {
            btn.setBackground(COR_CARD);
            btn.setForeground(COR_PRIMARIA);
        } else {
            btn.setBackground(new Color(238, 233, 224));
            btn.setForeground(COR_TEXTO_LEVE);
        }
        return btn;
    }

    private void carregarCamposLogin() {
        painelCampos.removeAll();
        setSize(420, 480);

        painelCampos.add(criarTitulo("Acesse sua conta", "Entre no sistema de suporte"));
        painelCampos.add(Box.createVerticalStrut(16));
        painelCampos.add(criarRotulo("E-mail"));
        painelCampos.add(Box.createVerticalStrut(4));
        painelCampos.add(criarCampoTexto("seu@email.com", false));
        painelCampos.add(Box.createVerticalStrut(12));
        painelCampos.add(criarRotulo("Senha"));
        painelCampos.add(Box.createVerticalStrut(4));
        painelCampos.add(criarCampoTexto("••••••••", true));
        painelCampos.add(Box.createVerticalStrut(6));
        painelCampos.add(criarLinkEsqueci());
        painelCampos.add(Box.createVerticalStrut(16));
        painelCampos.add(criarBotaoPrincipal("Entrar no sistema"));

        painelCampos.revalidate();
        painelCampos.repaint();
    }

    private void carregarCamposRegistro() {
        painelCampos.removeAll();
        setSize(420, 620);
        setLocationRelativeTo(null);

        painelCampos.add(criarTitulo("Crie sua conta", "Preencha os dados para se registrar"));
        painelCampos.add(Box.createVerticalStrut(14));
        painelCampos.add(criarRotulo("Nome completo"));
        painelCampos.add(Box.createVerticalStrut(4));
        painelCampos.add(criarCampoTexto("Ex: Ana Souza", false));
        painelCampos.add(Box.createVerticalStrut(10));
        painelCampos.add(criarRotulo("E-mail"));
        painelCampos.add(Box.createVerticalStrut(4));
        painelCampos.add(criarCampoTexto("seu@email.com", false));
        painelCampos.add(Box.createVerticalStrut(10));
        painelCampos.add(criarRotulo("Setor"));
        painelCampos.add(Box.createVerticalStrut(4));
        painelCampos.add(criarComboSetor());
        painelCampos.add(Box.createVerticalStrut(10));
        painelCampos.add(criarRotulo("Senha"));
        painelCampos.add(Box.createVerticalStrut(4));
        painelCampos.add(criarCampoTexto("••••••••", true));
        painelCampos.add(Box.createVerticalStrut(10));
        painelCampos.add(criarRotulo("Confirmar senha"));
        painelCampos.add(Box.createVerticalStrut(4));
        painelCampos.add(criarCampoTexto("••••••••", true));
        painelCampos.add(Box.createVerticalStrut(16));
        painelCampos.add(criarBotaoPrincipal("Criar conta"));

        painelCampos.revalidate();
        painelCampos.repaint();
    }

    private JPanel criarTitulo(String titulo, String subtitulo) {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBackground(COR_CARD);
        painel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 20));
        lblTitulo.setForeground(COR_PRIMARIA);

        JLabel lblSub = new JLabel(subtitulo);
        lblSub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblSub.setForeground(COR_TEXTO_LEVE);

        painel.add(lblTitulo);
        painel.add(Box.createVerticalStrut(3));
        painel.add(lblSub);
        return painel;
    }

    private JLabel criarRotulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("SansSerif", Font.PLAIN, 12));
        label.setForeground(COR_TEXTO_LEVE);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JTextField criarCampoTexto(String placeholder, boolean senha) {
        JTextField campo = senha ? new JPasswordField() : new JTextField();
        campo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        campo.setBackground(COR_CAMPO);
        campo.setForeground(COR_PRIMARIA);
        campo.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COR_BORDA, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        campo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        campo.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Placeholder
        campo.setText(placeholder);
        campo.setForeground(COR_TEXTO_LEVE);
        campo.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (campo.getText().equals(placeholder)) {
                    campo.setText("");
                    campo.setForeground(COR_PRIMARIA);
                }
            }
            public void focusLost(FocusEvent e) {
                if (campo.getText().isEmpty()) {
                    campo.setText(placeholder);
                    campo.setForeground(COR_TEXTO_LEVE);
                }
            }
        });

        return campo;
    }

    private JComboBox<String> criarComboSetor() {
        String[] setores = { "Selecione seu setor", "Tecnologia", "Financeiro", "RH", "Operações", "Comercial", "Jurídico" };
        JComboBox<String> combo = new JComboBox<>(setores);
        combo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        combo.setBackground(COR_CAMPO);
        combo.setForeground(COR_TEXTO_LEVE);
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        combo.setAlignmentX(Component.LEFT_ALIGNMENT);
        combo.addActionListener(e -> combo.setForeground(COR_PRIMARIA));
        return combo;
    }

    private JPanel criarLinkEsqueci() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        painel.setBackground(COR_CARD);
        painel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));
        painel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btn = new JButton("Esqueci minha senha");
        btn.setFont(new Font("SansSerif", Font.PLAIN, 11));
        btn.setForeground(COR_TEXTO_LEVE);
        btn.setBackground(COR_CARD);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Funcionalidade em desenvolvimento.", "Aviso", JOptionPane.INFORMATION_MESSAGE)
        );

        painel.add(btn);
        return painel;
    }

    private JButton criarBotaoPrincipal(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setBackground(COR_PRIMARIA);
        btn.setForeground(COR_FUNDO);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);

        btn.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                modoLogin ? "Login realizado com sucesso!" : "Conta criada com sucesso!",
                "DeskOS", JOptionPane.INFORMATION_MESSAGE)
        );

        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TelaLogin::new);
    }
}
