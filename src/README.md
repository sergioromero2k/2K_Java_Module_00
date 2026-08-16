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
* Aquí aparece una idea importante de diseño de Java, puedes hacer que una clase sea un hilo heredando de ``Thread``: MiClase -> Thread, pero Java solo permite `herencia de una clase`. Es decir, solo permite herencia de una clase.
* 