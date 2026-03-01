package algoritmos.bubblesort;

public class DescendingBubbleSorter
   extends AbstractBubbleSorter
{

    @Override
    protected boolean precisaTrocar(int a, int b)
    {
        return a < b; // ordenação decrescente
    }
}

