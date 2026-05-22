
call .\setenv.bat
cd ..
@echo off
rem ----------
rem Checking for JAVA_HOME
rem ----------

rem set JAVA_HOME=c:\jdk1.2

if exist "%JAVA_HOME%\bin\java.exe"  goto JavaHome

if "%JAVA_HOME%"=="" goto noJavaHome

:noJavaHome

echo."
echo    Warning : Java_Home environment variable is not set.
echo              please set the JAVA_HOME environment variable
echo              in AgentToolkit.bat file.
echo."
pause

:JavaHome


rem set CLASSPATH=%JAVA_HOME%\lib\tools.jar;.;.\classes;.\conf;.\jars\AdventNetUpdateManager.jar;.\jars\AdventNetSnmp.jar;.\jars\AdventNetSnmpAgent.jar;.\jars\AdventNetAgentToolkit.jar;.\jars\swingall.jar;.\jars\crimson.jar;.\jars\xmlparser.jar;.\jars\jaxp.jar;.\jars\JimiProClasses.zip

set JAVA_COMPILER=NONE

%JAVA_HOME%\bin\java -mx200M com.adventnet.agent.webbrowser.BrowserPath
