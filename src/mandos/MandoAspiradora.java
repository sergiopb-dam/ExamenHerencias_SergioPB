package mandos;

/**
 * Representa un mando de una aspiradora en el mercado de los mandos a
 * distancia. Hereda de mando e implementa las funcionalidades de incrementar y
 * decrementar la velocidad de aspiración.
 * 
 * @author sergio.pena
 * @version 1.0
 */
public class MandoAspiradora extends Mando implements Regulable {

	/**
	 * Velocidad máxima de aspirado.
	 */
	private static final int VELOCIDAD_MAX = 3;

	/**
	 * Velocidad mínima de aspirado.
	 */
	private static final int VELOCIDAD_MIN = 0;

	/**
	 * Velocidad predeterminada de aspirado.
	 */
	private static final int VELOCIDAD_PRED = 0;

	/**
	 * Valor de incremento de velocidad de aspirado.
	 */
	private static final int INCREMENTO_VEL = 1;

	private int velocidadAspirado;

	/**
	 * Construye un nuevo mando de aspiradora.
	 * 
	 * @param modelo Modelo del mando a distancia.
	 * @param precio Precio de venta del mando a distancia.
	 */
	public MandoAspiradora(String modelo, double precio) {
		super(modelo, precio);
		this.velocidadAspirado = VELOCIDAD_PRED;
	}

	/**
	 * Incrementa la velocidad del ventilador del aire acondicionado. Se asegura de
	 * que esté dentro del rango de velocidad preestablecido.
	 * 
	 * @throws MandoApagadoException Si el mando está apagado.
	 */
	@Override
	public void incrementar() throws MandoApagadoException {
		if (!isEncendido)
			throw new MandoApagadoException();
		if (velocidadAspirado + INCREMENTO_VEL <= VELOCIDAD_MAX) {
			velocidadAspirado += INCREMENTO_VEL;
		} else {
			velocidadAspirado = VELOCIDAD_MAX;
		}
	}

	/**
	 * Decrementa la velocidad del ventilador del aire acondicionado. Se asegura de
	 * que esté dentro del rango de velocidad preestablecido.
	 * 
	 * @throws MandoApagadoException Si el mando está apagado.
	 */
	@Override
	public void decrementar() throws MandoApagadoException {
		if (!isEncendido)
			throw new MandoApagadoException();
		if (velocidadAspirado - INCREMENTO_VEL >= VELOCIDAD_MIN) {
			velocidadAspirado -= INCREMENTO_VEL;
		} else {
			velocidadAspirado = VELOCIDAD_MIN;
		}
	}

	/**
	 * Muestra la información del mando de aire acondicionado en cuestión.
	 */
	@Override
	public String toString() {
		return super.toString() + "\n--- MandoAspiradora ---\nVelocidad de aspirado: " + velocidadAspirado;
	}

	public int getVelocidadAspirado() {
		return velocidadAspirado;
	}

}
