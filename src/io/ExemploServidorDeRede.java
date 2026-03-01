package io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ExemploServidorDeRede
{
	public static void main(String[] args) 
			throws IOException
	{
		ServerSocket servidor = new ServerSocket(8080);
		
		System.out.println("Vou esperar um cliente...");
		Socket conexao = servidor.accept();
		
		System.out.println("Cliente conectou!");
		
		
		// TODO: TERMINAR O CÓDIGO!!!
		// captura os canais de entrada e saída
		InputStream entrada = conexao.getInputStream();
		OutputStream saida = conexao.getOutputStream();
		
		// monta um leitor de letras/caracteres (texto)
		InputStreamReader isReader = new InputStreamReader(entrada);
		
		// monta um leitor de linhas.
		BufferedReader leitor = new BufferedReader(isReader);
		
		// monta um impressor para a saída.
		PrintStream gravador = new PrintStream(saida);
		
		String texto = "";
		do
		{
			// servidor de echo: ele ecoa de volta
			// para o cliente, tudo o que ele recebeu. 
			texto = leitor.readLine();
			
			if(texto != null && texto.startsWith("comando"))
			{
				gravador.println(texto);
			}
			else
			{
				gravador.println("Comando inválido!!!");
			}
			
			System.out.println("Recebi o texto: " + texto);
		}
		while (texto != null);
		
		conexao.close();
		System.out.println("Fechei o servidor.");

	}

	
	
	
	
	
	
	
	
	
	
	
}
