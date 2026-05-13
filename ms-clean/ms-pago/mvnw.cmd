@echo off
set MAVEN_WRAPPER_JAR=.mvn\wrapper\maven-wrapper.jar
set MAVEN_WRAPPER_PROPERTIES=.mvn\wrapper\maven-wrapper.properties

if not exist "%MAVEN_WRAPPER_JAR%" (
    for /f "tokens=2 delims==" %%a in ('findstr "wrapperUrl" "%MAVEN_WRAPPER_PROPERTIES%"') do set DOWNLOAD_URL=%%a
    mkdir ".mvn\wrapper" 2>nul
    curl -o "%MAVEN_WRAPPER_JAR%" "%DOWNLOAD_URL%"
)

java -jar "%MAVEN_WRAPPER_JAR%" %*
