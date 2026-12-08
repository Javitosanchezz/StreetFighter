# Progreso de la práctica

## FASE 1 - AUDITORÍA

### Parte revisada: menú principal y personajes

| Requisito | ¿Cumple? | Archivo/clase donde está | Qué falta |
|---|---|---|---|
| Menú principal con Modo Historia | Sí | `src/PantallaInicio/PantallaInicioJFrame.java` | Tiene un botón visual que abre la selección del modo historia. |
| Menú principal con Enfrentamiento | Sí | `src/PantallaInicio/PantallaInicioJFrame.java` | Tiene un botón visual que abre la selección de enfrentamiento. |
| Menú principal con Descripción de personajes | Sí | `src/PantallaInicio/PantallaInicioJFrame.java` | Tiene un botón visual que abre la pantalla de información. |
| Menú principal con Información/Ayuda | Sí | `src/PantallaInicio/PantallaInicioJFrame.java` | Tiene un botón visual que abre la ayuda. |
| Menú visual e intuitivo | Parcial | `src/PantallaInicio/PantallaInicioJFrame.java` | Los botones usan imágenes y navegación directa, pero los botones no tienen texto accesible visible ni nombres de ayuda para identificar su función. |
| Hay 15 luchadores | Sí | `datos/personajes.txt`, `src/Clases/Personaje.java` | Se cargan 15 registros en la lista de personajes. |
| Orden de personajes del enunciado | Parcial | `datos/personajes.txt` | El fichero sí está en el orden solicitado, pero las pantallas de selección enlazan algunos nombres con imágenes o variables equivocadas; hay que comprobar y corregir la selección visual. |
| Datos básicos de los personajes | Sí | `datos/personajes.txt`, `src/Clases/Personaje.java` | Existen nombre, nacionalidad, edad, estatura, peso y descripción, con getters y setters. Hay caracteres mal codificados en varios textos. |
| Atributos Potencia, Velocidad y Físico | Sí | `datos/personajes.txt`, `src/Clases/Personaje.java` | Existen los tres atributos y los valores de ejemplo revisados coinciden: Ryu 30/29/31, Ken 32/31/27, Guile 34/25/31, Chun-Li 20/35/35, Honda 40/20/30 y M.Bison 34/32/34. |
| Descripción/historia de cada personaje | Sí | `datos/personajes.txt`, `src/Clases/Personaje.java` | Todos los registros tienen una descripción HTML. La codificación de caracteres debe revisarse para que se muestre correctamente. |

### Observaciones de esta parte

- `PantallaInicioJFrame` carga los datos desde `datos/personajes.txt`.
- `InfoPersonajesJFrame` permite seleccionar personajes en un `JComboBox` y muestra sus datos.
- En `ElegirPersonajeJFrame` y `ElegirPersonajeEnfrentamientoJFrame` hay nombres de botones e imágenes que no coinciden en algunos casos. Se comprobará con detalle en la parte de modos.
- No se ha modificado código Java.

## TAREAS DE AUDITORÍA

- [x] Auditoría parcial: menú principal y personajes.
- [ ] Auditoría: combate.
- [ ] Auditoría: modo historia.
- [ ] Auditoría: modo enfrentamiento.
- [ ] Auditoría: descripción de personajes.
- [ ] Auditoría: ayuda e información.
- [ ] Auditoría: usabilidad, accesibilidad y extras.
- [ ] Tabla final de requisitos.
- [ ] FASE 2: implementación, solo después de confirmar la auditoría.
- [ ] FASE 3: revisión final.

- SIGUIENTE TAREA: Auditar las clases de combate y documentar el resultado en este archivo.
- NOTAS: La auditoría se está haciendo por partes. No se ha cambiado ninguna clase Java. Existe un archivo sin seguimiento llamado `Nuevo Documento de texto.txt`; se conserva sin modificar.

### Parte revisada: combate

| Requisito | ¿Cumple? | Archivo/clase donde está | Qué falta |
|---|---|---|---|
| Vida inicial 100 y cansancio inicial 100 | No | `src/ModoHistoria/Combate1JFrame.java` a `Combate15JFrame.java` | Las clases no tienen variables de vida ni cansancio. |
| Acciones Atacar, Defender y Descansar | No | `src/ModoHistoria/Combate1JFrame.java` a `Combate15JFrame.java` | Solo existe el botón de volver; no hay botones de acciones. |
| Valor aleatorio entre 50% y 100% del atributo | No | Clases de combate | No hay cálculo ni uso de `Random`. |
| Reglas de Atacar | No | Clases de combate | No se resta cansancio ni vida y no se compara el ataque con la defensa. |
| Reglas de Defender | No | Clases de combate | No se gasta la mitad de la velocidad ni se redondea hacia arriba. |
| Reglas de Descansar | No | Clases de combate | No se recupera cansancio ni se contempla quedar indefenso. |
| Los 9 cruces Jugador/CPU | No | Clases de combate | No existe CPU, turno ni resolución de cruces de acciones. |
| Fallo por cansancio insuficiente | No | Clases de combate | No hay control de cansancio ni pérdida de turno. |
| Doble muerte y criterio de desempate | No | Clases de combate | No existe final de combate ni criterio documentado. |
| Fin por vida <= 0 o volver atrás | Parcial | Clases `Combate*.java` | El botón de volver existe, pero no hay final por vida porque no hay combate. El botón devuelve siempre a `ElegirPersonajeJFrame`, incluso desde el modo enfrentamiento. |
| Vida y cansancio con número y barra | No | Clases de combate | No hay etiquetas ni `JProgressBar`. |
| Luchador derrotado marcado | No | Clases de combate | No se marca ningún luchador derrotado. |
| CPU elige su acción | No | Clases de combate | No hay lógica de CPU. |
| Mensajes claros durante cada turno | No | Clases de combate | No hay mensajes ni registro de turnos. |

### Observaciones de esta parte

- Las clases `Combate1JFrame` a `Combate9JFrame` muestran una imagen y un escenario; `Combate10JFrame` a `Combate15JFrame` muestran principalmente el botón de volver y, en varios casos, no tienen imagen de combate.
- Las 15 ventanas usan el mismo destino de vuelta del modo historia, por lo que el modo enfrentamiento no tiene un flujo de combate independiente.
- El combate es el requisito obligatorio más prioritario para la FASE 2, pero no se implementará hasta terminar toda la auditoría y recibir la confirmación correspondiente.
- No se ha modificado código Java.

## TAREAS DE AUDITORÍA

- [x] Auditoría parcial: menú principal y personajes.
- [x] Auditoría parcial: combate.
- [ ] Auditoría: modo historia.
- [ ] Auditoría: modo enfrentamiento.
- [ ] Auditoría: descripción de personajes.
- [ ] Auditoría: ayuda e información.
- [ ] Auditoría: usabilidad, accesibilidad y extras.
- [ ] Tabla final de requisitos.
- [ ] FASE 2: implementación, solo después de confirmar la auditoría.
- [ ] FASE 3: revisión final.

- SIGUIENTE TAREA: Auditar el flujo del modo historia y documentarlo en este archivo.

### Parte revisada: modo historia

| Requisito | ¿Cumple? | Archivo/clase donde está | Qué falta |
|---|---|---|---|
| Al inicio solo se pueden elegir los 5 primeros personajes | No | `src/ModoHistoria/ElegirPersonajeJFrame.java` | Hay 15 botones activos y no existe ningún control de desbloqueo. |
| Se muestra información del personaje elegido | No | `src/ModoHistoria/ElegirPersonajeJFrame.java` | Al pulsar un botón se abre directamente una ventana de combate; no se muestra información del personaje. |
| Cinco rivales aleatorios sin repetir | No | `src/ModoHistoria/Combate1JFrame.java` a `Combate15JFrame.java` | No hay selección aleatoria, lista de rivales ni contador de combates. |
| Sexto combate contra M.Bison claramente indicado | No | Clases de modo historia | No existe secuencia de seis combates ni indicación del combate final. |
| Vida y cansancio vuelven a 100 entre combates | No | Clases de combate | No existen vida ni cansancio. |
| Rival derrotado desbloqueado durante la partida | No | Clases de modo historia | No existe estado de desbloqueo. |
| Derrota: aviso, vuelta atrás y reinicio del contador | No | Clases de modo historia | No hay resultado de combate, aviso ni contador que reiniciar. |
| Tras una derrota se puede elegir un inicial o desbloqueado | No | `ElegirPersonajeJFrame.java` | Todos los botones aparecen disponibles y no se conserva el estado de la partida. |
| Victoria final muestra el final de la historia | No | Clases de modo historia, `datos/personajes.txt` | No hay victoria final ni pantalla o texto de final de historia. |
| Victoria final desbloquea al personaje para próximas partidas | No | Clases de modo historia | No hay persistencia ni estado de desbloqueo. |
| Al salir se bloquean los desbloqueos temporales | No | Clases de modo historia | No existe estado temporal de partida ni limpieza al salir. |
| Navegación atrás del modo historia | Parcial | `ElegirPersonajeJFrame.java`, `Combate*.java` | El botón vuelve a una pantalla, pero las ventanas de combate siempre vuelven a `ElegirPersonajeJFrame` y no gestionan una partida real. |

### Observaciones de esta parte

- `ModoHistoriaJFrame` existe, pero no contiene una selección ni un flujo propio; el menú principal abre directamente `ElegirPersonajeJFrame`.
- La selección tiene variables de botón que no coinciden con sus imágenes o combates: por ejemplo, `btn_deejay` muestra CAMMY y abre `Combate6JFrame`, mientras `btn_cammy` muestra DEE JAY y abre `Combate4JFrame`; ocurre algo similar con `btn_bison` y `btn_chunli`.
- Los nombres de los botones no son visibles porque se usa `new JButton("")`, por lo que la identificación depende de la imagen.
- No se ha modificado código Java.

## TAREAS DE AUDITORÍA

- [x] Auditoría parcial: menú principal y personajes.
- [x] Auditoría parcial: combate.
- [x] Auditoría parcial: modo historia.
- [ ] Auditoría: modo enfrentamiento.
- [ ] Auditoría: descripción de personajes.
- [ ] Auditoría: ayuda e información.
- [ ] Auditoría: usabilidad, accesibilidad y extras.
- [ ] Tabla final de requisitos.
- [ ] FASE 2: implementación, solo después de confirmar la auditoría.
- [ ] FASE 3: revisión final.

- SIGUIENTE TAREA: Auditar el flujo del modo enfrentamiento y documentarlo en este archivo.
