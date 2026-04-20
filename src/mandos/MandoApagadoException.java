package mandos;

/**
 * Excepción que avisa si el mando a distancia se encuentra apagado.
 * 
 * @author sergio.pena
 * @version 1.0
 */

public class MandoApagadoException extends Exception {

	private static final long serialVersionUID = 1L;

	public MandoApagadoException() {
		super("Error: El mando está apagado.");
	}

}
