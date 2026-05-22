rem #$Id: compile.bat,v 1.2 2009/08/26 04:29:21 babji Exp $

 
rem set JAVA_HOME=

if exist "%JAVA_HOME%\bin\java.exe"  goto JavaHome

if "%JAVA_HOME%"=="" goto noJavaHome

:noJavaHome

echo."
echo    Warning : Java_Home environment variable is not set.
echo              Please set the JAVA_HOME environment variable
echo              in setenv.bat file under bin directory.
echo."

pause

goto DONE

:JavaHome

rem ------------------------------------------
echo Setting the CLASSPATH done.
rem ------------------------------------------

set ATKT_HOME=..\..\..\..\..

set CLASSPATH=%JAVA_HOME%\lib\tools.jar;%JAVA_HOME%\lib\dt.jar;%JAVA_HOME%\jre\lib\rt.jar;.;%ATKT_HOME%\jars\AdventNetLauncher.jar;%ATKT_HOME%\jars\AdventNetLicense.jar;%ATKT_HOME%\conf;%ATKT_HOME%\jars\AdventNetUpdateManager.jar;%ATKT_HOME%\jars\swingall.jar;%ATKT_HOME%\jars\JimiProClasses.zip;%ATKT_HOME%\mibs\classes;%ATKT_HOME%\jars\AdventNetAgentRuntimeUtilities.jar;%ATKT_HOME%\jars\AdventNetAgentUIUtilities.jar;%ATKT_HOME%\jars\AdventNetJMXAgentTools.jar;%ATKT_HOME%\jars\AdventNetSNMPAgentTools.jar;%ATKT_HOME%\jars\AdventNetTL1AgentTools.jar;%ATKT_HOME%\jars\AdventNetSnmp.jar;%ATKT_HOME%\jars\AdventNetSnmpAgent.jar;%ATKT_HOME%\jars\AdventNetAgentUtilities.jar;%ATKT_HOME%\jars\AdventNetJmxAgent.jar;%ATKT_HOME%\jars\AdventNetTL1Editor.jar;%ATKT_HOME%\jars\AdventNetTL1.jar;%ATKT_HOME%\jars\AdventNetTL1Agent.jar;%ATKT_HOME%\jars\AdventNetRefImpl.jar;%ATKT_HOME%\jars\BuilderSwing.jar;%ATKT_HOME%\jars\javax.servlet.jar;%ATKT_HOME%\jars\com.sun.net.ssl.jar;%ATKT_HOME%\jars\org.mortbay.jetty.jar;%ATKT_HOME%\servlets;%ATKT_HOME%\jars\crimson.jar;%ATKT_HOME%\jars\jaxp.jar;%ATKT_HOME%\jars\xalan.jar;%ATKT_HOME%\jars\JMacs.jar;%ATKT_HOME%\jars\xml.jar;%ATKT_HOME%\jars\AdventNetUtils.jar;%ATKT_HOME%\jars\ApiUtils.jar;%ATKT_HOME%\jars\AdventNetLogging.jar;%ATKT_HOME%\jars\AdventNetAutoTestServer.jar;%ATKT_HOME%\jars\AdventNetAgentTestServer.jar;

set JAVA_COMPILER=NONE

:DONE

javac -d ..\bin *.java
