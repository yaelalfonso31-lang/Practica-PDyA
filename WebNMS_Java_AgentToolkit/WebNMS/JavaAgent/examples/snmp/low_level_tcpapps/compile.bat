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
SET TOOLKIT_HOME=..\..\..\

rem -----------------------------------
rem Setup the EXAMPLE SOURCE DIRECTORY 
rem -----------------------------------

SET EXAMPLE_SRC=.
rem SET EXAMPLE_CLASS_DIR=..\classes

rem -----------------------------------
rem Setup the PATH, CLASSPATH, LIB
rem -----------------------------------


set CLASSPATH=%TOOLKIT_HOME%\jars\AdventNetSnmp.jar;%TOOLKIT_HOME%\jars\AdventNetSnmpAgent.jar;%TOOLKIT_HOME%\jars\AdventNetLogging.jar;

echo "compiling source files..."
%JAVAC% -d classes %EXAMPLE_SRC%\*.java
:DONE
