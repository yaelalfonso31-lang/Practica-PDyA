@echo off
rem ----------
rem Checking for JAVA_HOME
rem ----------
 
if exist "%JAVA_HOME%\bin\java.exe" set JAVA=%JAVA_HOME%\bin\java.exe


if exist "%JAVA%" goto JAVA_HOME_SET

        echo "ERROR: JAVA_HOME not set to a valid JDK!"
        goto DONE

:JAVA_HOME_SET


rem -----------------------------------
rem SET THE AgentToolkit HOME
rem -----------------------------------


SET TOOLKIT_HOME=..\..\..\..\..\..\

set CLASSPATH=.;%TOOLKIT_HOME%\jars\AdventNetSnmp.jar;%TOOLKIT_HOME%\jars\AdventNetAgentUtilities.jar;%TOOLKIT_HOME%\jars\AdventNetSnmpAgent.jar;%TOOLKIT_HOME%\jars\AdventNetLogging.jar;%TOOLKIT_HOME%\jars\AdventNetAgentRuntimeUtilities.jar;%TOOLKIT_HOME%\jars\crimson.jar;%TOOLKIT_HOME%\jars\jaxp.jar;%TOOLKIT_HOME%\jars\xalan.jar
set JAVA_COMPILER=NONE
if exist "%JAVA_HOME%\bin\java.exe" goto JavaHome
echo Warning : JAVA_HOME environment variable is not set. 
pause
goto Done 
:JavaHome 
%JAVA_HOME%\bin\javac -d . ..\src\examples\snmp\tables\*.java ..\src\examples\tables\userStorageModel\info\*.java
:Done 
