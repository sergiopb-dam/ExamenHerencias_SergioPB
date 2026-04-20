package mandos;

/**
 * Representa a un mando de aire acondicionado en el mercado de los mandos a
 * distancia. Hereda de Mando e implementa las funcionalidades de incrementar y
 * decrementar valores.
 * 
 * @author sergi
 * @version 1.0
 */
public class MandoAire extends Mando implements Regulable {

	/**
	 * Enumerado que representa el modo del aire acondicionado.
	 */
	public enum Modo {
		FRIO, CALOR
	}

	/**
	 * Velocidad mínima del ventilador del aire acondicionado.
	 */
	private static final int VELOCIDAD_MIN = 0;

	/**
	 * Velocidad máxima del ventilador del aire acondicionado.
	 */
	private static final int VELOCIDAD_MAX = 5;

	/**
	 * Valor de incremento de la velocidad del ventilador del aire acondicionado.
	 */
	private static final int INCREMENTO_VEL = 1;

	/**
	 * Velocidad predeterminada del ventilador del aire acondicionado.
	 */
	private static final int VELOCIDAD_PRED = 0;

	/**
	 * Temperatura máxima que alcanza el aire acondicionado.
	 */
	private static final int TEMPERATURA_MAX = 40;

	/**
	 * Temperatura mínima que alcanza el aire acondicionado.
	 */
	private static final int TEMPERATURA_MIN = 15;

	/**
	 * Temperatura predeterminada del aire acondicionado.
	 */
	private static final int TEMPERATURA_PRED = 25;

	private int velocidad;
	private Modo modo;
	private double temperatura;

	/**
	 * Construye un nuevo mando de aire acondicionado.
	 * 
	 * @param modelo           Modelo del mando.
	 * @param precio           Precio del mando.
	 * @param isMandoEncendido Indicador de estado.
	 */
	public MandoAire(String modelo, double precio) {
		super(modelo, precio);
		this.temperatura = TEMPERATURA_PRED;
		this.velocidad = VELOCIDAD_PRED;
		this.modo = Modo.FRIO;
	}

	/**
	 * Modifica la temperatura por la introducida en los parámetros.
	 * 
	 * @param temperatura Temperatura nueva.
	 * @throws MandoApagadoException
	 * @throws IllegalArgumentException Si la temperatura no está dentro de los
	 *                                  valores establecidos.
	 */
	public void cambiarTemperatura(double temperatura) throws MandoApagadoException {
		if (!isEncendido)
			throw new MandoApagadoException();
		if (temperatura < TEMPERATURA_MIN || temperatura > TEMPERATURA_MAX)
			throw new IllegalArgumentException("Error: La temperatura debe estar dentro de los valores: "
					+ TEMPERATURA_MIN + "Cº y " + TEMPERATURA_MAX + "Cº.");
		this.temperatura = temperatura;
	}

	/**
	 * Cambia entre los modos del aire acondicionado.
	 * 
	 * @throws MandoApagadoException Si el mando está apagado.
	 */
	public void cambiarModo() throws MandoApagadoException {
		if (!isEncendido)
			throw new MandoApagadoException();
		if (modo.equals(Modo.FRIO)) {
			modo = Modo.CALOR;
		} else {
			modo = Modo.FRIO;
		}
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
		if (velocidad + INCREMENTO_VEL <= VELOCIDAD_MAX) {
			velocidad += INCREMENTO_VEL;
		} else {
			velocidad = VELOCIDAD_MAX;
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
		if (velocidad - INCREMENTO_VEL >= VELOCIDAD_MIN) {
			velocidad -= INCREMENTO_VEL;
		} else {
			velocidad = VELOCIDAD_MIN;
		}

	}

	/**
	 * Muestra la información del mando de aire acondicionado en cuestión.
	 */
	@Override
	public String toString() {
		return super.toString() + "\n--- Mando de Aire Acondicionado ---\nVelocidad del Ventilador: " + velocidad
				+ "% | Modo: " + modo + " | Temperatura: " + temperatura + "Cº";
	}

	public int getVelocidad() {
		return velocidad;
	}

	public Modo getModo() {
		return modo;
	}

	public double getTemperatura() {
		return temperatura;
	}

}
