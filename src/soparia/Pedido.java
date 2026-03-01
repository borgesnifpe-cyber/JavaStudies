package soparia;

/**
 * Representa um item na comanda da soparia.
 */
public record Pedido(String nomePrato, double valor)
{
	/**
	 * Retorna o valor do item, formatado
	 * com 2 casas decimais, como String.
	 * 
	 * @return valor do item formatado em texto.
	 */
	public String getValorFormatado()
	{
		String texto;
		texto = String.format("R$ %.2f", valor);
		
		return texto;
	}

}
