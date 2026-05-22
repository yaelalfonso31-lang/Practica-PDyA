@echo off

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

set ATKT_HOME=..

set classpath=%classpath%;.;%ATKT_HOME%\jars\AdventNetSNMPAgentTools.jar

%JAVA_HOME%\bin\java.exe com.adventnet.agent.snmp.migration.ConfFileConversion

:DONE
