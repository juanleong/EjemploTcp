import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class TCPejemplo1Cliente {

	public static void main(String[] args) throws UnknownHostException, IOException {
		
		String Host = "192.168.1.67";
		int Puerto = 6000;//puerto remoto	
		
		System.out.print("PROGRAMA CLIENTE INICIADO. (Git Hub)..");
		Socket Cliente = new Socket(Host, Puerto);

		// CREO FLUJO DE SALIDA AL SERVIDOR	
		DataOutputStream flujoSalida = new
	            DataOutputStream(Cliente.getOutputStream());

		// ENVIO UN SALUDO AL SERVIDOR
		flujoSalida.writeUTF("Saludos al SERVIDOR DESDE EL CLIENTE");
}
}
