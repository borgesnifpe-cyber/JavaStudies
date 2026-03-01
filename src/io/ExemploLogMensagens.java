package io;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

public class ExemploLogMensagens
{
	private PrintStream saidaLog;
	private PrintStream saidaPadrao;
	private CanalSaidaDuplicador saidaDuplicadora;
	
	private PrintStream printStreamDuplicador;

	public static void main(String[] args) throws IOException
	{
		ExemploLogMensagens testador = new ExemploLogMensagens();
		
		// criar um printstream pra arquivo
		testador.criaFluxoDeLog("arquivo_de_log.txt");
		
		// pegar o printstream padrão
		testador.guardaFluxoPadrao();
		
		// criar um canal duplicador
		testador.criaCanalDuplicador();
		
		// criar um printstream que usa o canal duplicador
		testador.criaPrintStreamDuplicador();
	
		// troca o fluxo PrintStream padrão pelo
		// que consegue duplicar.
		testador.substituiFluxoPadraoDeSaida();
		
		// vamos testar!!!
		// como chamar o main de outra classe.
		String[] parametros = {"arquivo", "-rw"};
		TestadorExcecoes.main(parametros);
	}

	/**
	 * Cria um fluxo de saída que aponte para um 
	 * arquivo de log, dado o nome.
	 * 
	 * @param nome o nome do arquivo a ser criado.
	 * @throws IOException
	 */
	private void criaFluxoDeLog(String nome)
			throws IOException 
	{
		if(nome == null)
		{
			nome = "saida.log";
		}
		
		FileOutputStream arquivoSaida = 
			new FileOutputStream(nome, true);
		saidaLog = new PrintStream(arquivoSaida);
	}

	/**
	 * Copia a referência para o canal de saída padrão. 
	 */
	private void guardaFluxoPadrao()
	{
		saidaPadrao = System.out;
		
	}

	private void criaCanalDuplicador()
	{
		saidaDuplicadora = new CanalSaidaDuplicador(
				saidaLog, saidaPadrao);
	}

	private void criaPrintStreamDuplicador()
	{
		printStreamDuplicador = new PrintStream(saidaDuplicadora);
		
	}

	private void substituiFluxoPadraoDeSaida()
	{
		System.setOut(printStreamDuplicador);
	}

}
