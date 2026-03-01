package io;

import java.io.IOException;

public class TestadorExcecoes
{
	private static int profundidade = 0;

	public static void main(String[] args)
	{
		//TestadorExcecoes testador = new TestadorExcecoes();
		var testador = new TestadorExcecoes();
		
		try
		{
			System.out.println("Iniciando o testador...");
			
			// caminho feliz: sem exceções.
			//testador.executarOperacaoPerigosa(100);
			
			// caminho do erro previsto: catch pega.
			testador.executarOperacaoPerigosa(-1);
			
			// caminho do erro imprevisto: catch NÃO pega.
			//testador.executarOperacaoPerigosa(0);
			
			System.out.println("Consegui terminar o main!!!");
		}
		catch(IOException erro)
		{
			String mensagem = erro.getMessage();
			System.err.println("A mensagem de erro é: ");
			System.err.println(mensagem);
			
			// imprime a cadeia de chamadas
			//erro.printStackTrace();
			
			System.err.println("Problema resolvido!");
		}
		
		System.out.println("Fim do main de TestadorExcecoes.");
	}

	public void executarOperacaoPerigosa(int valor)
			throws IOException
	{
		System.out.println("\tIniciando o executarOperacaoPerigosa...");
		metodoPerigoso2(valor);
		System.out.println("\tConsegui terminar o executarOperacaoPerigosa!!!");
	}

	public void metodoPerigoso2(int valor)
			throws IOException
	{
		System.out.println("\t\tIniciando o metodoPerigoso2...");
		metodoPerigoso3(valor);
		System.out.println("\t\tConsegui terminar o metodoPerigoso2!!!");
		
	}
	public void metodoPerigoso3(int valor)
			throws IOException
	{
		System.out.println("\t\t\tIniciando o metodoPerigoso3...");
		metodoPerigoso4(valor);
		System.out.println("\t\t\tConsegui terminar o metodoPerigoso3!!!");
	}

	public void metodoPerigoso4(int valor) 
			throws IOException
	{
		System.out.println("\t\t\t\tIniciando o metodoPerigoso4...");
		
		if(valor < 0)
		{
			// valor inválido: vou simular a exceção.
			IOException erro = new IOException();
			erro = new IOException("Erro conhecido 1.");
			// throw só acontece com exceções
			// return excepcional: múltiplo
			
			throw erro;
//			System.out.println("Exceção lançada.");
		}
		// código para exemplificar o RuntimeException:
		// caso do erro não previsto.
		//  pode causar divisão por zero.
		double resultado = 100/valor;
		
		System.out.println("O resultado é: " + resultado);
		System.out.println("Consegui terminar!!!");
		System.out.println("\t\t\t\tConsegui terminar o metodoPerigoso4!!!");
		
	}
}
