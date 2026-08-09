# Laboratorio de Android Studio - Entrega 1

**Desarrollador:** Sergio Eduardo Tepaz Vela  
**Carné:** 25787  
**Institución:** Universidad del Valle de Guatemala  
**Tema Asignado:** Deporte y salud 

---

## 📝 Descripción del Proyecto
Esta es la primera entrega del laboratorio de Android Studio utilizando Jetpack Compose. El objetivo principal de este proyecto es establecer una arquitectura de carpetas escalable (separando datos de interfaz) y construir componentes visuales reutilizables siguiendo las mejores prácticas y convenciones del framework.

La aplicación renderiza una lista de artículos enfocados en el tema de "Deporte y salud", demostrando el uso de Layouts (`Row`, `Column`, `Box`) y la inyección de datos a través de parámetros.

---

## 🗂️ Estructura de Paquetes
El proyecto fue construido desde cero utilizando la plantilla "Empty Activity" y sigue esta estructura estandarizada:

*   **`model/`**: Contiene las entidades del dominio. Aquí vive la `data class Article` que define las propiedades de cada publicación (autor, título, extracto, minutos de lectura, fecha, color de miniatura y avatar).
*   **`data/`**: Funciona como la fuente de contenido. Contiene la lista tipada `healthAndSportsArticles` con tres artículos de prueba instanciados para poblar la interfaz.
*   **`ui/components/`**: Contiene las piezas reutilizables de la interfaz gráfica. Cada componente es una función `@Composable` independiente.
*   **`ui/screens/`**: Contiene la pantalla completa (`DeportesScreen`) que ensambla los componentes y recorre la colección de datos.
*   **`ui/theme/`**: Configuración de tema generada por la plantilla de Android Studio (intacta).

---

## 🛠️ Componentes Implementados

1.  **`ArticuloItem`**: Un componente complejo que anida múltiples `Row` y una `Column`. Muestra la información detallada del artículo, incluyendo avatares y miniaturas de color fijo.
2.  **`CustomTopBar`**: Barra superior de navegación dividida en dos bloques, mostrando el logo, título de la aplicación, texto de acción y el avatar del usuario activo.
3.  **`CategoryTabs`**: Fila de pestañas simuladas para la navegación por categorías, destacando visualmente la pestaña activa mediante el peso de la fuente y el color.

---

## 💡 Conceptos Clave y Convenciones Aplicadas

*   **Paso de Modificadores (Modifier):** Todos los componentes en `ui/components/` reciben un parámetro `modifier: Modifier = Modifier` (colocado después de los obligatorios). Este modificador se aplica **únicamente al contenedor más externo** del componente. Esto garantiza que el componente no fije su propio margen externo, permitiendo que la pantalla contenedora decida el espaciado y asegurando su total reusabilidad.
*   **Uso de `weight`:** Se implementó `Modifier.weight(1f)` en la columna central del `ArticleItem` para permitir que el texto ocupe todo el espacio sobrante de forma flexible, evitando que textos largos empujen la miniatura fuera de los límites de la pantalla.
*   **Inyección de Datos:** Ningún componente tiene textos quemados (hardcoded) en su interior. Toda la información entra por parámetro desde la pantalla principal que recorre la colección de datos.
