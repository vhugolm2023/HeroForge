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