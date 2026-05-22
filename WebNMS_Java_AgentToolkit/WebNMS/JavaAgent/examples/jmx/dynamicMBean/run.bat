@echo off
rem ----------
rem Checking for JAVA_HOME
rem ----------
 
if exist "%JAVA_HOME%\bin\java.exe" set JAVA=%JAVA_HOME%\bin\java.exe

if exist "%JAVA%" goto JAVA_HOME_SET

        echo "ERROR: JAVA_HOME not set to a valid JDK!"
        goto DONE

:JAVA_HOME_SET


cd ..\..\..
rem -----------------------------------
rem SET THE AgentToolkit HOME
rem -----------------------------------
rem set TOOlKIT_HOME=..\..\..
set TOOlKIT_HOME=.
rem -----------------------------------
rem Setup the PATH, CLASSPATH, LIB
rem -----------------------------------

set classpath=%JAVA_HOME%\jre\lib\rt.jar;.;.\classes;%TOOlKIT_HOME%\jars\AdventNetJmxAgent.jar;%TOOlKIT_HOME%\jars\AdventNetAgentUtilities.jar;%TOOlKIT_HOME%\jars\AdventNetAgentRuntimeUtilities.jar;%TOOlKIT_HOME%\jars\AdventNetLogging.jar;%TOOlKIT_HOME%\jars\org.mortbay.jetty.jar;%TOOlKIT_HOME%\jars\servlet.jar;%TOOlKIT_HOME%\jars\crimson.jar;%TOOlKIT_HOME%\jars\jaxp.jar;%TOOlKIT_HOME%\jars\xalan.jar;examples\jmx\dynamicMBean\classes;%TOOlKIT_HOME%\jars\AdventNetAgentWCF.jar;%TOOlKIT_HOME%\jars\webserver.jar;%TOOlKIT_HOME%\jars\jasper.jar;


set JAVA_COMPILER=NONE

rem -----------------------------------
rem RUN
rem -----------------------------------

echo "Starting Java..."
%JAVA% examples.jmx.dynamicmbean.DynamicJmxAgent %*

cd examples\jmx\dynamicMBean
