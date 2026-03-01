package animais;

public class Morcego extends Mamifero
	implements Voador
{
	@Override
	public void mover()
	{
		voar();
		pousar();
		System.out.println("Morcego se moveu.");
	}

	public void voar() 
	{
		System.out.println("Morcego voou.");
	}

	public void pousar()
	{
		System.out.println("Morcego pousou.");
	}

	@Override
	public boolean podeVoar()
	{
		return true;
	}

}
