
# AeroMaintenance

## Descripción

AeroMaintenance es un sistema de gestión de mantenimiento aeronáutico desarrollado en Java, aplicando los principios y pilares de la programación orientada a objetos (POO).

El sistema permite administrar aeronaves comerciales y de carga, motores, técnicos, órdenes de mantenimiento, inspecciones y hangares mediante una interfaz de consola.

El proyecto implementa una arquitectura por capas, los patrones de diseño MVC y DAO, manejo de excepciones personalizadas y persistencia de datos mediante MySQL y JDBC.

## Funcionalidades

- Registrar y consultar aeronaves comerciales y de carga.
- Administrar la información de los motores de cada aeronave.
- Registrar y consultar técnicos de mantenimiento.
- Crear y consultar órdenes de mantenimiento.
- Registrar y consultar inspecciones.
- Registrar y consultar hangares.
- Asignar aeronaves a hangares existentes.
- Generar reportes de aeronaves.
- Validar la capacidad máxima de los hangares.
- Evitar registros y asignaciones duplicadas.
- Manejar errores mediante excepciones personalizadas.
- Almacenar y recuperar información desde una base de datos MySQL.

## Tecnologías utilizadas

- Java (JDK 24).
- IntelliJ IDEA.
- MySQL.
- MySQL Workbench.
- JDBC.
- MySQL Connector/J 9.5.0.
- Git y GitHub.
- UML.

## Principios y conceptos de programación aplicados

### Abstracción

La clase abstracta `Aeronave` define los atributos y comportamientos comunes de las aeronaves comerciales y de carga.

### Encapsulamiento

Se utilizan atributos privados, métodos de acceso y validaciones en constructores y setters para proteger la integridad de los objetos.

### Herencia

Las clases `AeronaveComercial` y `AeronaveCarga` heredan los atributos y comportamientos de la clase `Aeronave`.

### Polimorfismo

El sistema permite trabajar con diferentes tipos de aeronaves mediante una referencia de tipo `Aeronave`, utilizando comportamientos específicos de cada subclase.

### Interfaces

La interfaz `Reportable` establece un contrato para la generación de reportes. Las interfaces DAO definen las operaciones de acceso a la base de datos.

### Relaciones entre clases

- Composición: una aeronave contiene dos motores.
- Agregación: un hangar contiene aeronaves que pueden existir independientemente.
- Asociación: una orden de mantenimiento relaciona una aeronave con un técnico.
- Asociación: una inspección está relacionada con una orden de mantenimiento.
- Dependencia: el sistema utiliza el generador de reportes y las interfaces DAO.
- Herencia: las aeronaves comerciales y de carga especializan la clase Aeronave.
- Realización: las clases implementan las interfaces correspondientes.

## Arquitectura del sistema

El proyecto utiliza una arquitectura por capas para separar las responsabilidades de presentación, lógica de negocio y acceso a datos.

| Package | Responsabilidad |
|---|---|
| bl.entities | Entidades y modelos del sistema. |
| bl.exceptions | Excepciones personalizadas. |
| bl.logic | Lógica de negocio y generación de reportes. |
| dl | Conexión y acceso a la base de datos mediante DAO. |
| ui | Interfaz de consola y controlador. |

## Patrones de diseño

### MVC (Model-View-Controller)

- Modelo: entidades y lógica de negocio del sistema.
- Vista: clase VistaConsola, encargada de mostrar información y recibir datos.
- Controlador: clase Controlador, encargada de coordinar las acciones del usuario con la lógica de negocio.

### DAO (Data Access Object)

El patrón DAO permite separar las operaciones de acceso a datos de la lógica de negocio.

El sistema cuenta con cinco interfaces DAO y sus respectivas implementaciones:

- AeronaveDAO.
- TecnicoDAO.
- OrdenMantenimientoDAO.
- InspeccionDAO.
- HangarDAO.

La clase ConexionBD centraliza la conexión con MySQL mediante JDBC.

## Manejo de excepciones

El sistema implementa las siguientes excepciones personalizadas:

- AeronaveNoEncontradaException.
- TecnicoNoEncontradoException.
- OrdenNoEncontradaException.
- RegistroDuplicadoException.
- HangarLlenoException.
- HangarNoEncontradoException.

También se utilizan excepciones estándar de Java para validar argumentos y manejar errores relacionados con la base de datos.

## Persistencia de datos

La información del sistema se almacena en una base de datos MySQL llamada `aeromaintenance`.

La base de datos está conformada por las siguientes tablas:

- aeronaves
- motores
- tecnicos
- ordenes_mantenimiento
- inspecciones
- hangares
- hangar_aeronave

Se utilizan llaves primarias, llaves foráneas, restricciones de integridad, consultas preparadas y transacciones para el registro de aeronaves y sus motores.

La información permanece almacenada después de cerrar y volver a ejecutar la aplicación.

## Estructura del proyecto

```text
AeroMaintenance/
├── src/
│   └── cr/ac/ucenfotec/
│       ├── bl/
│       │   ├── entities/
│       │   │   ├── Aeronave.java
│       │   │   ├── AeronaveComercial.java
│       │   │   ├── AeronaveCarga.java
│       │   │   ├── Motor.java
│       │   │   ├── Tecnico.java
│       │   │   ├── OrdenMantenimiento.java
│       │   │   ├── Inspeccion.java
│       │   │   ├── Hangar.java
│       │   │   └── Reportable.java
│       │   ├── exceptions/
│       │   │   ├── AeronaveNoEncontradaException.java
│       │   │   ├── TecnicoNoEncontradoException.java
│       │   │   ├── OrdenNoEncontradaException.java
│       │   │   ├── RegistroDuplicadoException.java
│       │   │   ├── HangarLlenoException.java
│       │   │   └── HangarNoEncontradoException.java
│       │   └── logic/
│       │       ├── SistemaMantenimiento.java
│       │       └── GeneradorReporte.java
│       ├── dl/
│       │   ├── ConexionBD.java
│       │   ├── AeronaveDAO.java
│       │   ├── AeronaveDAOImpl.java
│       │   ├── TecnicoDAO.java
│       │   ├── TecnicoDAOImpl.java
│       │   ├── OrdenMantenimientoDAO.java
│       │   ├── OrdenMantenimientoDAOImpl.java
│       │   ├── InspeccionDAO.java
│       │   ├── InspeccionDAOImpl.java
│       │   ├── HangarDAO.java
│       │   └── HangarDAOImpl.java
│       ├── ui/
│       │   ├── Controlador.java
│       │   └── VistaConsola.java
│       └── Main.java
├── lib/
├── .gitignore
├── db.properties.example
├── creacion_tablas.sql
├── UML_AeroMaintenance.pdf
└── README.md
```

## Requisitos de instalación

- JDK 24.
- IntelliJ IDEA.
- MySQL Server.
- MySQL Workbench o un cliente compatible con MySQL.
- MySQL Connector/J 9.5.0.

## Configuración y ejecución

### 1. Clonar el repositorio

Clonar o descargar el repositorio de GitHub y abrir el proyecto en IntelliJ IDEA.

### 2. Configurar Java

Configurar el JDK 24 en la estructura del proyecto.

### 3. Configurar la base de datos

Abrir MySQL Workbench, establecer una conexión con el servidor MySQL y ejecutar el archivo `creacion_tablas.sql`.

Este archivo permite crear la base de datos y las tablas necesarias para el funcionamiento del sistema.

### 4. Configurar JDBC

Verificar que MySQL Connector/J esté agregado a las dependencias del proyecto.

En caso de ser necesario, agregar la dependencia mediante Maven desde la configuración de librerías de IntelliJ IDEA:

```text
com.mysql:mysql-connector-j:9.5.0
```

### 5. Configurar las credenciales

Crear una copia del archivo `db.properties.example` con el nombre `db.properties` en la raíz del proyecto.

Configurar los datos de conexión correspondientes:

```properties
db.url=jdbc:mysql://localhost:3306/aeromaintenance
db.user=root
db.password=TU_CONTRASENA
```

Reemplazar los valores por las credenciales del servidor MySQL utilizado.

El archivo `db.properties` está excluido del control de versiones mediante `.gitignore` para proteger las credenciales de acceso.

### 6. Ejecutar la aplicación

Ejecutar la clase `cr.ac.ucenfotec.Main` desde IntelliJ IDEA, utilizando la raíz del proyecto como directorio de trabajo.

## Menú principal

1. Registrar aeronave.
2. Consultar aeronave.
3. Registrar técnico.
4. Mostrar técnicos.
5. Crear orden de mantenimiento.
6. Mostrar órdenes de mantenimiento.
7. Registrar inspección.
8. Mostrar inspecciones.
9. Registrar hangar.
10. Mostrar hangares.
11. Asignar aeronave a hangar.
12. Salir.

## Pruebas realizadas

Durante el desarrollo se realizaron pruebas funcionales para verificar:

- Conexión con MySQL.
- Registro y recuperación de información.
- Persistencia después de reiniciar la aplicación.
- Validación de registros duplicados.
- Validación de entidades inexistentes.
- Validación de capacidad máxima de hangares.
- Prevención de asignaciones duplicadas.
- Manejo de excepciones.
- Reversión de transacciones ante errores en el registro de motores.

## Diagrama UML

El proyecto incluye el archivo [Diagrama UML](UML_AeroMaintenance_Final.pdf), que representa las clases, interfaces y relaciones del sistema.

## Contexto académico

- Universidad: Universidad CENFOTEC.
- Carrera: Ingeniería en Software.
- Curso: Programación Orientada a Objetos.
- Profesor: Romario Salas Cerdas.
- Periodo académico: C3-2026.
- Proyecto: Portafolio de Evidencias - Avance Final.

## Autor

**Jose Daniel Castillo Cruz**

Estudiante de Ingeniería en Software.

Universidad CENFOTEC.


