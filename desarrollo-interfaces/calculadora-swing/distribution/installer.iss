#define AppName "Calculadora Swing"
#define AppVersion "1.0.0"
#define AppExe "CalculadoraSwing.exe"

[Setup]
AppId=CalculadoraSwing-DAM2
AppName={#AppName}
AppVersion={#AppVersion}
DefaultDirName={autopf}\Calculadora Swing
DefaultGroupName={#AppName}
OutputDir=..\dist\installer
OutputBaseFilename=CalculadoraSwing-Setup
Compression=lzma
SolidCompression=yes
ArchitecturesAllowed=x64compatible
ArchitecturesInstallIn64BitMode=x64compatible
DisableDirPage=no
DisableFinishedPage=no
UninstallDisplayIcon={app}\{#AppExe}

[Files]
Source: "..\dist\{#AppExe}"; DestDir: "{app}"; Flags: ignoreversion
Source: "..\dist\calculadora-swing.jar"; DestDir: "{app}"; Flags: ignoreversion

[Icons]
Name: "{group}\{#AppName}"; Filename: "{app}\{#AppExe}"; WorkingDir: "{app}"
Name: "{group}\Desinstalar {#AppName}"; Filename: "{uninstallexe}"

[Run]
Filename: "{app}\{#AppExe}"; Description: "Abrir {#AppName}"; Flags: nowait postinstall skipifsilent
