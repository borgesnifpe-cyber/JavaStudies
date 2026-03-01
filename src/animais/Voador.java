package animais;

/**
 * Um Voador é um objeto capaz de dizer se pode voar,
 * executar o voo e pousar.
 */
public interface Voador
{
	public boolean podeVoar();

	/**
	 * O programador pode chamar o método voar(),
	 * somente se o método "podeVoar()" retornar
	 * true.
	 */
	public void voar();	

	/**
	 * O programador pode chamar o método pousar(),
	 * somente se o método "podeVoar()" retornar
	 * true.
	 */
	public void pousar();

}
