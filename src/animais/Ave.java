package animais;

public abstract class Ave extends Animal
{
	public boolean podeVoar()
	{
		System.out.println("Ave pode voar.");
		return true;
	}
	
	/**
	 * O programador pode chamar o método voar(),
	 * somente se o método "podeVoar()" retornar
	 * true.
	 */
	public void voar()
	{
		if(podeVoar())
		{
			System.out.println("Ave voou.");
		}
		else
		{
			System.out.println("Esta ave não voa.");
		}
	}
	

	/**
	 * O programador pode chamar o método pousar(),
	 * somente se o método "podeVoar()" retornar
	 * true.
	 */
	public void pousar()
	{
		if(podeVoar())
		{
			System.out.println("Ave pousou.");
		}
		else
		{
			System.out.println("Esta ave não voa.");
		}		
	}
}
