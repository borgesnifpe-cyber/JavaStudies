package io;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

public class ExemploPrintStream {

	public static void main(String[] args) throws IOException
	{
		System.out.println("Exemplo de manipulação do printstream.");
		
		PrintStream saida;
		PrintStream saidaPadrao;
		
		// guarda a saída padrão do sistema.
		saidaPadrao = System.out;
		
		// primeira forma: sobrescreve o arquivo.
		//saida = new PrintStream("Arquivo_de_log.txt");
		
		// segunda forma: abrir uma saída que anexa,
		// sem perder o conteúdo anterior.
		FileOutputStream arquivoSaida = 
				new FileOutputStream("Arquivo_de_log.txt", true);
		saida = new PrintStream(arquivoSaida);
		
		saida.println("Testando arquivo de log.");
		saida.println("------------------------");
		saida.println("Dados aqui.");
		saida.println("------------------------");
		
		// agora, o impressor global do sistema
		// é o meu objeto!
		System.setOut(saida);
		System.setErr(saida);
		
		// como chamar o main de outra classe.
		String[] parametros = {"arquivo", "-rw"};
		TestadorExcecoes.main(parametros);
		
		// restauro a saída padrão para a tela.
		System.setOut(saidaPadrao);
		
		System.out.println("A partir de agora, temos saída padrão na tela.");
//		TestadorExcecoes.main(parametros);
//		TestadorExcecoes.main(parametros);
		
		System.out.println("Fim do main.");

	}

}
