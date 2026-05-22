@echo off
rem ----------
rem Checking for JAVA_HOME
rem ----------
 
if exist "%JAVA_HOME%\bin\java.exe" set JAVA=%JAVA_HOME%\bin\java.exe

if exist "%JAVA%" goto JAVA_HOME_SET

        echo "ERROR: JAVA_HOME not set to a valid JDK!"
        goto DONE

:JAVA_HOME_SET


rem ----------------------------------------------------------------------------
rem SET THE AgentToolkit HOME
rem ----------------------------------------------------------------------------

cd ..\..\..
set TOOlKIT_HOME=.

rem ----------------------------------------------------------------------------
rem Setup the PATH, CLASSPATH, LIB
rem ----------------------------------------------------------------------------

set classpath=%JAVA_HOME%\jre\lib\rt.jar;.;.\examples\jmx\discovery\classes;%TOOlKIT_HOME%\jars\AdventNetJmxAgent.jar;%TOOlKIT_HOME%\jars\AdventNetAgentRuntimeUtilities.jar;%TOOlKIT_HOME%\jars\AdventNetLogging.jar;%TOOlKIT_HOME%\jars\org.mortbay.jetty.jar;%TOOlKIT_HOME%\jars\servlet.jar;%TOOlKIT_HOME%\jars\crimson.jar;%TOOlKIT_HOME%\jars\jaxp.jar;%TOOlKIT_HOME%\jars\xalan.jar;

set JAVA_COMPILER=NONE


rem -----------------------------------
rem RUN
rem -----------------------------------

echo "Starting Java..."
%JAVA% examples.jmx.discovery.TestClient %1 %2 %3 %4 %5 %6 %7 %8 %9

cd examples\jmx\discovery
