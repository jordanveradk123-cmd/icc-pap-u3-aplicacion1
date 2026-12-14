# Carrera de Hilos - Buses

## Proyecto
es una carre a de buses que trabaja con hilos que avanzan solo, el primero que llega a l meta gana , los buses se puede cl;onar tanto para A como para B 
se le incorporo dos decoradores para hacer que un bus vaya mas rapido o normal.



### 1. Los hilos
Cada bus tiene su propio hilo que es la clase HiloCorredor.
Ese hilo lo único que hace es llamar a pista.avanzar que es el corredor  y
después dormirse un rato con Thread.sleep.

La Pista es la que tiene la lista de corredores y controla todo con
synchronized para que no se choquen los hilos cuando avanzan al mismo tiempo. Si no le ponía synchronized se me dañaba la posición
de los buses.

El Timer de Swing solo se encarga de repintar la ventana cada 30ms,
no mueve los buses los que se encargan de mover son los hilos.

### 2. Clonar buses (Prototype)
Para clonar no usé Cloneable.
Mejor se realizo un método copiar en Corredor que crea un bus nuevo
con los mismos datos misma posición, mismo color pero con otro nombre.



### 3. Velocidad con Decorator
Tenemos una interfaz Velocidad que solo tiene un método pausa.
Después tenemos  VelocidadNormal que devuelve un número random entre
60 y 160, esa es la velocidad base.

VelocidadRapida que es el decorador. Esa clase recibe
una Velocidad por dentro y lo que hace es devolver
base.pausa() / 3 es decir , duerme menos tiempo y por eso el bus
avanza más rápido.

El Corredor guarda un  atributo Velocidad velocidadque
empieza siendo new VelocidadNormal().

Cuando hago clic en un bus, en la ventana detecto en qué fila hice
clic y llamo a pista.acelerar(nombre).

Así no tengo que cambiar la clase Corredor ni hacer ifs por todos
lados, solo cambio el objeto velocidad que tiene adentro.


### 4. Dibujar el bus
Al principio eran cuadrados con fillRect, pero se le realizo un cambio por un
método dibujarBus que dibuja el cuerpo con fillRoundRect,
las ventanas blancas, las llantas negras y las luces. El bus es
el doble de largo que el cuadrado que había antes, por eso usé
Pista.LADO * 2.

### 5. Reiniciar
El botón reiniciar limpia la lista, interrumpe los hilos viejos
y vuelve a crear a A y B desde cero, pero les cambia los colores
para que se note que es otra carrera. Usa un booleano primary
para ir alternando los colores.

 

