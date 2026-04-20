package mandos;

import java.util.Objects;

/**
 * Superclase abstracta que representa un mando genérico dentro del mercado de
 * los mandos a distancia. Contiene los métodos encender y apagar que heredarán
 * todas las subclases.
 * 
 * @author sergio.pena
 * @version 1.0
 */
public abstract class Mando implements Comparable<Mando> {

	protected String modelo = "";
	protected double precio;
	protected boolean isEncendido;

	/**
	 * Construye un nuevo Mando. Controla que los Strings no sean nulos o estén
	 * vacío y que los valores numéricos no sean negativos.
	 * 
	 * @param modelo Modelo del mando.
	 * @param precio Precio de venta del mando.
	 * @throws IllegalArgumentException Si modelo es nulo o está vacío, y si precio
	 *                                  es negativo.
	 */
	public Mando(String modelo, double precio) {
		super();
		setModelo(modelo);
		setPrecio(precio);
		this.isEncendido = false;
	}

	/**
	 * Enciende el mando.
	 */
	public void encender() {
		if (!isEncendido)
			isEncendido = true;
	}

	/**
	 * Apaga el mando.
	 */
	public void apagar() {
		if (isEncendido)
			isEncendido = false;
	}

	/**
	 * Compara a dos mandos por su modelo para posteriormente ser ordenados
	 * alfabéticamente. Compara mayúsculas y minúsculas por igual.
	 */
	@Override
	public int compareTo(Mando o) {
		return this.modelo.compareToIgnoreCase(o.getModelo());
	}

	/**
	 * HashCode con el atributo por el que son comparados los mandos.
	 */
	@Override
	public int hashCode() {
		return Objects.hash(modelo);
	}

	/**
	 * Dos mandos son iguales si su modelo es el mismo. Compara mayúsculas y
	 * minúsculas por igual.
	 */
	@Override
	public boolean equals(Object obj) {
		boolean sonIguales = false;
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Mando other = (Mando) obj;
		if (this.modelo.equalsIgnoreCase(other.getModelo())) {
			sonIguales = true;
		}
		return sonIguales;
	}

	/**
	 * Muestra la información del mando en cuestión.
	 */
	@Override
	public String toString() {
		return "Modelo: " + modelo + " |  Precio: " + precio + " | Mando Encendido: " + isEncendido;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		if (modelo == null || modelo.isBlank())
			throw new IllegalArgumentException("Error: El modelo no puede estar vacío.");
		this.modelo = modelo;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		if (precio < 0)
			throw new IllegalArgumentException("Error: El precio no puede ser negativa.");
		this.precio = precio;
	}

}
