# Práctica de Pila con metodología TDD

Este repositorio contiene una implementación de la estructura de datos tipo **Pila (Stack)** 
utilizando la metodología de Desarrollo Guiado por Pruebas (TDD - Test-Driven Development). 
El objetivo del proyecto es asegurar la calidad y el correcto funcionamiento del software escribiendo 
las pruebas automatizadas antes del código fuente.

## Requisitos Implementados

A través de las distintas iteraciones de TDD se han cubierto los siguientes casos:
- Control de tamaño: Al apilar elementos de forma consecutiva (2 o 3 veces), 
el contador de tamaño de la pila se incrementa de forma unívoca (alcanzando un tamaño de 2 y 3 respectivamente).
- Gestión de límites (Desbordamiento): Si la pila se inicializa con un límite máximo (por ejemplo, 2 o 5), 
al intentar superar dicha capacidad apilando un elemento extra, el sistema interrumpe la ejecución 
lanzando una excepción de desbordamiento.

## Tecnologías Utilizadas
- Java (JDK de desarrollo)
- Maven (Gestor de proyectos y dependencias)
- JUnit 5 (Framework para pruebas unitarias automatizadas)

## Autor
Práctica desarrollada de forma individual como actividad formativa para el módulo de Programación
del Ciclo Formativo de Grado Superior en Desarrollo de Aplicaciones Multiplataforma (DAM)