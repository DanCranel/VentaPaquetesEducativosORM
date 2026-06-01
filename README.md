# 📚 Venta de Paquetes Educativos - ORM con JPA/Hibernate

[![Java](https://img.shields.io/badge/Java-17%2B-blue)](https://www.oracle.com/java/)
[![JPA](https://img.shields.io/badge/JPA-3.1-red)](https://jakarta.ee/specifications/persistence/3.1/)
[![Hibernate](https://img.shields.io/badge/Hibernate-6.4-green)](https://hibernate.org/)
[![H2 Database](https://img.shields.io/badge/H2-2.2-darkblue)](https://www.h2database.com/)

## 📖 Descripción del Proyecto

Este proyecto es una implementación práctica de un **sistema de gestión de ventas de paquetes educativos** utilizando **JPA (Jakarta Persistence)** e **Hibernate** como proveedor ORM. El objetivo es demostrar el diseño de un modelo de datos relacional desde el paradigma orientado a objetos, así como la creación de consultas avanzadas con **JPQL** (filtros, ordenamiento y paginación).

El caso de estudio simula una plataforma donde los clientes pueden comprar paquetes educativos impartidos por instructores, clasificados por categorías. Cada venta queda registrada asociando un cliente con un paquete específico.

---

## 🧱 Modelo de Datos (Entidades y Relaciones)

| Entidad | Descripción | Atributos principales |
|---------|-------------|------------------------|
| `Cliente` | Comprador del paquete | `idCliente`, `nombre`, `apellido`, `correo`, `telefono` |
| `Instructor` | Persona que imparte el curso | `idInstructor`, `nombre`, `apellido`, `especialidad` |
| `Categoria` | Clasificación del paquete | `idCategoria`, `nombre`, `descripcion` |
| `PaqueteEducativo` | Producto ofrecido | `idPaquete`, `nombre`, `descripcion`, `precio`, `duracionHoras` |
| `Venta` | Transacción de compra | `idVenta`, `fecha`, `total`, `cliente`, `paqueteEducativo` |

### Relaciones principales

```mermaid
erDiagram
    Cliente ||--o{ Venta : realiza
    PaqueteEducativo ||--o{ Venta : incluido_en
    Categoria ||--o{ PaqueteEducativo : clasifica
    Instructor ||--o{ PaqueteEducativo : imparte
