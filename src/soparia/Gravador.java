package soparia;

import java.util.ArrayList;
import java.util.List;

/**
 * Define um gravador, capaz de enviar uma coleção
 * de itens para serem gravados, em algum destino.
 */
public interface Gravador
{
	/**
	 * Prepara o cabeçalho da saída.
	 */
	void iniciarGravacao();
	
	// erro: digo que gravo uma lista e só passo uma unidade.
	//void gravarListaPedidos(Pedido pedido);
	
	//void gravarListaPedidos(Pedido[] pedido);
	/**
	 * Grava uma lista de pedidos na saída.
	 * 
	 * @param listaPedidos
	 */
	//void gravarListaPedidos(ArrayList<Pedido> listaPedidos);
	void gravarListaPedidos(List<Pedido> listaPedidos);
	
	/**
	 * Prepara o rodapé da saída.
	 * Deve ter a quantidade de itens e o valor total.
	 */
	void confirmarGravacao();
}
