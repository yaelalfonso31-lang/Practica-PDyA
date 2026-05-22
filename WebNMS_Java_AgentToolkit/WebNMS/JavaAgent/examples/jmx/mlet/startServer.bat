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

set JAVA_COMPILER=NONE


rem -----------------------------------
rem Setup the PATH, CLASSPATH, LIB
rem -----------------------------------

set CLASSPATH=%JAVA_HOME%\lib\dt.jar;.\jars\org.mortbay.jetty.jar;.\jars\servlet.jar;servlets;.\jars\jaxp.jar;.\jars\crimson.jar;.\jars\xalan.jar;.\jars\AdventNetAgentWCF.jar;.\jars\webserver.jar;.\jars\jasper.jar;
java org.apache.tomcat.startup.Tomcat -f etc/MLetServer.xml
cd examples\jmx\mlet
