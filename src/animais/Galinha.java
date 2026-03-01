package animais;

public class Galinha extends Animal
{
	public void botarOvo()
	{
		System.out.println("Galinha botou ovo.");
	}

	@Override
	public void mover() 
	{
		System.out.println("Galinha voou.");
	}

}
