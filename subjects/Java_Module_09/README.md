# Module 09
---

## ex00
### El Primer Perseguidor

* Un hilo es una unidad de ejecución de un programa.
* Java permite tener varios hilos corriendo "a la vez" (en paralelo real si hay varios núcleos, o intercalados si no los hay).
Normalmente, cuando ejecutas un programa Java, tienes un hilo principal:
```
Programa
   |
   └── main()
     
// Si creas hilos adicionales
Programa
   |
   ├── main()
   ├── Thread 1
   ├── Thread 2
   └── Thread 3

// Ahora varias partes del programa pueden ejecutarse de forma concurrente.
```
#### Forma A: ``extends Thread``
* Heredas de la clase ``Thread`` y sobreescribes el método `run()`, que contiene el código que ese hilo ejecutará.
```java
class Saludador extends Thread {
  public void run() {
    System.out.println("Hola desde un hilo");
  }
}

// en el main:
Saludador s = new Saludador();
s.start(); // lanza el hilo
```
#### Forma B: ``implements Runnable``
* Implementas la interfaz ``Runnable``, que solo exige el método ``run()``. Luego envuelves ese objeto en un ``Thread`` para lanzarlo.
```java
class Tarea implements Runnable {
  public void run() {
    System.out.println("Hola desde un hilo (Runnable)");
  }
}

// en el main:
Thread t = new Thread(new Tarea());
t.start();
```
#### ¿Por qué preferir ``Runnable``?
* Java no permite herencia múltiple de clases (solo puedes extender una clase), pero sí puedes implementar varias interfaces. 
* Si tu clase ya extiende otra cosa (por ejemplo, una clase de tu dominio), no podrías además extender ``Thread``.
* Con ``Runnable`` separas "qué hace la tarea" de "cómo se ejecuta en paralelo", lo cual es más flexible y sigue el principio de favorecer composición sobre herencia.
* La clave es entender que ``start()`` y ``run()`` no hacen lo mismo, aunque parezca que sí. ``start()`` le dice a Java: "Quiero que este objeto se ejecute en un hilo nuevo.", `run()` no estás creando un hilo nuevo, simplemente estás diciendo: "Ejecuta el método ``run()`` ahora mismo."

## ex01
### Runnable en vez de Thread
* Normalmente un programa Java empieza ejecutándose en un hilo principal llamado: ``main``.
* Aquí aparece una idea importante de diseño de Java, puedes hacer que una clase sea un hilo heredando de ``Thread``: MiClase -> Thread, pero Java solo permite `herencia de una clase`. Es decir, solo permite herencia de una clase.

En el EX0, tu clase **era un Thread.**
En el EX1, tu clase **representa una tarea que puede ejecutar un Thread.**

* ``Runnable`` es una interfaz de Java, puedes pensar en una interfaz como un contrato.
Cuando haces: ``class Informant implements Runnable``. Mi clase se compromete a proporcionar el comportamiento necesario para ser ejecutada como una tarea.
```java
class Informant implements Runnable {

  public void run() {
    // trabajo del informante
  }
}
// Fijate en algo importante Informant NO es Thread, es simplemente una clase que implementa Runnable.
Informant informant = new Informant();
new Thread(informant).start();
```
```
new Informant()
       ↓
    tarea
       ↓
new Thread(...)
       ↓
   Thread
       ↓
    start()
       ↓
nuevo hilo
       ↓
Informant.run()
```
## ex02
Aquí se ejecutan varios hilos ejecutándose al mismo tiempo. En este ejercicio vamos a repetir los aprendido en el EX1:
* **Runnable** = tarea
* **Thread** = quien ejecuta la tarea.
```
Tarea A → Thread A → start()
Tarea B → Thread B → start()
Tarea C → Thread C → start() 
```
* 3 hilos independientes, no significa que sean 3 programas diferentes, todos pertenecen al mismo programa Java, pero cada uno tiene su propio hilo de ejecución.
### ``start``no significa "ejecuta ahora mismo"
* Esto es importa, cuando hace ``threadA.start();`` java inicia el proceso de poner ese hilo en ejecución, pero el momento exacto en que ese hilo obtiene tiempo de CPU no está bajo tu control.
```
start()
  ↓
Thread preparado para ejecutarse
  ↓
scheduler decide cuándo ejecutarlo
  ↓
run()
```
* El scheduler es el componente que decide qué hilo obtiene tiempo de ejecución, no necesitas profundizar todavía en cómo funciona internamente. Lo importante para este ejercicio es: ``El orden exacto de ejecución de varios Threads no está garantizado.``
* No puedes predecir de forma fiable el orden exacto, se recomienda no intentar forzar el orden porque entonces estarías eliminando precisamente el comportamiento que quieres estudiar.
* Estás aprendiendo **Concurrencia** != **ejecución secuencial**

## ex03
### El Testigo que No Espera (join)
* Este ejercicio trata de cómo hacer que un hilo espere a que otro hilo termine.
```
EX0 → Thread + start()
EX1 → Runnable + Thread
EX2 → varios Threads ejecutándose concurrentemente
EX3 → join() para esperar a otro Thread
```
* El problema es que el hilo ``main`` lanza un hilo secundario y continúa su camino inmediatamente hasta terminar su propio código, sin importarle si el hilo secundario ya acabó o no.
* Aquí aparece ``join()`` significa, conceptualmente: "Espera a que este hilo termine", `join()` no detiene el otro hilo.
* ``Thread.sleep()`` hace que el hilo que lo llama duerma durante un tiempo.

```java
thread.start();
thread.join();
System.out.println("Interview finished.");
```
```
MAIN THREAD
     |
     | start()
     ↓
Interview Thread
     |
     | mensaje 1
     | mensaje 2
     | mensaje 3
     |
     | termina
     ↓
     └───────────────┐
                     ↓
MAIN               join()
                     |
                     ↓
               continúa
                     |
                     ↓
             "Interview finished."
```
#### ``sleep()`` y ``join()`` son diferentes
* ``sleep()`` el propio hilo se pausa durante un tiempo.
* ``join()`` el hilo que llama a `join()` espera a que otro Thread termine.
* El hilo que llama ``join()`` espera a que otro Thread termine.
```
Thread
  |
  +── sleep()
  |
  └── duerme temporalmente
  
 main
 |
 +── join()
 |
 └── espera a OTRO hilo
```

## ex04
* El objetivo de este ejercicio es no usar ``synchronized`` para ver qué ocurre cuando varios hilos modifican una variable `goldBars` sin protección.
* Ocurre cuando varios hilos acceden y modifican una misma variable compartida al mismo tiempo, sin ningún mecanismo de coordinación, y el resultado final depende del orden exacto (impredecible) en que se intercalan sus operaciones.
* ``join()`` espera a que termine un hilo, `synchronized` evita que varios hilos accedan simultáneamente a una sección crítica.

Si dos hilos ejecutan estos pasos entrelazados, puede pasar esto:
```java
Hilo A lee goldBars = 5
Hilo B lee goldBars = 5
Hilo A calcula 5 + 1 = 6, escribe goldBars = 6
Hilo B calcula 5 + 1 = 6, escribe goldBars = 6   ← ¡se pierde un incremento!
```
Esto se llama **race condition (condición de carrera).** Con 100 hilos compitiendo, el resultado final casi nunca es el esperado.

### ¿Qué hace ``synchronized``?
Cada objeto tiene asociado un monitor(también llamado `lock` o `candado intrínseco`). `synchronized` obliga a que solo un hilo a la vez pueda ejecutar el código protegido por ese monitor.
Los demás hilos que intenten entrar quedan **bloqueados(esperando)** hasta que el hilo que tiene el candado lo libere.

#### Método sincronizado
```java
public class Contador {
  private int valor = 0;

  public synchronized void incrementar() {
    valor++;   // sección crítica protegida
  }
}
// Aquí el candado usado es el del objeto this (la instancia de Contador). Si dos hilos llaman a incrementar() sobre el mismo objeto, se ejecutan uno después del otro, nunca al mismo tiempo.
```

#### Bloque sincronizado
```java
public class Contador {
  private int valor = 0;
  private final Object lock = new Object();

  public void incrementar() {
    synchronized (lock) {
      valor++;   // sección crítica protegida
    }
  }
}
```
* Puedes sincronizar solo la parte del método que realmente lo necesita (mejor rendimiento).
* Puedes usar un objeto de candado distinto a ``this``, evitando que código externo bloquee tu objeto sin querer.

## ex05
### La Caja Fuerte Blindada — synchronized
* Cuando tienes varios hilos ejecutándose al mismo tiempo y todos modifican **la misma variable**, pueden ocurrir problemas de concurrencia.
* ``synchronized`` permite establecer una especie de turno de acceso, solo un hilo puede ejecutar simultáneamente la sección protegida por el mismo monitor.

Un hilo entra, protegiendo una operación:
```
Hilo A → entra
Hilo B → espera
Hilo C → espera

// Cuando A termina
Hilo A → sale
Hilo B → entra
Hilo C → espera

// Después
Hilo B → sale
Hilo C → entra
Así evitas que varios hilos modifiquen simultáneamente el recurso compartido.
```
### El concepto importante: ``monitor``
Para entender ``synchronized``, tienes que conocer el concepto de monitor.
En java, cada objeto puede actuar como un monitor -> ``Object monitor = new Object();``
Puedes imaginarlo como una puerta con una única llave:
```
             MONITOR
                │
        ┌───────┴───────┐
        │               │
     Hilo A           Hilo B
        │               │
      tiene            espera
      la llave
```
### ``synchronized`` en un bloque
* Una de las formas más habituales.
```java
synchronized (objeto) {
    // sección crítica
}
```
* **sección crítica** es una parte del programa donde se accede a un recurso compartido y que no debería ser ejecutada simultáneamente por varios hilos.
```java
public void incrementar() {

  System.out.println("Preparando incremento");

  synchronized (this) {
    valor++;
  }

  System.out.println("Incremento terminado");
}
```
La sección crítica sería solamente:
```java
synchronized (this) {
    valor++;
}
```
* No necesitas necesariamente bloquear todo el método, es importante porque cuanto más código bloquees, menos concurrencia permites.
### ``synchronized`` en un método
* También puedes sincronizar directamente un método:
```java
public synchronized void incrementar() {
  valor++;
}
// Es equivalente conceptualmente a proteger el acceso mediante el monitor del objeto:
public void incrementar() {

  synchronized (this) {
    valor++;
  }
}
// La diferencia práctica es que con el método sincronizado todo el método queda protegido.
// Por ejemplo:
public synchronized void incrementar() {
  System.out.println("Empieza");
  valor++;
  System.out.println("Termina");
}
```