## Informe Final del Detective
---
### 1. ¿Qué es una condición de carrera?
* Una condición de carrera ocurre cuando varios hilos acceden y modificación los mismos datos tiempo, y el resultado depende del orden en que se ejecutan.
* Es difícil de detectar en pruebas normales porque el error no aparece siempre, a veces los hilos se ejecutan en un orden que produce el resultado correcto y otras veces se interrumpen en un momento diferente y aparece el bug.

### 2. ¿Qué problema resuelve ``synchronized``?
* ``synchronized`` permite controlar el acceso de varios hilos a una parte del código o a un recurso compartido, haciendo que solo un hilo pueda ejecutarla a la vez. De esta forma se evitan muchos problemas causados por las condiciones de carrera.
* Utilizar ``synchronized`` en exceso puede reducir el rendimiento, porque los hilos tienen que esperar para acceder a las partes protegidas. Además, si varios bloqueos se utilizan de forma incorrecta, puede producirse un **deadlock**: 2 o más hilos quedan esperando indefinidamente a que el otro libere un recurso.

### 3. ¿Qué pasaría en un banco?
Si un banco procesara transferencias simultáneas sin proteger correctamente los datos, podrían producirse errores graves. Por ejemplo, 2 operaciones podrían consultar al mismo tiempo el saldo de una cuenta y modificarlo basándose en un valor antiguo. 
Esto podría provocar que se pierda una transferencia, y que el saldo final sea incorrecto o incluso que se permita gastar más dinero del disponible.