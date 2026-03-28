# Transferencia - Sistema de Gestion (Java Swing)

Aplicacion de escritorio en Java Swing para gestionar empleados y productos de una tienda universitaria.

## Caracteristicas

- Gestion de empleados (crear, listar y reporte visual)
- Gestion de productos (crear, listar y reporte visual)
- Vista "Sobre nosotros" con informacion del autor y la universidad
- UI basada en `JFrame` + `JDesktopPane` + `JInternalFrame`
- Modelo MVC para separar logica de negocio, controladores y vistas

## Stack tecnico

- Java (configurado en `pom.xml` con source/target `25`)
- Maven
- Swing (`javax.swing`)

## Estructura del proyecto

```text
src/main/java/org/universidad/
  App.java
  controller/
    MainController.java
    EmployeeController.java
    ProductController.java
  model/
    employee/
    product/
  view/
    main/
    employee/
    product/
    base/
src/main/resources/images/
```

## Requisitos

- JDK 25 instalado (o ajustar `pom.xml` a tu version de Java)
- Maven instalado y disponible en PATH (`mvn`)

> Nota: en este entorno `mvn` no estaba disponible, por eso no se pudo ejecutar la compilacion desde terminal.

## Ejecutar el proyecto

Desde la raiz del proyecto:

```powershell
mvn clean compile
mvn exec:java -Dexec.mainClass="org.universidad.App"
```

Si no tienes el plugin `exec-maven-plugin` configurado, puedes ejecutar por clase principal despues de compilar:

```powershell
mvn clean package
java -cp target/classes org.universidad.App
```

## Ejecutar pruebas

```powershell
mvn test
```

## Recursos graficos

Las imagenes usadas por la UI estan en:

- `src/main/resources/images/complete-logo.png`
- `src/main/resources/images/menu-logo.png`
- `src/main/resources/images/edit-icon.png`
- `src/main/resources/images/delete-icon.png`
- `src/main/resources/images/fotito.jpg`

## Flujo funcional rapido

1. Abrir menu **Empleados** o **Productos**.
2. Registrar un nuevo elemento.
3. Consultar tabla de gestion.
4. Ver reporte visual por modulo.



## Autor

Proyecto academico de Universidad Compensar.

