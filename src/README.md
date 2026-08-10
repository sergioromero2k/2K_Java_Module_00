# Module 08
---

## ex0
### Clases genéricas
* Una clase genérica es una "plantilla" que funciona con cualquier tipo, decidido en el momento de crear al objeto. En vez de escribir una clase para ``String``, otra para `Integer`, etc., escribes una sola vez un parámetro de tipo (por convención se usa `T`, ``E``, `K`, `V`...).
* Esto permite parametrizar los tipos de datos que maneja internamente. En lugar de atar la clase a un tipo específico (como ``String`` o ``Integer``) o usar ``Object`` (lo que obligaría a hacer castings manuales y arriesgarse a errores en tiempo de ejecución), utilizas un parámetro de tipo (convencionalmente ``T`` de Type). Java verifica los tipos en tiempo de compilación.
```java
class Container<T> {
  private T item;

  public Container(T item) {
    this.item = item;
  }

  public T getItem() {
    return item;
  }
}

// Uso:
Container<String> textContainer = new Container<>("Hola");
Container<Integer> numberContainer = new Container<>(100);
```
## ex1
## Múltiples parámetros de tipo (``class Nombre <K, V>``)
* Puedes usar más de una letra si la clase relaciona dos tipos distintos, se separan por comas dentro de los diamantes `<>`.
* Esto es muy útil cuando necesitas relacionar 2 o más datos de tipos potencialmente distintos (por ejemplo, una clave y un valor, o un nombre y una medida).

```java
class Pair<K, V> {
  private K key;
  private V value;

  public Pair(K key, V value) {
    this.key = key;
    this.value = value;
  }

  public K getKey() { return key; }
  public V getValue() { return value; }
}

// Uso:
Pair<String, Integer> pair = new Pair<>("Edad", 25); 
```
* Aquí `K` y `V` son independientes: cada instancia puede fijar tipos distintos para cada uno.

## ex2
### Métodos genéricos independientes (static <T> void metodo(T param))
* No necesitas que una clase sea genérica para declarar un método genérico, puedes definir el parámetro de tipo ``<T>`` justo antes del tipo de retorno método. Esto permite que un método estático que un método estático o de instancia acepte diferentes tipos en cada llamada, independiente de la clase que lo contenga.
```java
class Utilidades {
  public static <T> void mostrar(T item) {
    System.out.println("Valor: " + item);
  }

  public static <T> void mostrarArray(T[] items) {
    for (T item : items) {
      System.out.println("- " + item);
    }
  }
}

// Uso:
Utilidades.mostrar("texto");
Utilidades.mostrar(123);
Integer[] numeros = {1, 2, 3};
Utilidades.mostrarArray(numeros);
```

## ex3
### Bounded types
* A veces no quieres aceptar cualquier tipo, sino solo tipos que cumplan cierta condición (por ejemplo, que se puedan comparar). Se usa ``extends`` (aunque sea interfaz, en generics siempre se escribe `extends`).
* Si intentas usarlo con una clase que no implemente ``Comparable``, no compila. Eso es lo que pide tu restricción del ejercicio.
```java
class Comparador {
  public static <T extends Comparable<T>> T mayor(T a, T b) {
    return a.compareTo(b) > 0 ? a : b;
  }
}

// Uso:
System.out.println(Comparador.mayor(5, 10));            // 10
System.out.println(Comparador.mayor("ana", "zoe"));     // zoe
```

## ex4
### Wildcard ? extends (solo lectura, "Producer")
* En Java, los wildcards (?) se usan sobre todo con genéricos para hacer que un método pueda trabajar con diferentes tipos relacionados entre sí.
* ```List<? extends Number>``` significa "una lista de algún subtipo desconocido de `Number`" (puede ser `Integer`, `Double`, `Float`)
* Sirve para leer datos de forma flexible.

La idea clave es esta:
* ``? extends T`` → Producer → principalmente lees datos.
* ``? super T`` → Consumer → principalmente escribes datos.
* ``?`` → tipo completamente desconocido.

```java
static double sumar(List<? extends Number> lista) {
  double total = 0;
  for (Number n : lista) {
    total += n.doubleValue();
  }
  return total;
}

// Uso:
List<Integer> enteros = List.of(1, 2, 3);
List<Double> decimales = List.of(1.5, 2.5);
sumar(enteros);
sumar(decimales);
```
## ex5
### Wildcard ? super (solo escritura, "Consumer")
* ``List<? super Integer>`` significa "una lista de Integer o de algún supertipo de Integer" (Number, Object...). Sirve para escribir de forma flexible, aquí sí puedes usar ``.add()`` porque, sea cual sea el supertipo real de la lista, un ``Integer`` siempre "cabe" ahí. 
* Lo que pierdes es la lectura precisa: si sacas un elemento, el compilador solo te garantiza que es un ``Object``, no un ``Integer``.
* Si la lista produce datos para ti (tú solo lees) → ? ``extends``.
* Si la lista consume datos tuyos (tú solo escribes) → ? ``super``.
```java
static void agregar(List<? super Integer> lista, int valor) {
  lista.add(valor); // esto SÍ es seguro
}

// Uso:
List<Number> numeros = new ArrayList<>();
List<Object> objetos = new ArrayList<>();
agregar(numeros, 10);
agregar(objetos, 20);
```
