package io;

public class TesteVariaveisAmbiente {

	public static void main(String[] args)
	{
		//String texto = System.getenv("JAVA_HOME");
		String texto = System.getenv("PATH");
		System.out.println("A variável contém: [" + texto + "]");

		String modo = System.getenv("MODO_EXECUCAO");
		System.out.println("A variável contém: [" + modo + "]");
		
		if("produção".equals(modo))
		{
			System.out.println("Estou em modo de produção:");
			
		}
		else
		{
			System.out.println("Modo de desenvolvimento: ");
		}
	}

}
