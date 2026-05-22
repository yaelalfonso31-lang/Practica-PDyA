@echo off
rem ----------
rem Checking for JAVA_HOME
rem ----------
 
if exist "%JAVA_HOME%\bin\java.exe" set JAVA=%JAVA_HOME%\bin\java.exe
if exist "%JAVA_HOME%\bin\javac.exe" set JAVAC=%JAVA_HOME%\bin\javac.exe

if exist "%JAVA%" goto JAVA_HOME_SET

        echo "ERROR: JAVA_HOME not set to a valid JDK!"
        goto DONE

:JAVA_HOME_SET

rem ---------------------------------
rem SET THE AgentToolkit HOME
rem ---------------------------------
SET TOOLKIT_HOME=..\..\..

rem -----------------------------------
rem Setup the EXAMPLE SOURCE DIRECTORY 
rem -----------------------------------

SET SRC=.
SET CLASSES=classes
SET JAVA_CLASSPATH=%JAVA_HOME%\lib\dt.jar;

rem -----------------------------------
rem Setup the PATH, CLASSPATH, LIB
rem -----------------------------------

set CLASSPATH=%JAVA_CLASSPATH%;%CLASSES%;%TOOLKIT_HOME%\jars\AdventNetJmxAgent.jar;%TOOLKIT_HOME%\jars\AdventNetAgentRuntimeUtilities.jar;%TOOLKIT_HOME%\jars\AdventNetLogging.jar;%TOOLKIT_HOME%\jars\org.mortbay.jetty.jar;%TOOLKIT_HOME%\jars\servlet.jar;servlets;%TOOLKIT_HOME%\jars\crimson.jar;%TOOLKIT_HOME%\jars\jaxp.jar;%TOOLKIT_HOME%\jars\xalan.jar;%TOOLKIT_HOME%\jars\AdventNetSnmp.jar;%TOOLKIT_HOME%\jars\AdventNetSnmpAgent.jar;


set JAVA_COMPILER=NONE

echo "compiling source files..."
%JAVAC% -d %CLASSES% %SRC%\*.java
:DONE
