package io;

import java.io.IOException;
import java.io.OutputStream;

public class CanalSaidaDuplicador extends OutputStream
{
	private OutputStream primeiro, segundo;
	
	public CanalSaidaDuplicador(
			OutputStream primeiroCanal,
			OutputStream segundoCanal)
	{
		// guardo os canais para usar depois.
		primeiro = primeiroCanal;
		segundo = segundoCanal;
	}
	
	@Override
	public void write(int b) throws IOException
	{
		primeiro.write(b);
		segundo.write(b);
	}
	
	public void flush() throws IOException
	{
		primeiro.flush();
		segundo.flush();
	}

}
