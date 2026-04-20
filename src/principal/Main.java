package principal;

import mandos.MandoAire;
import mandos.MandoApagadoException;
import mandos.MandoAspiradora;
import mandos.MandoCadena;
import mandos.MandoTv;

import java.util.Arrays;

import mandos.Mando;

/**
 * Programa principal que gestiona el mercado de los mandos a distancia.
 * 
 * @author sergio.pena
 * @version 1.0
 */
public class Main {

	public static void main(String[] args) {
		MandoTv tv = new MandoTv("Samsung", 45.99, "CanalSur");
		MandoAire air = new MandoAire("FreshQuito", 67.99);
		MandoAspiradora aspirador = new MandoAspiradora("QuitaPolvito", 24.89);
		MandoCadena music = new MandoCadena("JBL", 51.75);
		MandoAire airecito = new MandoAire("FreshQuito", 68.99);

		Mando[] mandos = new Mando[5];
		mandos[0] = tv;
		mandos[1] = air;
		mandos[2] = aspirador;
		mandos[3] = music;
		mandos[4] = airecito;

		imprimirMandos(mandos);

		for (Mando m : mandos) {
			try {
				m.encender();
				if (m instanceof MandoTv) {
					((MandoTv) m).cambiarCanal("Andalucía Directo");
					((MandoTv) m).subir();
					((MandoTv) m).bajar();
				}
				if (m instanceof MandoCadena) {
					((MandoCadena) m).subir();
					((MandoCadena) m).bajar();
				}
				if (m instanceof MandoAspiradora) {
					((MandoAspiradora) m).incrementar();
					((MandoAspiradora) m).decrementar();
				}
				if (m instanceof MandoAire) {
					((MandoAire) m).cambiarModo();
					((MandoAire) m).cambiarTemperatura(30);
					((MandoAire) m).incrementar();
					((MandoAire) m).decrementar();
				}
			} catch (MandoApagadoException mandoError) {
				System.out.println(mandoError.getMessage());
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
		imprimirMandos(mandos);
	}

	/**
	 * Función que imprime los mandos que contiene el array.
	 * 
	 * @param mandos Array de Mandos.
	 */
	public static void imprimirMandos(Mando[] mandos) {
		Arrays.sort(mandos);
		for (Mando m : mandos) {
			try {
				System.out.println(m);
				System.out.println();
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		}
		System.out.println("___________________________________\n");
	}

}
