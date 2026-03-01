package io;

import java.io.IOException;
import java.io.InputStream;

public abstract class ExemploInputStream 
	extends InputStream
{

//	@Override
//	public int read() throws IOException
//	{
//		return 'a';
//	}

	public int  read(byte[] dados) throws IOException
	{
		int quantidade = dados.length;
		int contador;
		
		for(contador = 0; contador < quantidade;
				contador ++)
		{
			int meuDado = read();
			if(meuDado == -1)
			{
				break;
			}
			dados[contador] = (byte)meuDado;
		}
		return 'a';
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
