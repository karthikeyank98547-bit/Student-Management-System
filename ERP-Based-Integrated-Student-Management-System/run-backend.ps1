$env:JAVA_HOME = "C:\Program Files\Java\jdk-23"
$env:PATH = "C:\Users\User\apache-maven-3.9.6\bin;" + $env:PATH
Set-Location "c:/Placement Training/IdeaProjects/erp-system/backend"
mvn spring-boot:run

