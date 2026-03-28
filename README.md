# POO-Tarea

---

## Clases

### Persona
Guarda el nombre, apellido y edad de una persona. Tiene un constructor para crear el objeto con esos datos y un método `mostrar()` que imprime todo en consola.

### Rectangulo
Representa un rectángulo con base y altura. Tiene dos métodos: `area()` que calcula el área y `perimetro()` que calcula el perímetro. En el main se compara cuál de los dos rectángulos tiene mayor área.

### Producto
Tiene el código, nombre y precio de un producto. El método `aplicarDescuento(porcentaje)` le resta al precio el porcentaje que se le pase. Se prueban dos productos con descuentos diferentes.

### Cuenta
Simula una cuenta bancaria con titular y saldo. Se puede depositar o retirar dinero, pero el método `retirar()` valida que no se pueda quedar en negativo, si no hay saldo suficiente simplemente avisa y no hace nada.

### Libro
Almacena el título, autor y número de páginas de un libro. El método `esLargo()` retorna true si el libro tiene más de 300 páginas. Se crean 3 libros y se muestra cuáles cumplen esa condición.

### Calculadora
Tiene los cuatro métodos básicos: `sumar`, `restar`, `multiplicar` y `dividir`. En el método dividir se valida que el segundo número no sea cero, si lo es se muestra un mensaje de error y retorna 0.

### Fecha
Guarda día, mes y año. El método `esValida()` revisa que el día esté entre 1 y 31 y el mes entre 1 y 12. Se prueban tres fechas, una válida, una inválida y una más.

---