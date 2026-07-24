# Manual Técnico — Jompare v1.0

## 1. Descripción del sistema

Jompare es una aplicación móvil Android diseñada para facilitar la comparación de teléfonos celulares. Su propósito es ayudar a personas con pocos conocimientos técnicos a comprender las características principales de diferentes dispositivos y elegir una opción adecuada según sus necesidades.

La aplicación presenta las especificaciones de los celulares de una forma sencilla, evitando que el usuario tenga que interpretar información demasiado técnica.

### Problema que resuelve

Muchas personas tienen dificultades para comparar celulares porque términos como procesador, memoria RAM, almacenamiento y rendimiento pueden resultar confusos. Jompare organiza esta información y permite visualizar dos dispositivos en una misma pantalla.

### Usuario objetivo

La aplicación está dirigida principalmente a usuarios que desean comprar o conocer celulares, pero que no poseen experiencia avanzada en tecnología.

### Alcance del MVP

La versión 1.0 incluye las siguientes funciones:

- Registro de usuarios.
- Inicio de sesión.
- Validación de correo electrónico y contraseña.
- Búsqueda de celulares por nombre o marca.
- Visualización de detalles de cada celular.
- Filtrado de celulares.
- Comparación de dos dispositivos.
- Almacenamiento local mediante Room.
- Operaciones CRUD de celulares.
- Pruebas unitarias, de integración y de interfaz.

La función de favoritos no forma parte del alcance de esta versión.

---

## 2. Arquitectura de la aplicación

Jompare utiliza una arquitectura organizada por capas para separar la interfaz, la lógica de la aplicación y el acceso a los datos.

### Diagrama de capas

```text
┌─────────────────────────────────────┐
│            Capa de interfaz         │
│ Activities, XML y RecyclerView      │
└─────────────────┬───────────────────┘
                  │
┌─────────────────▼───────────────────┐
│          Capa de lógica             │
│ Validaciones y control de acciones  │
└─────────────────┬───────────────────┘
                  │
┌─────────────────▼───────────────────┐
│            Capa de datos            │
│ Room, DAO, entidades y base de datos│
└─────────────────────────────────────┘