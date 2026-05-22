@echo off
rem ----------------------------------------------------------------------------
rem Checking for JAVA_HOME
rem ----------------------------------------------------------------------------
 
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

set classpath=%JAVA_HOME%\jre\lib\rt.jar;.;.\examples\jmx\modelmbean\classes;%TOOLKIT_HOME%\jars\AdventNetSnmp.jar;%TOOLKIT_HOME%\jars\AdventNetSnmpAgent.jar;%TOOlKIT_HOME%\jars\AdventNetJmxAgent.jar;%TOOlKIT_HOME%\jars\AdventNetAgentUtilities.jar;%TOOlKIT_HOME%\jars\AdventNetAgentRuntimeUtilities.jar;%TOOlKIT_HOME%\jars\AdventNetLogging.jar;%TOOlKIT_HOME%\jars\org.mortbay.jetty.jar;%TOOlKIT_HOME%\jars\servlet.jar;%TOOlKIT_HOME%\jars\crimson.jar;%TOOlKIT_HOME%\jars\jaxp.jar;%TOOlKIT_HOME%\jars\xalan.jar;%TOOlKIT_HOME%\jars\AdventNetAgentWCF.jar;%TOOlKIT_HOME%\jars\webserver.jar;%TOOlKIT_HOME%\jars\jasper.jar;

set JAVA_COMPILER=NONE

echo "Starting Java..."
%JAVA% examples.jmx.modelmbean.ModelJmxAgent %1 %2 %3 %4 %5 %6 %7 %8 %9

cd examples\jmx\modelmbean
