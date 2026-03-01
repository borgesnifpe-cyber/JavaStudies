package animais;

//public class Pinguim extends Animal
public class Pinguim extends Ave
{
	public boolean podeVoar()
	{
		System.out.println("Pinguim não pode voar.");
		
		return false;
	}

	@Override
	public void mover()
	{
		System.out.println("Pinguim andou e depois, nadou.");
		
	}

}
