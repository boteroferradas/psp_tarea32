# Tarea 32 - Comparador de servicios

Aplicación que pide por consola 2 URLs y las compara, indicando cual de las dos tuvo menor tiempo de respuesta y cual de las dos tuvo mayor contenido de caracteres en la respuesta recibidia.

### Capturas de prueba

#### Dos URL válidas

![Validas](capturas/valid.png)

#### Una URL que funciona y otra que no

![Invalida](capturas/invalid.png)


### Declaracion de IA

Herramienta utilizada: Gemini

He reutilizado mi código de la Tarea 31, pero viendo que tenía que usar un bucle `for` para comprobar cada URL 3 veces, sabía que hacer una función era lo mejor para no repetir el código dos veces. Por curiosidad busqué si había forma de hacer una función que devolviera dos valores a la vez, para no tener que comprobar los ms y los caracteres en dos funciones distintas.

![IA](capturas/IA.png)

Con esa salida hice esta funcion, a la que hay que pasarle el cliente HTTP, la URL introducida por el usuario y el número de peticiones para hacer la media.

![Record 1](capturas/record2.png)
![Record 2](capturas/record.png)




