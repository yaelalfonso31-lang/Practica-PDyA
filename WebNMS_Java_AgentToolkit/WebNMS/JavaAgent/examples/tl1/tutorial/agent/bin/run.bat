 
rem set JAVA_HOME=

if exist "%JAVA_HOME%\bin\java.exe"  goto JavaHome

if "%JAVA_HOME%"=="" goto noJavaHome

:noJavaHome

echo."
echo    Warning : Java_Home environment variable is not set.
echo              Please set the JAVA_HOME environment variable
echo."

pause

goto DONE

:JavaHome

rem ------------------------------------------
echo Setting the CLASSPATH done.
rem ------------------------------------------

set ATKT_HOME=..\..\..\..\..

set CLASSPATH=%JAVA_HOME%\jre\lib\rt.jar;.;%ATKT_HOME%\jars\AdventNetAgentRuntimeUtilities.jar;%ATKT_HOME%\jars\AdventNetAgentUtilities.jar;%ATKT_HOME%\jars\AdventNetTL1.jar;%ATKT_HOME%\jars\AdventNetTL1Agent.jar;%ATKT_HOME%\jars\AdventNetLogging.jar;

set JAVA_COMPILER=NONE

:DONE

java com.myCompany.myPackage.AdventNetTL1Agent %1 %2 %3 %4 %5 %6 %7 %8 
