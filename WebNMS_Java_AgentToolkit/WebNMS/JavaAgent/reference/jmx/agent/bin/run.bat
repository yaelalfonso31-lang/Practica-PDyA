@echo off
rem ----------
rem Checking for JAVA_HOME
rem ----------
 
if exist "%JAVA_HOME%\bin\java.exe" set JAVA=%JAVA_HOME%\bin\java.exe

if exist "%JAVA%" goto JAVA_HOME_SET

        echo "ERROR: JAVA_HOME not set to a valid JDK!"
        goto DONE

:JAVA_HOME_SET

cd ..\..\..\..\
set ATKT_HOME=.

rem -----------------------------------
rem Setup the PATH, CLASSPATH, LIB
rem -----------------------------------
set CLASSPATH=%JAVA_HOME%\lib\dt.jar;%JAVA_HOME%\jre\lib\rt.jar;%JAVA_HOME%\lib\tools.jar;.;%ATKT_HOME%\reference\jmx\agent\bin;%ATKT_HOME%\reference\shoppingcart\classes;%ATKT_HOME%\jars\JimiProClasses.zip;%ATKT_HOME%\classes;%ATKT_HOME%\jars\AdventNetSnmp.jar;%ATKT_HOME%\jars\AdventNetSnmpAgent.jar;%ATKT_HOME%\jars\AdventNetJmxAgent.jar;%ATKT_HOME%\jars\AdventNetAgentUtilities.jar;%ATKT_HOME%\jars\AdventNetAgentRuntimeUtilities.jar;%ATKT_HOME%\jars\AdventNetAgentToolkit.jar;%ATKT_HOME%\jars\AdventNetTL1.jar;%ATKT_HOME%\jars\AdventNetTL1Agent.jar;%ATKT_HOME%\jars\BuilderSwing.jar;%ATKT_HOME%\jars\xml.jar;%ATKT_HOME%\jars\jaxp.jar;%ATKT_HOME%\jars\crimson.jar;%ATKT_HOME%\jars\xalan.jar;%ATKT_HOME%\jars\javax.servlet.jar;%ATKT_HOME%\jars\AdventNetLogging.jar;%ATKT_HOME%\jars\jasper.jar;%ATKT_HOME%\jars\AdventNetAgentWCF.jar;%ATKT_HOME%\jars\webserver.jar;%ATKT_HOME%\jars\servlet.jar

set JAVA_COMPILER=NONE

rem -----------------------------------
rem RUN
rem -----------------------------------

echo "Starting Java..."
%JAVA% refimpl.shoppingcart.jmx.ShoppingCartAgent %*

cd reference\jmx\agent\bin

:Done
