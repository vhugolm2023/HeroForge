# HeroForge

## 1. Temática y autores

HeroForge es una aplicación que permite gestionar las fichas de personaje de un club de rol de mesa. Permite crear personajes con su clase y rareza, controlar los objetos que llevan en el inventario y sus habilidades, para evitar fichas perdidas o errores como llevar más peso del permitido.

Autores:

- Hugo López Martínez - vhugolm2023
- Ilyes Ben Jaber - ilyes-boss-06

---

## 2. Capturas de la aplicación

![Ventana principal, tema claro](capturas/ventana-clara.png)

![Ventana principal, tema oscuro](capturas/ventana-oscura.png)

![Pestaña Objetos](capturas/objetos.png)

![Pestaña Inventario](capturas/inventario.png)

![Diálogo de personaje](capturas/dialogo-personaje.png)

![Diálogo de objeto](capturas/dialogo-objeto.png)

![Diálogo de inventario](capturas/dialogo-inventario.png)

![Diálogo de habilidad](capturas/dialogo-habilidad.png)

![Diálogo de catálogos](capturas/dialogo-catalogos.png)

![Confirmación al borrar](capturas/dialogo-confirmar.png)

![Ficha del personaje](capturas/ficha-personaje.png)

---

## 3. Requisitos del sistema

Estos son los requisitos necesarios según la forma de instalar HeroForge:

| Métodos de instalación | Requisitos |
|---|---|
| **Instalador** (`HeroForge-1.0.0-setup.exe`) | Windows 10 u 11 de 64 bits. No hace falta instalar Java, porque viene incluido. Se necesitan unos 165 MB de espacio libre. |
| **Archivo JAR** (`HeroForge-1.0.jar`) | Tener Java 21 instalado. Se puede usar en cualquier sistema operativo que tenga Java 21. |

---

## 4. Cómo se instala la aplicación

### Opción 1: Con el instalador

1. Descargar el archivo `HeroForge-1.0.0-setup.exe` desde la sección **Releases** del repositorio.
2. Abrir el archivo con doble clic. Es posible que aparezca un aviso de Windows SmartScreen porque el instalador no está firmado, pero no siempre ocurre. En caso de ocurrir, hay que pulsar **Más información** y después **Ejecutar de todas formas**.

   ![Aviso de SmartScreen](capturas/smartscreen-1.png)

   ![Botón Ejecutar de todas formas](capturas/smartscreen-2.png)

3. Selecciona dónde quieres instalar el programa. La carpeta que aparece por defecto es `C:\Users\<usuario>\AppData\Local\Programs\HeroForge`.

   ![Carpeta de destino](capturas/instalador-1.png)

4. Elige la carpeta del Menú Inicio donde se guardará el acceso directo.

   ![Carpeta del Menú Inicio](capturas/instalador-2.png)

5. Se puede marcar la opción para crear también un icono en el escritorio.

   ![Tareas adicionales](capturas/instalador-3.png)

6. Comprueba que está todo correcto y pulsa **Instalar**.

   ![Listo para instalar](capturas/instalador-4.png)

7. Cuando acabe la instalación, deja marcada la opción **Abrir HeroForge** para que se abra después de darle a **Finalizar**.

   ![Instalación completada](capturas/instalador-5.png)

8. Se abrirá HeroForge y ya se podrá utilizar la aplicación.

   ![Aplicación instalada](capturas/app-instalada.png)

### Comprobar que se ha instalado correctamente

Después de instalarlo, podemos comprobar que:

- HeroForge aparece en el Menú Inicio con su propio icono.

  ![Menú Inicio](capturas/menu-inicio.png)

- También aparece en **Configuración - Aplicaciones - Aplicaciones instaladas** con el nombre **HeroForge versión 1.0.0** y el editor "Hugo Lopez e Ilyes Ben Jaber". Desde ahí también se puede desinstalar.

  ![Configuración → Aplicaciones](capturas/configuracion-apps.png)

### Opción 2: usando el archivo JAR

1. Instala Java 21 en el ordenador.
2. Descarga `HeroForge-1.0.jar` desde la sección **Releases**.
3. Abre el archivo con doble clic. También puedes ejecutarlo desde el cmd con este comando:

```bash
java -jar HeroForge-1.0.jar
```

El archivo JAR ya incluye las librerías necesarias (FlatLaf y el driver de SQLite). Por eso, no hace falta tener una carpeta `lib` con él.

---

## 5. Uso básico

Al abrir HeroForge aparece la ventana principal con tres pestañas: **Personajes**, **Objetos** e **Inventario**.

### Personajes

- **Crear uno nuevo:** menú **Edición → Nuevo**. Hay que rellenar el nombre, la clase, el nivel y los atributos.
- **Editarlo o borrarlo:** seleccionarlo y usar **Edición → Editar** o **Eliminar**, o el clic derecho. Al borrar pide confirmación.
- **Buscar:** el campo de búsqueda de arriba filtra la tabla mientras se escribe.
- **Habilidades:** debajo de la tabla se ven las habilidades del personaje seleccionado. Se gestionan con los botones **Añadir**, **Editar** y **Quitar**.
- **Ficha del personaje:** **Ver → Ver ficha** abre su ficha (avatar, atributos, habilidades e inventario), que se puede exportar a un archivo `.txt`.

### Objetos

Con **Nuevo**, **Editar** y **Eliminar** se gestionan los objetos. Los colores indican la rareza:

| Color | Rareza |
|---|---|
| Gris | Común |
| Azul | Rara |
| Morado | Épica |
| Naranja | Legendaria |

### Inventario

**Nuevo** añade un objeto a un personaje, con la cantidad y si está equipado. La barra muestra el peso que llevará.

Reglas:

- El peso máximo es la **Fuerza × 5**.
- Solo se puede llevar equipada **un arma y una armadura**.
- Un personaje no puede tener el mismo objeto dos veces.

### Otras opciones

- **Archivo → Exportar a CSV** guarda en un archivo la tabla de la pestaña que esté abierta.
- **Ver → Tema oscuro** cambia entre el tema claro y el oscuro.

---

## 6. Configuración y administración

### Dónde se guardan los datos

HeroForge guarda la información en una base de datos SQLite dentro de la carpeta personal del usuario:

```text
C:\Users\<usuario>\.heroforge\heroforge.db
```

La primera vez que se abre la aplicación, se crean automáticamente la carpeta, el archivo, las tablas y algunos datos de prueba. La ubicación es la misma tanto si se instala con el instalador como si se usa el JAR.

### Hacer una copia de seguridad

1. Cierra HeroForge.
2. Copia el archivo `heroforge.db` a otro lugar, por ejemplo, a un pendrive o a la nube.

### Recuperar una copia de seguridad

1. Cierra HeroForge.
2. Copia el archivo de seguridad dentro de la carpeta `.heroforge`.
3. Sustituye el archivo `heroforge.db` que haya allí.

### Empezar desde cero

Si quieres borrar los datos y empezar de nuevo:

1. Cierra HeroForge.
2. Borra el archivo `heroforge.db` o cambia su nombre.
3. Abre otra vez la aplicación. Se creará una base de datos nueva con las tablas vacías y los datos de prueba.

### Desinstalar HeroForge

Se puede desinstalar desde **Configuración → Aplicaciones → Aplicaciones instaladas → HeroForge → Desinstalar**, o desde el acceso **Desinstalar HeroForge** del Menú Inicio.

Al desinstalar, solo se elimina la carpeta del programa. **La base de datos no se borra**, porque está guardada en la carpeta del usuario. Así, si se instala HeroForge otra vez, los personajes y los objetos seguirán estando ahí.

Si también quieres borrar esos datos, tendrás que eliminar manualmente la carpeta `.heroforge`.

---

## 7. Comparación de las formas de empaquetar la aplicación

Durante el desarrollo vimos varias formas de preparar HeroForge para compartirlo. Estas son sus diferencias:

| Método | ¿En qué consiste? | Ventajas | Inconvenientes | ¿Cuándo usarlo? |
|---|---|---|---|---|
| **JAR normal** | Es el JAR que crea NetBeans. Las librerías se guardan aparte, en una carpeta `lib`. | Es fácil de crear y ocupa poco espacio. | Hay que copiar también la carpeta `lib` y tener Java instalado. Si falta alguna librería, el programa no se inicia. | Para hacer pruebas mientras desarrollamos. |
| **JAR con dependencias** | Es un único JAR que incluye el programa y sus librerías. Se crea usando el objetivo `-post-jar` de `build.xml`. | Solo hay que copiar un archivo. Ocupa unos 13 MB. | Necesita Java 21. No tiene icono propio, acceso directo ni aparece en el Menú Inicio. Tampoco tiene desinstalador. | Para personas que ya tienen Java o para compartir el programa rápidamente. |
| **Imagen de aplicación (jpackage app-image)** | Es una carpeta que incluye un `.exe`, el JAR y Java (JRE). | No hace falta instalar Java y se puede abrir sin instalar el programa. Tiene nombre, versión e icono propios. | Ocupa unos 165 MB. Hay que copiar toda la carpeta y no crea accesos directos ni aparece en la lista de programas instalados. | Para probar el paquete o llevarlo en un pendrive. |
| **Instalador nativo (app-image + Inno Setup)** | Es un archivo `.exe` que instala la aplicación en Windows. | Tiene un asistente de instalación, crea accesos directos y aparece en la lista de aplicaciones para poder desinstalarlo. No necesita Java instalado. | Hay que preparar el archivo `instalador.iss` y compilarlo. Ocupa bastante y Windows SmartScreen puede mostrar un aviso si no está firmado. | Para entregar la aplicación a los usuarios. Es el método que usamos en la Release. |

En nuestro proyecto hemos usado el **JAR con dependencias** y el **instalador nativo creado con Inno Setup**. No usamos los formatos `exe` y `msi` de `jpackage` porque necesitan instalar WiX.

---

## 8. Qué contiene el paquete de instalación

Esta es la estructura de carpetas que crea `jpackage`. En el ejemplo se ha reducido el contenido de la carpeta `runtime` para que se vea mejor:

```text
HeroForge
+---HeroForge.exe
+---app
|       .jpackage.xml
|       HeroForge-1.0.jar
|       HeroForge.cfg
\---runtime
    +---bin
    +---conf
    +---legal
    \---lib
```

Cada parte tiene una función:

- **`HeroForge.exe`**: es el archivo que abrimos con doble clic. Tiene el icono y el nombre de la aplicación y se encarga de iniciar el Java que viene incluido.
- **`app/`**: contiene `HeroForge-1.0.jar`, que incluye la aplicación y sus librerías (unos 13 MB). También guarda `HeroForge.cfg`, con los datos necesarios para iniciar el programa, y `.jpackage.xml`, que es un archivo creado por `jpackage`.
- **`runtime/`**: contiene el Java (JRE) que necesita HeroForge. Gracias a esto, el programa puede funcionar aunque el equipo no tenga Java instalado. Dentro están `bin` (archivos para ejecutar Java), `conf` (configuración), `legal` (licencias) y `lib` (librerías de Java).


El instalador copia toda esta carpeta en `C:\Users\<usuario>\AppData\Local\Programs\HeroForge`. Después, crea los accesos directos y añade HeroForge a la lista de programas instalados.
