package io;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;

public class ExemploScanner 
{

	public static void main(String[] args) 
			//throws FileNotFoundException 
			throws IOException
	{
		ExemploScanner testadorScanner;
		testadorScanner = new ExemploScanner();
		
//		testadorScanner.testarLeitura();
		testadorScanner.testarContador();

	}
	
	/**
	 * Exemplo de método privado, com
	 * o javadoc.
	 * 
	 * @throws FileNotFoundException
	 */
	private void testarLeitura() 
			throws FileNotFoundException
	{
		Scanner leitor = new Scanner(System.in);
		InputStream entrada = new FileInputStream("texto.txt");
		leitor = new Scanner(entrada);
		
		while (leitor.hasNext())
		{
			String texto = leitor.nextLine();
			System.out.println("Li o seguinte texto: " + texto);
		}
		
	}

	/**
	 * Exemplo de método privado, com
	 * o javadoc.
	 * 
	 * @throws FileNotFoundException
	 */
	private void testarContador() 
			//throws FileNotFoundException, IOException
			throws IOException
	{
		//FileReader leitorArquivo = new FileReader("texto.txt");
		FileReader leitorArquivo = new FileReader("log_do_kernel.txt");
		
		//BufferedReader leitor = 
		BufferedReaderContador leitor =
				new BufferedReaderContador(leitorArquivo);
				
		String linha = "";
		while (linha != null)
		{
			linha = leitor.readLine();
			if( linha == null)
			{
				break;
			}
			
			System.out.println("Li o seguinte texto: " + linha);
		}
		
		int numeroLinhas = leitor.consultaNumeroLinhas();
		System.out.println("Número de linhas: " + numeroLinhas);
		
	}
}
