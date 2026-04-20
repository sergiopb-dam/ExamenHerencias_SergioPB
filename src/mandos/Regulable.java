package mandos;

/**
 * Interfaz para regular la velocidad de cualquier mando que lo requiera.
 * 
 * @author sergio.pena
 * @version 1.0
 */
public interface Regulable {
	public void incrementar() throws MandoApagadoException;

	public void decrementar() throws MandoApagadoException;
}
