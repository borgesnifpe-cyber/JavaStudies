package animais;

public class TestadorAnimais
{

	public static void main(String[] args)
	{
		TestadorAnimais testador;
		testador = new TestadorAnimais();
		
		// dispara o teste dos objetos
		testador.testarAnimais();

	}

	private void testarAnimais()
	{
			Cao rex = new Cao();
			Aguia julia = new Aguia();
			
//			rex.mover();
//			julia.mover();
			
//			testarCao(rex);
			//testarCao(julia);
			
//			testarAguia(rex);
//			testarAguia(julia);
			
			testarAnimal(rex);
			testarAnimal(julia);
			
			Aguia minhaAguia = new Aguia();
			
			testarAnimal(minhaAguia);
			//testarMamifero(minhaAguia);
			testarAve(minhaAguia);
			
			Morcego bruce = new Morcego();
			testarMorcego(bruce);
	}

	private void testarMorcego(Morcego algumMorcego)
	{
		// testando a parte comum a todos os mamíferos
		testarMamifero(algumMorcego);
		
		// testando a parte específica do morcego.
		testarVoador(algumMorcego);
//		algumMorcego.voar();
//		algumMorcego.pousar();
	}

	private void testarVoador(Voador algumVoador)
	{
		// testando a parte comum a todos os mamíferos
//		testarMamifero(algumVoador);
		
		// testando a parte específica do Voador.
		if(algumVoador.podeVoar())
		{
			algumVoador.voar();
			algumVoador.pousar();
		}
		else
		{
			System.out.println("Este voador não conseguiu voar.");
		}
	}
	
	public void testarCao(Cao algumCao)
	{
		System.out.println("Testando o cão.");
		//algumCao.mover();
		//testarAnimal(algumCao);
		testarMamifero(algumCao);
		
		algumCao.latir();
		System.out.println();
	}
	
	public void testarAguia(Aguia algumaAguia)
	{
		System.out.println("Testando a águia.");
		//algumaAguia.mover();
		testarAnimal(algumaAguia);
		
		algumaAguia.botarOvo();
		System.out.println("");
	}
	
	public void testarAve(Ave algumaAve)
	{
		System.out.println("Testando a ave.");
		
		// testa o miolo (parte herdada) do Animal,
		// mais métodos sobrescritos
		testarAnimal(algumaAve);
		
		// testa a parte específica do objeto.
		if(algumaAve.podeVoar())
		{
			algumaAve.voar();
			algumaAve.pousar();
		}
	}
	
	public void testarMamifero(Mamifero algumMamifero)
	{
		System.out.println("Testando o mamífero.");
		
		// testa o miolo (parte herdada) do mamífero,
		// mais métodos sobrescritos
		testarAnimal(algumMamifero);
		
		// testa a parte específica do objeto.
		algumMamifero.mamar();
	}
	
	public void testarAnimal(Animal algumAnimal)
	{
		System.out.println("Testando o animal (não sei o tipo exato dele).");
		int valor;
		valor = 42;
		
		algumAnimal.mover();
		algumAnimal.agir();
		
		algumAnimal.fugir(3);
		System.out.println();
		// aqui não posso chamar DIRETAMENTE métodos particulares.
		//algumAnimal.
	}
	
	
	
	
}
