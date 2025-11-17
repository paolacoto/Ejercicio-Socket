package ejercicio_socket;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Cliente
{
  public static void main (String[] args) 
  {

	  //String servidor = "127.0.0.1";
	  Scanner ipservidor = new Scanner(System.in);
	  System.out.print("Introduce la IP del servidor: ");
	  String servidor = ipservidor.nextLine(); 
	  
	  Scanner numero = new Scanner(System.in);
	  System.out.print("Introduce un número entre 1 y 6: ");
	  String numerocliente = numero.nextLine(); 
	  
	  int puerto = 3214;
	  
	  DataInputStream in;
	  DataOutputStream out;
	  
	  try 
	  {
		Socket sckt = new Socket(servidor, puerto);
		
		// Recibir los mensajes del servidor.
		in = new DataInputStream(sckt.getInputStream());
		// Mandar mensajes al servidor.
		out = new DataOutputStream(sckt.getOutputStream());
		
		out.writeUTF(numerocliente);
		//out.writeUTF("Prueba desde el cliente");
		
		while (true) {
		    try {
		        String msg = in.readUTF();
		        System.out.println(msg);
		    } catch (EOFException e) {
		        break; // no hay más mensajes
		    }
		}

		
		
	/*	String numero_cliente = in.readUTF();
		String numero_maquina = in.readUTF();
		String resultado = in.readUTF();

		
		
		System.out.println(numero_cliente);
		System.out.println(numero_maquina);
		System.out.println(resultado);
	
		*/
		sckt.close();
		
	  } catch (IOException e) 
	  {
		// TODO Auto-generated catch block
		e.printStackTrace();
	  }

  } // Cierre función main.

} // Cierre clase "Cliente".