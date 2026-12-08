package Clases;

import java.util.ArrayList;
import java.util.Random;

public class Historia {

	private static ArrayList<String> personajesDesbloqueadosPermanentes = new ArrayList<String>();
	private Personaje jugador;
	private ArrayList<Personaje> rivales;
	private ArrayList<Personaje> desbloqueados;
	private ArrayList<Personaje> iniciales;
	private int combateActual;
	private Random random;

	public Historia(ArrayList<Personaje> personajes, Personaje jugador) {
		this.jugador = jugador;
		this.rivales = new ArrayList<Personaje>();
		this.desbloqueados = new ArrayList<Personaje>();
		this.iniciales = new ArrayList<Personaje>();
		this.combateActual = 0;
		this.random = new Random();

		for (int i = 0; i < 5 && i < personajes.size(); i++) {
			iniciales.add(personajes.get(i));
			desbloqueados.add(personajes.get(i));
		}
		if (!desbloqueados.contains(jugador)) {
			desbloqueados.add(jugador);
		}

		crearRivales(personajes);
	}

	private void crearRivales(ArrayList<Personaje> personajes) {
		ArrayList<Personaje> posibles = new ArrayList<Personaje>();
		Personaje bison = null;

		for (Personaje personaje : personajes) {
			if (personaje.getNombre().equalsIgnoreCase("M.BISON")) {
				bison = personaje;
			} else if (!personaje.getNombre().equalsIgnoreCase(jugador.getNombre())) {
				posibles.add(personaje);
			}
		}

		while (rivales.size() < 5 && posibles.size() > 0) {
			int posicion = random.nextInt(posibles.size());
			rivales.add(posibles.get(posicion));
			posibles.remove(posicion);
		}

		if (bison != null) {
			rivales.add(bison);
		}
	}

	public Personaje getJugador() {
		return jugador;
	}

	public Personaje getRivalActual() {
		if (combateActual < rivales.size()) {
			return rivales.get(combateActual);
		}
		return null;
	}

	public int getNumeroCombate() {
		return combateActual + 1;
	}

	public boolean esCombateFinal() {
		return combateActual == rivales.size() - 1;
	}

	public boolean haTerminado() {
		return combateActual >= rivales.size();
	}

	public void registrarVictoria() {
		Personaje rival = getRivalActual();
		if (rival != null && !desbloqueados.contains(rival)) {
			desbloqueados.add(rival);
		}
		combateActual = combateActual + 1;
	}

	public void registrarDerrota() {
		combateActual = 0;
		desbloqueados.clear();
		for (Personaje inicial : iniciales) {
			desbloqueados.add(inicial);
		}
	}

	public ArrayList<Personaje> getDesbloqueados() {
		return desbloqueados;
	}

	public ArrayList<Personaje> getRivales() {
		return rivales;
	}

	public void guardarDesbloqueadosPermanentes() {
		for (Personaje personaje : desbloqueados) {
			if (!personajesDesbloqueadosPermanentes.contains(personaje.getNombre())) {
				personajesDesbloqueadosPermanentes.add(personaje.getNombre());
			}
		}
	}

	public static ArrayList<Personaje> obtenerPersonajesDisponibles(ArrayList<Personaje> personajes) {
		ArrayList<Personaje> disponibles = new ArrayList<Personaje>();
		for (int i = 0; i < personajes.size(); i++) {
			Personaje personaje = personajes.get(i);
			if (i < 5 || personajesDesbloqueadosPermanentes.contains(personaje.getNombre())) {
				disponibles.add(personaje);
			}
		}
		return disponibles;
	}

	public String obtenerFinalHistoria() {
		String nombre = jugador.getNombre();
		if (nombre.equalsIgnoreCase("RYU")) {
			return "Ryu derrota a M. Bison y continúa su búsqueda para perfeccionar su técnica.";
		} else if (nombre.equalsIgnoreCase("KEN")) {
			return "Ken vence a M. Bison y demuestra que su entrenamiento puede superar cualquier desafío.";
		} else if (nombre.equalsIgnoreCase("GUILE")) {
			return "Guile derrota a M. Bison y consigue hacer justicia por su amigo Charlie.";
		} else if (nombre.equalsIgnoreCase("CHUN-LI")) {
			return "Chun-Li vence a M. Bison y cumple su misión contra Shadaloo.";
		} else if (nombre.equalsIgnoreCase("HONDA")) {
			return "Honda derrota a M. Bison y demuestra la fuerza del sumo en todo el mundo.";
		} else if (nombre.equalsIgnoreCase("DHALSIM")) {
			return "Dhalsim vence a M. Bison y regresa a su aldea con esperanza para su pueblo.";
		} else if (nombre.equalsIgnoreCase("BLANKA")) {
			return "Blanka derrota a M. Bison y vuelve a la selva siendo reconocido como un gran luchador.";
		} else if (nombre.equalsIgnoreCase("VEGA")) {
			return "Vega vence a M. Bison y se convierte en el luchador más admirado del torneo.";
		} else if (nombre.equalsIgnoreCase("ZANGIEF")) {
			return "Zangief derrota a M. Bison y consigue una victoria que honra a su país.";
		} else if (nombre.equalsIgnoreCase("DEE JAY")) {
			return "Dee Jay vence a M. Bison y convierte su victoria en la actuación de su vida.";
		} else if (nombre.equalsIgnoreCase("T.HAWK")) {
			return "T. Hawk derrota a M. Bison y recupera el orgullo de su pueblo.";
		} else if (nombre.equalsIgnoreCase("CAMMY")) {
			return "Cammy vence a M. Bison y empieza a descubrir la verdad sobre su pasado.";
		} else if (nombre.equalsIgnoreCase("BALROG")) {
			return "Balrog derrota a M. Bison y demuestra que puede luchar sin depender de Shadaloo.";
		} else if (nombre.equalsIgnoreCase("SAGAT")) {
			return "Sagat vence a M. Bison y deja atrás su deseo de venganza para buscar honor.";
		}
		return "M. Bison ha sido derrotado y el torneo llega a su fin.";
	}
}
