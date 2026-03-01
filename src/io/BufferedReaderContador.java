package io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

public class BufferedReaderContador 
	extends BufferedReader
{
	private int numLinhas = 0;
	
	public BufferedReaderContador(Reader in)
	{
		super(in);
		// TODO Auto-generated constructor stub
	}
	
	/**
	 * Lê a próxima linha e contabiliza.
	 */
	public String readLine() throws IOException
	{
		String linha = super.readLine();
		
		if(linha != null)
		{
			// contabilizar o que foi lido.
			numLinhas++;
		}
		
		return linha;
	}
	
	/**
	 * Retorna a quantidade de linhas lidas,
	 * até o momento atual.
	 * 
	 * @return
	 */
	public int consultaNumeroLinhas()
	{
		return numLinhas;
	}

	
	
}
