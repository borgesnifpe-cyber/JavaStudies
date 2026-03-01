package soparia;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


//{@snippet :
/**
 * Uma classe capaz de testar objetos que implementam
 * a interface Gravador.
 * 
 * O teste simplesmente permite adicionar itens 
 * em uma lista e exercitar os métodos da interface.
 * Exemplo de código para testar a implementação
 * da interface do gravador de pedidos.
 * 
 * <pre>{@code
 * 
 *     {
 * 		TestadorGravador testador = new TestadorGravador();
 * 
 * 		// aqui entra o objeto de vocês;
 * 		Gravador meuGravador = null;
 * 		
 * 		testador.testarGravador(meuGravador);
 *     }
 * }</pre>
 */
public class TestadorGravador
{

	
	/**
	 * Método de teste para o gravador selecionado.
	 * 
	 * @param meuGravador o objeto Gravador, a ser testado.
	 */
	public void testarGravador(Gravador meuGravador)
	{
		//ArrayList<Pedido> listaPedidos;
		List<Pedido> listaPedidos;
		
		listaPedidos = new ArrayList<Pedido>();
		adicionarPedidos(listaPedidos);
		adicionarPedidos(listaPedidos, 6);
		
		meuGravador.iniciarGravacao();
		meuGravador.gravarListaPedidos(listaPedidos);
		meuGravador.gravarListaPedidos(listaPedidos);
		meuGravador.confirmarGravacao();
	}

	/**
	 * Adiciona uma quantidade qualquer à lista
	 * de pedidos.
	 * 
	 * @param listaPedidos a lista a ser manipulada (receber pedidos)
	 * @param quantidadePedidos a quantidade de novos pedidos a serem criados.
	 */
	public void adicionarPedidos(
//			ArrayList<Pedido> listaPedidos,
			List<Pedido> listaPedidos,
			int quantidadePedidos)
	{
		if(quantidadePedidos < 1)
		{
			return;
		}
		
		for (int i = 0; i < quantidadePedidos; i++)
		{
			Pedido novoPedido = new Pedido("Sopa do item " + i, 12 + i);
			listaPedidos.add(novoPedido);			
		}
	}
	
	/**
	 * Adiciona quatro pedidos à lista.
	 * 
	 * @param listaPedidos a lista a ser manipulada (receber pedidos)
	 */
	public void adicionarPedidos(
//			ArrayList<Pedido> listaPedidos)
			List<Pedido> listaPedidos)
	{
		Pedido novoPedido;
		
		novoPedido = new Pedido("Sopa de feijão", 12);
		listaPedidos.add(novoPedido);

		novoPedido = new Pedido("Sopa de batata", 14);
		listaPedidos.add(novoPedido);

		novoPedido = new Pedido("Sopa de cebola", 16);
		listaPedidos.add(novoPedido);
		
		novoPedido = new Pedido("Sopa de macaxeira", 15);
		listaPedidos.add(novoPedido);
	}
	

}
