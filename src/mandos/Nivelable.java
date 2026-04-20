package mandos;

/**
 * Interfaz para nivelar el volumen de cualquier mando que lo requiera.
 * 
 * @author sergio.pena
 * @version 1.0
 */
public interface Nivelable {
	public void subir() throws MandoApagadoException;

	public void bajar() throws MandoApagadoException;
}
