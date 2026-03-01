package algoritmos.bubblesort;

public class BubbleSortVersao3
{

	public static void imprimir(int[] v)
	{
		for (int i = 0; i < v.length; i++)
		{
			System.out.print(v[i] + " ");
		}
		System.out.println();
	}

	public static void main(String[] args)
	{
		int[] numeros1 = { 5, 1, 4, 2, 8 };
		int[] numeros2 = { 5, 1, 4, 2, 8 };

		AbstractBubbleSorter crescente = new AscendingBubbleSorter();
		AbstractBubbleSorter decrescente = new DescendingBubbleSorter();

		System.out.println("Array original:");
		imprimir(numeros1);

		crescente.ordenar(numeros1);
		System.out.println("Ordenado em ordem crescente:");
		imprimir(numeros1);

		decrescente.ordenar(numeros2);
		System.out.println("Ordenado em ordem decrescente:");
		imprimir(numeros2);
		
		decrescente.ordenar(numeros1);
		System.out.println("Ordenado em ordem decrescente:");
		imprimir(numeros1);
	}
}
