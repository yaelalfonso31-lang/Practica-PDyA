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


SET ATKT_HOME=..\..\..\..\

set CLASSPATH=%JAVA_HOME%\lib\dt.jar;%JAVA_HOME%\jre\lib\rt.jar;.;%ATKT_HOME%\reference\shoppingcart\classes;%ATKT_HOME%\jars\JimiProClasses.zip;%ATKT_HOME%\classes;%ATKT_HOME%\jars\AdventNetSnmp.jar;%ATKT_HOME%\jars\AdventNetSnmpAgent.jar;%ATKT_HOME%\jars\AdventNetJmxAgent.jar;%ATKT_HOME%\jars\AdventNetAgentUtilities.jar;%ATKT_HOME%\jars\AdventNetAgentRuntimeUtilities.jar;%ATKT_HOME%\jars\AdventNetAgentToolkit.jar;%ATKT_HOME%\jars\AdventNetTL1.jar;%ATKT_HOME%\jars\AdventNetTL1Agent.jar;%ATKT_HOME%\jars\BuilderSwing.jar;%ATKT_HOME%\jars\xml.jar;%ATKT_HOME%\jars\jaxp.jar;%ATKT_HOME%\jars\crimson.jar;%ATKT_HOME%\jars\xalan.jar;%ATKT_HOME%\jars\javax.servlet.jar;%ATKT_HOME%\jars\org.mortbay.jetty.jar;%ATKT_HOME%\jars\AdventNetLogging.jar;
set JAVA_COMPILER=NONE
if exist "%JAVA_HOME%\bin\java.exe" goto JavaHome
echo Warning : JAVA_HOME environment variable is not set.
pause
goto Done
:JavaHome
%JAVA_HOME%\bin\javac -d . ..\src\*.java
:Done
