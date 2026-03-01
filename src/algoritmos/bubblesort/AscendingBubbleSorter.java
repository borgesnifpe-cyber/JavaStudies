package algoritmos.bubblesort;

public class AscendingBubbleSorter 
  extends AbstractBubbleSorter
{
    @Override
    protected boolean precisaTrocar(int a, int b)
    {
        return a > b; // ordenação crescente
    }
}

