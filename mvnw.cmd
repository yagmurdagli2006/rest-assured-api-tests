@echo off
rem Basit Maven Wrapper: Maven kurulu olmasa da "mvnw.cmd test" calisir.
rem Ilk calistirmada Maven 3.9.9'u %USERPROFILE%\.m2\wrapper altina indirir.
setlocal
set "MVN_VERSION=3.9.9"
set "MVN_BASE=%USERPROFILE%\.m2\wrapper"
set "MVN_HOME=%MVN_BASE%\apache-maven-%MVN_VERSION%"
if not exist "%MVN_HOME%\bin\mvn.cmd" (
  echo Maven %MVN_VERSION% indiriliyor, bir kez yapilir...
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ErrorActionPreference='Stop'; $d=$env:MVN_BASE; New-Item -ItemType Directory -Force -Path $d | Out-Null; $z=Join-Path $d 'maven.zip'; [Net.ServicePointManager]::SecurityProtocol=[Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -UseBasicParsing -Uri ('https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/'+$env:MVN_VERSION+'/apache-maven-'+$env:MVN_VERSION+'-bin.zip') -OutFile $z; Expand-Archive -Force -Path $z -DestinationPath $d; Remove-Item $z"
  if errorlevel 1 (
    echo Maven indirilemedi. Internet baglantisini kontrol edin.
    exit /b 1
  )
)
rem JAVA_HOME bir JDK gostermiyorsa kurulu Temurin JDK 17yi bul
if not exist "%JAVA_HOME%\bin\javac.exe" (
  for /d %%D in ("%ProgramFiles%\Eclipse Adoptium\jdk-17*") do set "JAVA_HOME=%%~fD"
)
if not exist "%JAVA_HOME%\bin\javac.exe" (
  echo JDK 17 bulunamadi. Eclipse Temurin JDK 17 kurun.
  exit /b 1
)
set "PATH=%JAVA_HOME%\bin;%PATH%"
rem Java, Windows sertifika deposunu kullansin (antivirus HTTPS taramasi icin)
set "MAVEN_OPTS=%MAVEN_OPTS% -Djavax.net.ssl.trustStoreType=Windows-ROOT"
call "%MVN_HOME%\bin\mvn.cmd" %*
exit /b %ERRORLEVEL%
