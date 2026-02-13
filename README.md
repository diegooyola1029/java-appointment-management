# Java Appointment Management System

Sistema de gestión de citas médicas desarrollado en Java 25 utilizando Maven como herramienta de construcción y JUnit 5 para pruebas unitarias.

Este proyecto tiene como objetivo demostrar buenas prácticas de desarrollo en Java, incluyendo separación por capas, validaciones centralizadas, manejo de excepciones personalizadas y pruebas unitarias.

---

## Descripción General

La aplicación permite:

- Registrar citas médicas
- Validar datos de entrada (nombre y teléfono)
- Buscar citas por identificador
- Cancelar citas
- Manejar errores mediante excepciones personalizadas

El almacenamiento de datos se realiza en memoria utilizando una lista, simulando un mecanismo básico de persistencia.

---

## Arquitectura del Proyecto


com.diego
│
├── model
│ └── Cita.java
│
├── service
│ ├── CitaService.java
│ └── ValidacionService.java
│
├── exception
│ ├── DatosInvalidosException.java
│ ├── CitaNoEncontradaException.java
│ └── CitaYaCanceladaException.java
│
└── Main.java


### Capas

- model: Contiene las entidades del dominio.
- service: Contiene la lógica de negocio y validaciones.
- exception: Contiene las excepciones personalizadas.
- Main: Punto de entrada de la aplicación.

---

## Principios Aplicados

- Separación de responsabilidades (Single Responsibility Principle)
- Encapsulamiento
- Centralización de validaciones
- Uso de excepciones personalizadas para control de flujo
- Diseño orientado a objetos
- Organización modular por paquetes

---

## Tecnologías Utilizadas

- Java 25
- Maven
- JUnit 5
- Git

---

## Instalación y Ejecución

### Clonar el repositorio

```bash
git clone https://github.com/TU_USUARIO/java-appointment-management.git
cd java-appointment-management
Compilar el proyecto
mvn clean compile
Ejecutar la aplicación

Desde un entorno como VS Code ejecutando la clase Main.java, o mediante:

mvn exec:java
Pruebas Unitarias

El proyecto incluye pruebas unitarias desarrolladas con JUnit 5 para validar:

Registro correcto de citas

Validaciones de nombre y teléfono

Búsqueda de citas existentes

Manejo de excepciones cuando la cita no existe

Manejo de excepciones cuando la cita ya fue cancelada

Para ejecutar las pruebas:

mvn clean test

Salida esperada:

Tests run: X, Failures: 0
BUILD SUCCESS
Validaciones Implementadas
Nombre

No puede ser null

No puede estar vacío

Teléfono

Solo puede contener números

Debe tener mínimo 8 dígitos

Manejo de Excepciones
Excepción	Descripción
DatosInvalidosException	Datos inválidos en validaciones
CitaNoEncontradaException	No se encuentra cita con el ID especificado
CitaYaCanceladaException	Intento de cancelar una cita ya cancelada
Ejemplo de Uso
CitaService citaService = new CitaService();

citaService.registrarCita(1, "Maria Lopez", "87654321", LocalDateTime.now());
citaService.cancelarCita(1);
Posibles Mejoras Futuras

Persistencia en base de datos (JPA / Hibernate)

API REST con Spring Boot

Cobertura de código con JaCoCo

Implementación del patrón Repository

Uso de DTOs

Manejo global de excepciones

Implementación de logging estructurado

Autor

Desarrollado por Diego Alejandro Oyola Padilla.
Proyecto académico y de práctica profesional en Java.

Licencia

Proyecto de uso educativo.
