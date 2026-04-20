package mandos;

public class MandoCadena extends Mando implements Nivelable {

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
	private static final int VOLUMEN_PRED = 50;

	/**
	 * Valor de volumen que se subirá o bajará.
	 */
	private static final int INCREMENTO_VOL = 10;

	private int volumen;

	/**
	 * Construye un nuevo mando de mini cadena.
	 * 
	 * @param modelo
	 * @param precio
	 */
	public MandoCadena(String modelo, double precio) {
		super(modelo, precio);
		this.volumen = VOLUMEN_PRED;
	}

	/**
	 * Método que sube el volumen en el valor de incremento siempre que esté y quede
	 * dentro del rango preestablecido.
	 */
	@Override
	public void subir() throws MandoApagadoException {
		if (!isEncendido)
			throw new MandoApagadoException();
		if (volumen + INCREMENTO_VOL <= 100) {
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
	 * Muestra la información del mando a distancia de mini cadena en cuestión.
	 */
	@Override
	public String toString() {
		return super.toString() + "\n--- Mando de MiniCadena ---\nVolumen al: " + volumen + "%";
	}

	public int getVolumen() {
		return volumen;
	}

}
