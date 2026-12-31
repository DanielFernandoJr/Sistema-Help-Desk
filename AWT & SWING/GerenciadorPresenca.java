import java.net.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.Map.*;
import javax.swing.Timer;
class GerenciadorPresenca{
	private static final int PORTA_UDP = 9091;
    private static final Map<String, Long> presencas = new ConcurrentHashMap<>();
    public static void iniciarEmissao(String email) {
        DatagramSocket[] socketRef = new DatagramSocket[1];
        try {
            socketRef[0] = new DatagramSocket();
            socketRef[0].setBroadcast(true);
        } catch (Exception e){
			e.printStackTrace(); 
			return; 
		}
        Timer timer = new Timer(10_000, ev -> {
            try {
                String msg = "PING:" + email;
                byte[] dados = msg.getBytes();
                DatagramPacket pacote = new DatagramPacket(
                    dados, dados.length,
                    InetAddress.getByName("255.255.255.255"), PORTA_UDP
                );
                socketRef[0].send(pacote);
            } catch (Exception e){
				e.printStackTrace();
				System.out.println("AQUI");			
			}
        });
        timer.setInitialDelay(0);
        timer.start();
    }
    public static void iniciarRecepcao() {
        new Thread(() -> {
            try{
				DatagramSocket socket = new DatagramSocket(null);
				socket.setReuseAddress(true);
				socket.bind(new InetSocketAddress(PORTA_UDP));
				byte[] buffer = new byte[256];
                while(true){
                    DatagramPacket pacote = new DatagramPacket(buffer, buffer.length);
                    socket.receive(pacote);
                    String msg = new String(pacote.getData(), 0, pacote.getLength());
                    if (msg.startsWith("PING:")){
                        String email = msg.substring(5);
                        presencas.put(email, System.currentTimeMillis());
                    }
                }
            }catch(Exception e){
				e.printStackTrace();
			}
        }, "UDP-Recepcao").start();
    }
    public static boolean estaOnline(String email) {
        Long ultimo = presencas.get(email);
        if(ultimo == null){
			return false;
		}
        return (System.currentTimeMillis() - ultimo) < 15_000;
    }
}