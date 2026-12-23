param([string[]]$Tarefas)
$env:GRADLE_USER_HOME="$env:USERPROFILE\.mcreator\gradle"; $env:JAVA_HOME='C:\Program Files\Pylo\MCreator\jdk'
Set-Location "$env:USERPROFILE\MCreatorWorkspaces\talassofobia_teste"
& .\gradlew.bat @Tarefas --console=plain
"SAIDA $LASTEXITCODE"
