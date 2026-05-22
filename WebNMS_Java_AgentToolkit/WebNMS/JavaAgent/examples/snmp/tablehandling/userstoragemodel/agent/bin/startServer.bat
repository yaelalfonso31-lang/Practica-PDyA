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

rem -----------------------------------
rem Setup the PATH, CLASSPATH, LIB
rem -----------------------------------

set CLASSPATH=.;%TOOLKIT_HOME%\classes;%TOOLKIT_HOME%\jars\crimson.jar;%TOOLKIT_HOME%\jars\jaxp.jar;%TOOLKIT_HOME%\jars\xalan.jar;%TOOLKIT_HOME%\jars\AdventNetSnmpAgent.jar;%TOOLKIT_HOME%\jars\AdventNetSnmp.jar;%JAVA_HOME%\lib\classes.zip;classes;%TOOLKIT_HOME%\jars\AdventNetAgentRuntimeUtilities.jar


set JAVA_COMPILER=NONE

rem -----------------------------------
rem RUN
rem -----------------------------------

echo "Starting Java..."
%JAVA% examples.tables.userStorageModel.info.ServerInfoProvider
