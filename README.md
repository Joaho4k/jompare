# JOMPARE - Comparador de Especificaciones de Teléfonos Móviles

## 📝 1. Definición del Problema
En el mercado tecnológico actual, la oferta de teléfonos inteligentes es masiva. Los usuarios enfrentan serias dificultades al intentar elegir un dispositivo que se adapte a sus necesidades debido a:
* **Dispersión de la información:** Los datos técnicos se encuentran fragmentados en múltiples páginas web con formatos inconsistentes.
* **Complejidad técnica:** Las especificaciones de hardware a menudo se presentan de forma confusa para el consumidor promedio.
* **Falta de herramientas offline:** La mayoría de los comparadores actuales requieren conexión activa a internet, limitando su uso en zonas con conectividad reducida o dentro de tiendas físicas.

### Solución Propuesta
**JOMPARE** resuelve esta problemática ofreciendo una base de datos local robusta, una interfaz de usuario optimizada bajo los principios de *Material Design 3* y un sistema de comparación directa estructurado en una matriz limpia que facilita la toma de decisiones informadas de manera instantánea y 100% offline.

---

## 👥 2. Historias de Usuario (User Stories)

| ID | Como... | Quiero... | Para... | Criterios de Aceptación |
| :--- | :--- | :--- | :--- | :--- |
| **US-01** | Usuario general | Buscar un teléfono por su marca o modelo en una barra de búsqueda. | Encontrar rápidamente el dispositivo del que deseo conocer sus características. | * El sistema debe filtrar en tiempo real mientras se escribe.<br>* Si el teléfono no existe, debe mostrar un estado vacío amigable. |
| **US-02** | Usuario comprador | Seleccionar hasta 3 teléfonos simultáneamente y presionar "Comparar". | Ver una tabla comparativa que contraste sus componentes lado a lado. | * La pantalla de comparación debe alinear los componentes (RAM, CPU, Batería).<br>* Debe permitir el desplazamiento horizontal si las especificaciones son extensas. |
| **US-03** | Entusiasta tecnológico | Aplicar filtros avanzados (ej. solo pantallas OLED o más de 8GB de RAM). | Reducir el catálogo global solo a los dispositivos que cumplen mi estándar. | * Los filtros se pueden acumular.<br>* Debe incluir un botón para limpiar todos los filtros aplicados con un solo toque. |
| **US-04** | Usuario en movimiento | Utilizar todas las funciones de comparación dentro de un centro comercial sin señal. | Consultar los datos técnicos de inmediato sin consumir datos móviles ni depender de Wi-Fi. | * Toda la información del catálogo inicial debe cargarse desde el almacenamiento local sin requerir llamadas de red. |

---

## 🏗️ 3. Arquitectura del Software
La aplicación está construida siguiendo las guías oficiales de Google, implementando el **Patrón de Arquitectura MVVM (Model-View-ViewModel)**. El proyecto está dividido limpiamente en tres capas fundamentales para garantizar el desacoplamiento y la facilidad de mantenimiento:

* **Capa de UI (Views):** Actividades, fragmentos y diseños XML encargados exclusivamente de mostrar los datos al usuario mediante componentes de *Material Design 3*.
* **Capa de Lógica (ViewModel):** Retiene y prepara el estado de la interfaz de manera segura ante cambios de configuración (como la rotación de la pantalla al leer una tabla comparativa horizontal).
* **Capa de Datos (Repository):** Gestiona el acceso al catálogo técnico de dispositivos de forma asíncrona.

---

## 🛠️ 4. Tecnologías Elegidas y Frameworks
* **Lenguaje de Programación:** [Kotlin](https://kotlinlang.org/) (100% nativo), garantizando un código moderno, seguro y eficiente.
* **Persistencia de Datos Local:** [Room Database](https://developer.android.com/training/data-storage/room). Se eligió Room sobre soluciones Cloud (como Firebase) para garantizar el funcionamiento **100% offline** y optimizar las consultas relacionales del catálogo técnico mediante DAOs validados en tiempo de compilación.
* **Concurrencia:** [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) para realizar operaciones asíncronas en hilos secundarios (I/O) al consultar la base de datos de los teléfonos sin congelar la pantalla.
* **Diseño de Interfaz:** [Material Design 3](https://m3.material.io/) junto con componentes XML nativos avanzados para lograr una estética moderna y limpia.
* **Control de Versiones:** Git & [GitHub](https://github.com/) para el alojamiento y gestión del código fuente.

---

## 🚀 Funcionalidades Implementadas

Actualmente, el sistema de autenticación de **Jompare** se encuentra 100% operativo y cuenta con las siguientes características:

* **Pantalla de Login (`LoginActivity`):** Interfaz moderna diseñada con componentes de Material 3, esquinas redondeadas (`10dp`) y colores corporativos personalizados.
* **Pantalla de Registro (`RegisterActivity`):** Formulario dinámico que permite la creación de nuevas cuentas de usuario de forma local.
* **Base de Datos Local (Room Database):** Persistencia de datos segura utilizando un motor SQLite interno. Estructurado mediante Entidades, DAO y Base de Datos para evitar el uso de datos simulados o *hardcodeados*.
* **Validaciones en Tiempo Real:** Control estricto de errores mediante expresiones regulares (`Regex`) para el formato de correo electrónico y validación de longitud mínima (6 caracteres) para contraseñas, desplegando alertas visuales directas con `setError()`.
* **Navegación Segura:** Implementación de banderas de control de tareas (`FLAG_ACTIVITY_NEW_TASK` y `FLAG_ACTIVITY_CLEAR_TASK`) al iniciar sesión. Esto destruye la pila de navegación (*backstack*), impidiendo que el usuario regrese a las pantallas de login al usar el botón "Atrás" del dispositivo.

### 📸 Captura de la Aplicación
<img width="385" height="808" alt="Captura de pantalla 2026-06-26 073532" src="https://github.com/user-attachments/assets/076c7aaa-3b4e-4909-bf8e-ff6822918483" />

## 🔔 Notificaciones Locales (WorkManager)

La aplicación implementa notificaciones locales utilizando WorkManager, lo que permite ejecutar tareas en segundo plano de forma confiable incluso si la aplicación está cerrada.

📌 Funcionamiento
Al abrir la aplicación se programa una tarea diferida.
WorkManager ejecuta un Worker que genera una notificación.
Se utiliza NotificationChannel para compatibilidad con Android 8+.
En Android 13+ se solicita el permiso POST_NOTIFICATIONS.
📌 Propósito

Recordar al usuario que puede volver a la aplicación para revisar y comparar nuevos celulares registrados en la base de datos local.

## 🔄 Flujo de datos en la aplicación
UI (Activities / RecyclerView)
        ↓
ViewModel
        ↓
Repository
        ↓
Room Database (DAO)
        ↓
SQLite Local Storage
## 🧪 Cómo probar la aplicación
Abrir la aplicación en el emulador o dispositivo físico.
Registrar un usuario nuevo.
Iniciar sesión con las credenciales creadas.
Agregar un nuevo teléfono con sus especificaciones.
Verificar que aparece en la lista principal.
Editar un teléfono tocando un elemento del listado.
Eliminar un teléfono manteniéndolo presionado.
Esperar la notificación programada del sistema.
Verificar persistencia de datos al reiniciar la app.
## 📂 Control de Versiones

El proyecto fue gestionado utilizando Git y GitHub, con commits separados por funcionalidad:

Implementación de autenticación
Desarrollo del CRUD completo
Integración de RecyclerView
Implementación de notificaciones locales
Documentación del proyecto
## 🎯 Conclusión

Jompare demuestra la implementación de una arquitectura moderna en Android utilizando Room y MVVM, integrando funcionalidades completas de gestión de datos locales, validación de formularios y notificaciones, garantizando una experiencia de usuario fluida y completamente offline.

---

# 🔍 Buscador de Celulares

Jompare incorpora un buscador dinámico que permite localizar teléfonos por marca o modelo en tiempo real.

### Características
- Búsqueda instantánea mientras el usuario escribe.
- Filtrado por marca.
- Filtrado por modelo.
- Actualización automática del RecyclerView.
- Compatible con todos los teléfonos almacenados en Room Database.

---

# ⚖️ Comparación de Celulares

Una de las funcionalidades principales de Jompare es la comparación de dos dispositivos móviles.

### Funcionalidades

- Selección de dos celulares desde la lista principal.
- Comparación lado a lado.
- Visualización de imágenes según la marca del dispositivo.
- Comparación de:
  - Marca
  - Modelo
  - Procesador
  - Memoria RAM
  - Almacenamiento
- Resaltado automático de la mejor memoria RAM.
- Resaltado automático del mayor almacenamiento.
- Selección automática del ganador según las especificaciones técnicas.

---

# 🖼️ Imágenes por Marca

La aplicación muestra automáticamente una imagen representativa de la marca del celular durante la comparación.

Marcas soportadas:

- Samsung
- Apple
- Google
- Xiaomi
- Motorola
- OnePlus
- Honor
- Oppo
- Realme
- Vivo
- Nothing

En caso de que la marca no exista, la aplicación utiliza una imagen predeterminada.

---

# 🏆 Sistema de Evaluación

Durante la comparación, Jompare calcula automáticamente un ganador utilizando un sistema de puntuación.

Actualmente se consideran los siguientes criterios:

- Mayor memoria RAM.
- Mayor capacidad de almacenamiento.
- Procesadores de gama alta (Snapdragon Elite, Snapdragon Gen 3/4, Apple A18).

Al finalizar la comparación, la aplicación muestra automáticamente el dispositivo ganador o indica si existe un empate.

---

# 📸 Capturas Actualizadas

Agregar las siguientes capturas del funcionamiento de la aplicación:

- Pantalla de Login.
- Pantalla de Registro.
- Pantalla principal.
- Buscador funcionando.
- Agregar celular.
- Editar celular.
- Eliminar celular (AlertDialog).
- Comparación entre dos celulares.
- Resultado del ganador.
- Notificación local.

---

# 🚀 Funcionalidades Finales

Actualmente Jompare incorpora:

- ✅ Inicio de sesión.
- ✅ Registro de usuarios.
- ✅ Base de datos Room.
- ✅ CRUD completo.
- ✅ RecyclerView.
- ✅ Buscador en tiempo real.
- ✅ Comparación entre celulares.
- ✅ Imágenes por marca.
- ✅ Selección automática del ganador.
- ✅ Notificaciones locales mediante WorkManager.
- ✅ Persistencia completa de datos.
- ✅ Diseño basado en Material Design 3.

## 🎯 Conclusión

Jompare es una aplicación Android desarrollada bajo una arquitectura por capas utilizando Room Database para la persistencia local de datos y Material Design 3 para la interfaz de usuario. El proyecto implementa autenticación, operaciones CRUD completas, búsqueda dinámica, comparación inteligente de teléfonos móviles, notificaciones locales mediante WorkManager y almacenamiento completamente offline. Estas funcionalidades permiten ofrecer una experiencia de usuario moderna y facilitan la comparación de dispositivos móviles de forma rápida e intuitiva.


*Desarrollado con fines académicos y de ingeniería de software - 2026.*
