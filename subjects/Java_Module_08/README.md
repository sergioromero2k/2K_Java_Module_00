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
* En java, los comodines (wildcards `?`) permiten trabajar con polimorfismo en tipos genéricos. Cuando utilizamos `? super T`, estamos definiendo un **lower-bounded wildcard** (comodín con límite inferior). Esto significa que el tipo aceptado es `T` o cualquier clase superclase de `T`.

La regla de oro para saber cuándo usar ``extends`` o ``super`` es el acrónimo **PECS**.
* ``Producer Extends(? extends T)`` si tu estructura de datos produce datos (es decir, solo vas a leer o extraer elementos de ella), usa `extends`. Al leer, sabes como mínimo que los elementos son de tipo `T`. Sin embargo, no puedes escribir en ella porque Java no sabe el tipo exacto(podría ser una subclase específica y romperías la seguridad de tipos.).
* ```Consumer Super(? super T)``` si tu estructura de datos consume datos(es decir, vas a escribir o añadir elementos en ella), usa ``super``.

| Sintaxis                  | Significado                                 |
| ------------------------- | ------------------------------------------- |
| `<T>`                     | Tipo genérico sin restricción               |
| `<T extends X>`           | `T` debe ser `X` o cumplir esa restricción  |
| `?`                       | Tipo desconocido                            |
| `? extends X`             | Algún subtipo de `X`; normalmente leer      |
| `? super X`               | `X` o algún supertipo; normalmente escribir |
| `Caja<?>`                 | Caja de un tipo desconocido                 |
| `List<? extends Caja<?>>` | Lista de cajas de cualquier tipo            |

#### Number y sus subtipos
```
Number
├── Byte
├── Short
├── Integer
├── Long
├── Float
└── Double

List<? extends Number>
→ puede recibir List<Integer>
→ puede recibir List<Double>
→ puede recibir List<Float>
→ etc.
→ pero cada lista tiene UN tipo concreto.
```
#### Una lista de Integer o de cualquier SUPERCLASE de Integer.
```
Object
   ↑
Number
   ↑
Integer

List<Integer>
List<Number>
List<Object>

                    Object
                  /   |    \
             Number String Persona
                |
             Integer
```
### ¿Por qué aparece tanto Object?
Porque ``Object`` es la clase padre de prácticamente todas las clases de Java.
Por ejemplo:
* String
* Integer
* Double
* Persona
* Coche
* ArrayList
Todos heredan directa o indirectamente de: ``Object``.

## ex6
### Combinando todo (wildcards con tipos genéricos anidados)
Puedes combinar wildcards con clases genéricas ya creadas.
```java
class Caja<T> {
  private T contenido;
  public Caja(T contenido) { this.contenido = contenido; }
  public T getContenido() { return contenido; }
}

static int contarCajas(List<? extends Caja<?>> cajas) {
  return cajas.size();
}
```
## ex7
* La idea principal es entender por qué los genéricos y los arrays no encajan directamente en Java.
* **Type erasure** es el mecanismo que usa Java para implementar generics: en tiempo de compilación, toda la información sobre ``T`` se usa para comprobar tipos, pero luego se borra.
* Al compilar, ``T`` se reemplaza por `Object` (o por el bound si tiene uno), y el bytecode final no sabe nada sobre "genéricos". Es decir `List<String>` y `List<Integer>` son literalmente la misma clase en tiempo de ejecución: `List`.

Esto tiene una consecuencia directa con lso arrays. En Java, los arrays son **reificados** (covariantes y conscientes de su tipo en tiempo de ejecución): un array "sabe" de qué tipos es, y esa información se usa, por ejemplo, para lanzar ``ArrayStroException`` si intentas meter el tipo equivocado.
```java
class Almacen<E> {
    // private E[] datos = new E[5]; // ERROR de compilación
    // "Cannot create a generic array of E"
}
// Falla porque new E[5] necesitaría que la JVM supiera en tiempo de ejecución cuál es el tipo real de E para crear el array correcto, pero como E fue borrado por type erasure, el compilador no puede garantizar qué tipo de array crear.
```

### ¿Por qué ``Object[]`` sí funciona
* ``Object`` es la base de prácticamente todos los objetos en Java.
* Por tanto ``new Object[10]`` sí es perfectamente válido.
```
T[]
 ↑
casting
 ↑
Object[]
```
* Aquí aparece el ``unchecked cast``, porque Java no puede comprobar completamente durante la compilación que es `Object[]` sea realmente un `T[]`.
* Por eso aparece: ``@SuppressWarnings("unchecked")`` esto sirve para decirle sé que este casting no puede comprobarse completamente, pero en este contexto lo estoy haciendo de forma intencionada.

## ex8
### Interfaces genéricas (interface ``Nombre<T>``)
* Igual que una clase, una interfaz puede tener un parámetro de tipo:
```java
interface Repositorio<T> {
  void guardar(T item);
  T recuperar();
}
```
* Cualquier clase que la implemente debe decidir qué hace con ``T``: o fija un tipo concreto, o sigue siendo genérica y "pasa" el parámetro hacia arriba:
```java
class RepositorioSimple<T> implements Repositorio<T> {
    private T item;
    
    public void guardar(T item) {
        this.item = item;
    }
    
    public T recuperar() {
        return item;
    }
}
```
### Bounds múltiples (``<T extends ClaseA & InterfazB>``)
* Ya viste <T extends Comparable<T>> (un solo bound). 
* Pero puedes exigir que T cumpla varias condiciones a la vez, combinando una clase y una o más interfaces con &:
```java
class Animal {
  protected String nombre;
}

interface Volador {
  void volar();
}

// T debe ser un Animal Y además implementar Volador
class Aviario<T extends Animal & Volador> {
  private T habitante;

  void alojar(T animal) {
    this.habitante = animal;
    animal.volar(); // puedo llamar métodos de Animal y de Volador
  }
}
```
Reglas importantes sobre bounds múltiples:
* Si mezcla clase e interfaces, la **clase de be ir primero**: ``<T extends ClaseA & InterfazB>``, nunca al revés.
* Solo puede tener una clase como bound(Java no permite herencia múltiple de clases), pero varias interfaces: ``<T extends ClaseA & InterfazB & InterfazC>``.
* El compilador exige que cualquier tipo concreto que uses cumpla todas la condiciones simultáneamente.