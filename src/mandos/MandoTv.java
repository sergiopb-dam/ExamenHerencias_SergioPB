package mandos;

/**
 * Representa un mando de televisión dentro del mercado de los mandos a
 * distancia.
 * 
 * @author sergio.pena
 * @version 1.0
 */
public class MandoTv extends Mando implements Nivelable {

	/**
	 * Valor de volumen máximo que soporta el mando.
	 */
	private static final int VOLUMEN_MAX = 100;

	/**
	 * Valor de volumen mínimo que soporta el mando.
	 */
	private static final int VOLUMEN_MIN = 0;

	/**
	 * Valor de volumen predeterminado con el que se creará el mando.
	 */
	private static final int VOLUMEN_PRED = 30;

	/**
	 * Valor de volumen que se subirá o bajará.
	 */
	private static final int INCREMENTO_VOL = 5;

	private int volumen;
	private String canal = "";

	/**
	 * Construye un nuevo mando a distancia de televisión.
	 * 
	 * @param modelo Modelo del mando a distancia.
	 * @param precio Precio de venta del mando a distancia.
	 * @param canal  Canal del mando a distancia.
	 */
	public MandoTv(String modelo, double precio, String canal) {
		super(modelo, precio);
		this.volumen = VOLUMEN_PRED;
		this.canal = canal;
	}

	/**
	 * Cambia el canal del mando a distancia por uno nuevo.
	 * 
	 * @param canal
	 * @throws MandoApagadoException    Si el mando está apagado.
	 * @throws IllegalArgumentException Si el canal nuevo es nulo o está vacío.
	 */
	public void cambiarCanal(String canal) throws MandoApagadoException {
		if (!isEncendido)
			throw new MandoApagadoException();
		if (canal == null || canal.isBlank())
			throw new IllegalArgumentException("Error: El canal no puede estar vacío.");
		this.canal = canal;
	}

	/**
	 * Método que sube el volumen en el valor de incremento siempre que esté y quede
	 * dentro del rango preestablecido.
	 */
	@Override
	public void subir() throws MandoApagadoException {
		if (!isEncendido)
			throw new MandoApagadoException();
		if (volumen + INCREMENTO_VOL <= VOLUMEN_MAX) {
			volumen += INCREMENTO_VOL;
		} else {
			volumen = VOLUMEN_MAX;
		}
	}

	/**
	 * Método que baja el volumen en el valor de incremento siempre que esté y quede
	 * dentro del rango preestablecido.
	 */
	@Override
	public void bajar() throws MandoApagadoException {
		if (!isEncendido)
			throw new MandoApagadoException();
		if (volumen - INCREMENTO_VOL >= 0) {
			volumen -= INCREMENTO_VOL;
		} else {
			volumen = VOLUMEN_MIN;
		}
	}

	/**
	 * Muestra la información del mando a distancia de televisión en cuestión.
	 */
	@Override
	public String toString() {
		return super.toString() + "\n--- MandoTv ---\nVolumen: " + volumen + "% | Canal: " + canal;
	}

	public int getVolumen() {
		return volumen;
	}

	public String getCanal() {
		return canal;
	}

}
