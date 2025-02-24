$javac = "C:\Program Files\Java\jdk-26.0.2\bin\javac.exe"
$java = "C:\Program Files\Java\jdk-26.0.2\bin\java.exe"

if (-not (Test-Path $javac)) {
    $javac = "javac"
    $java = "java"
}

New-Item -ItemType Directory -Force -Path "out\main", "out\test" | Out-Null

& $javac -d out\main src\main\java\lk\cs\ds\*.java src\main\java\lk\cs\ds\bench\*.java
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

& $javac -cp "out\main;lib\junit-platform-console-standalone-1.11.4.jar" -d out\test src\test\java\lk\cs\ds\*.java
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

& $java --enable-final-field-mutation=ALL-UNNAMED -jar lib\junit-platform-console-standalone-1.11.4.jar execute --class-path "out\main;out\test" --scan-class-path --details=tree
