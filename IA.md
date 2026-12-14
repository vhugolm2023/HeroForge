# Uso de IA en el trabajo

IA utilizada: Claude.

---

### Usos de Hugo López Martínez (vhugolm2023)

#### Uso 1. JAR único con las dependencias (objetivo `-post-jar`)

**Qué necesitába.** Un único archivo `HeroForge-1.0.jar` que funcione solo, sin la carpeta `lib/` al lado. El JAR que genera NetBeans no incluye FlatLaf ni el driver de SQLite.

**Pregunta.** ```Cómo conseguir un único JAR con las dependencias dentro, sin la carpeta `lib/`, usando un objetivo `-post-jar` en `build.xml`. ```

![Pregunta 1](capturas/pregunta1-ia.png)

**Qué se usó.** Se pegó el `build.xml` resultante y se confirmo que estaba correcto. Está en `build.xml`, justo antes de `</project>`:

```xml
<target name="-post-jar">
    <jar destfile="${dist.dir}/HeroForge-1.0.jar">
        <zipfileset src="${dist.jar}" excludes="META-INF/*.SF META-INF/*.DSA META-INF/*.RSA module-info.class META-INF/versions/*/module-info.class"/>
        <zipfileset src="lib/flatlaf-3.7.2.jar" excludes="META-INF/*.SF META-INF/*.DSA META-INF/*.RSA module-info.class META-INF/versions/*/module-info.class"/>
        <zipfileset src="lib/sqlite-jdbc-3.54.1.0.jar" excludes="META-INF/*.SF META-INF/*.DSA META-INF/*.RSA module-info.class META-INF/versions/*/module-info.class"/>
        <manifest>
            <attribute name="Main-Class" value="es.izquierdofp.heroforge.Main"/>
            <attribute name="Multi-Release" value="true"/>
        </manifest>
    </jar>
</target>
```

**Justificación.**
- `-post-jar` es un nombre que NetBeans reconoce: se ejecuta solo al terminar de crear el JAR normal (al hacer *Clean and Build*).
- Cada `zipfileset src="..."` copia dentro del JAR nuevo el contenido de otro JAR: el del proyecto y las dos librerías.
- `excludes` deja fuera los archivos de firma (`.SF`, `.DSA`, `.RSA`), que dan error al mezclar JAR firmados, y los `module-info.class`, que se repiten entre librerías y no hacen falta.
- `Main-Class` indica qué clase arranca con `java -jar`.
- `Multi-Release: true` hace falta porque las librerías traen clases para varias versiones de Java en `META-INF/versions`.
- **Cómo lo comprobamos.** Copiamos `HeroForge-1.0.jar` solo, sin `lib/`, y lo ejecutamos con doble clic y con `java -jar`: se abre la ventana y la base de datos se crea en `C:\Users\<usuario>\.heroforge\heroforge.db`, no junto al JAR.

---

#### Uso 2. Imagen de aplicación con `jpackage`

**Qué necesitába.** Una carpeta con un `.exe` y el Java incluido, para que la aplicación funcione sin tener Java instalado.

**Qué falló.** Al ejecutar `jpackage` en el CMD salió:

```
"jpackage" no se reconoce como un comando interno o externo,
programa o archivo por lotes ejecutable.
```

**Pregunta:** ```Cómo crear con `jpackage` una imagen de aplicación con nombre, versión, autor e icono propios a partir del JAR, y por qué la consola no reconocía el comando `jpackage`.```

![Pregunta 2](capturas/pregunta2-ia.png)

**Qué se usó.** Se copió el JAR a una carpeta `entrada` y se llamó a `jpackage` con su ruta completa (el JDK está en `C:\Program Files\Java\jdk-21.0.12.1`):

```
"C:\Program Files\Java\jdk-21.0.12.1\bin\jpackage.exe" --type app-image --name HeroForge --app-version 1.0.0 --vendor "Hugo Lopez e Ilyes Ben Jaber" --icon recursos\heroforge.ico --input entrada --main-jar HeroForge-1.0.jar --main-class es.izquierdofp.heroforge.Main --dest instalador-app
```

**Justificación.**
- `--type app-image` crea solo la carpeta con la aplicación, no un instalador (el instalador lo hacemos después con Inno Setup).
- `--name`, `--app-version`, `--vendor` e `--icon` son el nombre, la versión 1.0.0, el autor y el icono propios que pide la rúbrica.
- `--input entrada` es la carpeta que solo contiene el JAR; `--main-jar` y `--main-class` dicen qué JAR y qué clase se arrancan.
- `--dest` es la carpeta donde se crea el resultado.
- El comando no se reconocía porque la carpeta `bin` del JDK no estaba en el `PATH` de esa consola; por eso se usa la ruta completa.
- **Cómo lo comprobamos.** Se creó `instalador-app\HeroForge` con `HeroForge.exe`, `app\` (JAR, `.cfg` y `.jpackage.xml`) y `runtime\`. Se ejecutó `HeroForge.exe` desde ahí y la aplicación se abrió.

---

#### Uso 3. Elección de la herramienta para el instalador

**Qué necesitába.** Saber con qué herramienta hacer el instalador de Windows, porque `jpackage --type exe` y `--type msi` necesitan WiX.

**Qué se comprobó.** En el CMD se buscó WiX con `where candle` y `where light` y no se encontró; tampoco había Inno Setup (`where iscc`).

**Pregunta:** ```Qué herramienta usar para crear el instalador de Windows y cómo comprobar si WiX o Inno Setup estaban instalados en el equipo.```

![Pregunta 3](capturas/pregunta3-ia.png)

**Qué se usó.** Se eligió la app-image de `jpackage` más **Inno Setup**, que el enunciado permite (con `instalador.iss` en el repositorio). Inno Setup 6.7.3 se instaló con `winget` usando la fuente `winget` (se rechazó la fuente `msstore`, que pedía aceptar condiciones). El compilador quedó en `C:\Users\victo\AppData\Local\Programs\Inno Setup 6\ISCC.exe`.

**Justificación.** WiX no estaba instalado y Inno Setup se instala con un solo comando y se configura con un script de texto, que se puede guardar en el repositorio. Se comprobó que `ISCC.exe` existe en esa ruta antes de seguir.

---

#### Uso 4. Script `instalador.iss` y compilación

**Qué necesitába.** Un instalador con asistente que copie la aplicación, cree la entrada del menú Inicio, aparezca en Configuración → Aplicaciones y permita desinstalar.

**Pregunta:** ```Cómo crear con Inno Setup un instalador a partir de la imagen de aplicación, con nombre, versión, autor, icono, entrada en el menú Inicio y desinstalador. ```

![Pregunta 4](capturas/pregunta4-ia.png)

**Qué se usó.** La IA propuso un script, el archivo `instalador.iss` del repositorio, tal cual quedó:

```
[Setup]
AppId={{7B1E4C52-3A9D-4F6B-8E21-5D0C9A6F1B34}
AppName=HeroForge
AppVersion=1.0.0
AppPublisher=Hugo Lopez e Ilyes Ben Jaber
DefaultDirName={autopf}\HeroForge
DefaultGroupName=HeroForge
PrivilegesRequired=lowest
OutputDir=instalador
OutputBaseFilename=HeroForge-1.0.0-setup
SetupIconFile=recursos\heroforge.ico
UninstallDisplayIcon={app}\HeroForge.exe
Compression=lzma
SolidCompression=yes
WizardStyle=modern

[Languages]
Name: "spanish"; MessagesFile: "compiler:Languages\Spanish.isl"

[Tasks]
Name: "desktopicon"; Description: "Crear un icono en el escritorio"; Flags: unchecked

[Files]
Source: "instalador-app\HeroForge\*"; DestDir: "{app}"; Flags: ignoreversion recursesubdirs createallsubdirs

[Icons]
Name: "{group}\HeroForge"; Filename: "{app}\HeroForge.exe"
Name: "{group}\Desinstalar HeroForge"; Filename: "{uninstallexe}"
Name: "{autodesktop}\HeroForge"; Filename: "{app}\HeroForge.exe"; Tasks: desktopicon

[Run]
Filename: "{app}\HeroForge.exe"; Description: "Abrir HeroForge"; Flags: nowait postinstall skipifsilent
```

Se compila con:

```
"C:\Users\victo\AppData\Local\Programs\Inno Setup 6\ISCC.exe" instalador.iss
```

**Justificación.**
- `AppId` es un identificador único de la aplicación, que Windows usa para registrarla y desinstalarla.
- `AppName`, `AppVersion` y `AppPublisher` son el nombre, la versión 1.0.0 y el autor que se ven en el asistente y en Configuración → Aplicaciones.
- `DefaultDirName={autopf}\HeroForge` es la carpeta de instalación y `PrivilegesRequired=lowest` hace que no pida permisos de administrador (se instala en `C:\Users\<usuario>\AppData\Local\Programs\HeroForge`).
- `OutputDir` y `OutputBaseFilename` fijan dónde se crea el instalador y su nombre; `SetupIconFile` y `UninstallDisplayIcon` ponen el icono propio.
- `[Files]` copia toda la carpeta de la imagen de aplicación (con el JAR y el `runtime`) a la carpeta de instalación.
- `[Icons]` crea el acceso directo del menú Inicio, el de desinstalar y el opcional del escritorio.
- `[Tasks]` ofrece el icono del escritorio, desmarcado por defecto; `[Run]` ofrece abrir la aplicación al terminar; `[Languages]` pone el asistente en español.
- **Cómo lo comprobamos.** La compilación terminó con `Successful compile` y creó `instalador\HeroForge-1.0.0-setup.exe`. Lo ejecutamos: el asistente salió en español, con nombre y versión, y al terminar la aplicación se abrió. Después comprobamos que HeroForge aparece en el menú Inicio con su icono y en Configuración → Aplicaciones como "HeroForge versión 1.0.0", con el editor "Hugo Lopez e Ilyes Ben Jaber". Las capturas están en `capturas/`.

---

#### Uso 5. Icono propio

**Qué necesitába.** Un icono `.ico` propio para el instalador y la aplicación.

**Pregunta:** ```Se pidió un icono original para el instalador, que incluyera la H de HeroForge. Se pidió después que recordara a un personaje concreto de Solo Leveling; la ia no lo hizo, porque son personajes con derechos de autor, la ia me propuso un caballero de armadura genérico. Se escogió ese icono.```

![Pregunta 5](capturas/pregunta5-ia.png)

**Qué se usó.** Un icono generado con un script de Python con la librería Pillow: un casco de caballero dorado, con la letra H recortada, sobre un fondo azul oscuro. Se guardó como `recursos/heroforge.ico` (varios tamaños) y se usa en `jpackage` (`--icon`) y en `instalador.iss` (`SetupIconFile`).

**Justificación.** Es un dibujo original, sin personajes ni marcas de terceros. Se comprobó que se ve en la ventana del instalador, en el menú Inicio y en Configuración → Aplicaciones.


---

### Usos de Ilyes Ben Jaber (ilyes-boss-06)

#### Uso 6. Resolución de errores durante la distribución

**Qué necesitaba.** Solucionar los errores que aparecieron durante las pruebas de generación y ejecución de la aplicación distribuida.

**Pregunta.** `Cómo interpretar y solucionar los errores que aparecen al ejecutar la aplicación distribuida y cómo comprobar si están relacionados con el empaquetado o con las dependencias.`

**Qué se usó.** Se utilizaron las explicaciones de la IA para identificar el origen de los errores y aplicar las correcciones necesarias en la configuración de distribución.

**Justificación.**
- Se utilizó la IA como ayuda para interpretar los mensajes de error.
- Se revisaron las posibles causas relacionadas con las dependencias y la ejecución.
- Se aplicaron las correcciones y se volvió a generar y ejecutar la distribución para comprobar que funcionaba.

---

#### Uso 7. Verificación de la aplicación instalada

**Qué necesitaba.** Comprobar que la aplicación instalada arranca correctamente y conserva su acceso a la base de datos.

**Pregunta.** `Cómo comprobar que la aplicación instalada arranca correctamente y conserva su acceso a la base de datos.`

**Qué se usó.** Los pasos de comprobación que propuso la IA: instalar `HeroForge-1.0.0-setup.exe`, abrir la aplicación desde el menú Inicio, crear un objeto de prueba, cerrarla y volver a abrirla. También estos dos comandos de PowerShell:

```powershell
Get-Item "$env:USERPROFILE\.heroforge\heroforge.db" | Select-Object FullName, LastWriteTime
Get-ChildItem "$env:LOCALAPPDATA\Programs\HeroForge" -Recurse -Filter *.db
```

**Resultado.**
- La aplicación se instaló en `C:\Users\<usuario>\AppData\Local\Programs\HeroForge` y arrancó.
- El objeto de prueba `Verificacion` seguía en la tabla después de cerrar y volver a abrir la aplicación.
- La base de datos está en `C:\Users\<usuario>\.heroforge\heroforge.db` y no hay ningún archivo `.db` en la carpeta del programa.

**Justificación.**
- Se utilizó la IA como ayuda para realizar la comprobacion en powershell.
- Se reviso de esa manera que funcionara la app como deberia.
