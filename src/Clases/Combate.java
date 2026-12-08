package Clases;

import java.util.Random;

public class Combate {

	private Personaje jugador;
	private Personaje rival;
	private int vidaJugador;
	private int vidaRival;
	private int cansancioJugador;
	private int cansancioRival;
	private int danoJugador;
	private int danoRival;
	private int danoBloqueadoJugador;
	private int danoBloqueadoRival;
	private String mensaje;
	private Random random;

	public Combate(Personaje jugador, Personaje rival) {
		this.jugador = jugador;
		this.rival = rival;
		this.vidaJugador = 100;
		this.vidaRival = 100;
		this.cansancioJugador = 100;
		this.cansancioRival = 100;
		this.danoJugador = 0;
		this.danoRival = 0;
		this.danoBloqueadoJugador = 0;
		this.danoBloqueadoRival = 0;
		this.mensaje = "El combate comienza";
		this.random = new Random();
	}

	public void realizarTurno(String accionJugador, String accionRival) {
		danoJugador = 0;
		danoRival = 0;
		danoBloqueadoJugador = 0;
		danoBloqueadoRival = 0;

		int valorJugador = obtenerValorAccion(jugador, accionJugador, true);
		int valorRival = obtenerValorAccion(rival, accionRival, false);

		resolverAtaque(accionJugador, accionRival, valorJugador, valorRival, true);
		resolverAtaque(accionRival, accionJugador, valorRival, valorJugador, false);

		if (vidaJugador < 0) {
			vidaJugador = 0;
		}
		if (vidaRival < 0) {
			vidaRival = 0;
		}

		mensaje = "Jugador: " + accionJugador + " | CPU: " + accionRival;
	}

	private int obtenerValorAccion(Personaje personaje, String accion, boolean esJugador) {
		int atributo = 0;
		int cansancio = 0;

		if (accion.equals("ATACAR")) {
			atributo = personaje.getPotencia();
			if (esJugador) {
				cansancio = cansancioJugador;
			} else {
				cansancio = cansancioRival;
			}
			if (cansancio < atributo / 2) {
				return 0;
			}
			int valor = valorAleatorio(atributo);
			if (esJugador) {
				cansancioJugador = cansancioJugador - valor;
			} else {
				cansancioRival = cansancioRival - valor;
			}
			return valor;
		}

		if (accion.equals("DEFENDER")) {
			atributo = personaje.getVelocidad();
			int coste = (atributo + 1) / 2;
			if (esJugador) {
				cansancio = cansancioJugador;
			} else {
				cansancio = cansancioRival;
			}
			if (cansancio < coste) {
				return 0;
			}
			if (esJugador) {
				cansancioJugador = cansancioJugador - coste;
			} else {
				cansancioRival = cansancioRival - coste;
			}
			return valorAleatorio(atributo);
		}

		atributo = personaje.getFisico();
		int valorDescanso = valorAleatorio(atributo);
		if (esJugador) {
			cansancioJugador = cansancioJugador + valorDescanso;
			if (cansancioJugador > 100) {
				cansancioJugador = 100;
			}
		} else {
			cansancioRival = cansancioRival + valorDescanso;
			if (cansancioRival > 100) {
				cansancioRival = 100;
			}
		}
		return valorDescanso;
	}

	private int valorAleatorio(int atributo) {
		int minimo = atributo * 50 / 100;
		return random.nextInt(atributo - minimo + 1) + minimo;
	}

	private void resolverAtaque(String accionAtacante, String accionDefensor, int valorAtaque, int valorDefensa, boolean esJugador) {
		if (!accionAtacante.equals("ATACAR") || valorAtaque == 0) {
			return;
		}

		int dano = valorAtaque;
		if (accionDefensor.equals("DEFENDER") && valorDefensa > 0) {
			dano = valorAtaque - valorDefensa;
			if (dano < 0) {
				dano = 0;
			}
		}

		int danoBloqueado = valorAtaque - dano;
		if (danoBloqueado < 0) {
			danoBloqueado = 0;
		}

		if (esJugador) {
			vidaRival = vidaRival - dano;
			danoJugador = danoJugador + dano;
			danoBloqueadoRival = danoBloqueadoRival + danoBloqueado;
		} else {
			vidaJugador = vidaJugador - dano;
			danoRival = danoRival + dano;
			danoBloqueadoJugador = danoBloqueadoJugador + danoBloqueado;
		}
	}

	public int getVidaJugador() {
		return vidaJugador;
	}

	public int getVidaRival() {
		return vidaRival;
	}

	public int getCansancioJugador() {
		return cansancioJugador;
	}

	public int getCansancioRival() {
		return cansancioRival;
	}

	public int getDanoJugador() {
		return danoJugador;
	}

	public int getDanoRival() {
		return danoRival;
	}

	public int getDanoBloqueadoJugador() {
		return danoBloqueadoJugador;
	}

	public int getDanoBloqueadoRival() {
		return danoBloqueadoRival;
	}

	public String getMensaje() {
		return mensaje;
	}

	public boolean haTerminado() {
		return vidaJugador <= 0 || vidaRival <= 0;
	}

	public String obtenerGanador() {
		if (vidaJugador <= 0 && vidaRival <= 0) {
			if (danoJugador >= danoRival) {
				return jugador.getNombre();
			}
			return rival.getNombre();
		}
		if (vidaRival <= 0) {
			return jugador.getNombre();
		}
		if (vidaJugador <= 0) {
			return rival.getNombre();
		}
		return "";
	}
}
