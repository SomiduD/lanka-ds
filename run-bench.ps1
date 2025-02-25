$javac = "C:\Program Files\Java\jdk-26.0.2\bin\javac.exe"
$java = "C:\Program Files\Java\jdk-26.0.2\bin\java.exe"

if (-not (Test-Path $javac)) {
    $javac = "javac"
    $java = "java"
}

New-Item -ItemType Directory -Force -Path "out\main" | Out-Null
& $javac -d out\main src\main\java\lk\cs\ds\*.java src\main\java\lk\cs\ds\bench\*.java
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

& $java -cp out\main lk.cs.ds.bench.BenchmarkRunner
