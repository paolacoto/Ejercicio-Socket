package ejercicio_socket;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class Servidor
{
  public static void main (String[] args) 
  {

	  // Creamos el servidor con la clase ServerSocket  y la variable sckt que será el Socket del cliente.
	  ServerSocket servidor = null;
	  Socket sckt = null;
	  
	  // Importamos las siguientes clases necesarias para realizar los "puentes" entre servidor y cliente.
	  DataInputStream in;
	  DataOutputStream out;
	  
	  // Creamos un puerto. 
	  int puerto = 3214;
	  
	  // Lanzamos la excepción.
	  try 
	  {
		 // Le damos valor al servidor y lanzamos un mensaje de control.
		servidor = new ServerSocket(puerto);
		System.out.println("Servidor iniciado");
		
		// Para que el servidor siempre esté escuchando por el puerto creamos un bucle:
		while (true) 
		{
			// Abrimos la conexión con el cliente.
			sckt = servidor.accept();
			System.out.println("Cliente se conecta");
			
			// Recibir los mensajes del cliente.
			in = new DataInputStream(sckt.getInputStream());
			// Mandar mensajes al cliente.
			out = new DataOutputStream(sckt.getOutputStream());
			
			// En mensaje nos vamos a quedar a la espera de que el cliente mande un mensaje.
			String mensaje_cliente = in.readUTF();
			System.out.println(mensaje_cliente);
			
			String mensaje_juego = null;
			
			try 
			{
				int numero_cliente = Integer.parseInt(mensaje_cliente);
	
				
				if (numero_cliente >=1 && numero_cliente <=6) 
				{
					int numero_maquina = new Random().nextInt(6) + 1;
					System.out.println("Número del cliente: " + numero_cliente);
					System.out.println("Número de la máquina: " + numero_maquina);
					out.writeUTF("Número del cliente: " + numero_cliente);
					out.writeUTF("Número de la máquina: " + numero_maquina);
				
					if (numero_cliente == numero_maquina) 
					{
						mensaje_juego = "Acierto";
					} else {
						mensaje_juego = "Fallo";
					}
				
				} else {
					mensaje_juego = "Número inválido. El número debe ser entre 1 y 6";
					
				}
				
			} catch(NumberFormatException e) {
				mensaje_juego = "Tipo de dato invalido";
			}
			
			System.out.println(mensaje_juego);
			
			// Ahora vamos a mandar un mensaje desde el servidor hasta el cliente.
			out.writeUTF(mensaje_juego);
			
			//Cerramos la conexión con el cliente.
			sckt.close();
			System.out.println("Cliente se desconecta");
		}
		
	  } catch (IOException e) 
	  {
		e.printStackTrace();
	  } 

  } // Cierre función main.

} // Cierre clase "Servidor".