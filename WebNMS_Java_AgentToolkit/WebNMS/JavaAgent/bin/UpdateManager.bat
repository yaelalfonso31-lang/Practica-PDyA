cd ..
 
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

set PATH=%PATH%;.\lib
set CLASSPATH=.\jars\AdventNetUpdateManagerInstaller.jar;.\jars\crimson.jar;.\jars\jaxp.jar;.\jars\JimiProClasses.zip;.\jars\xalan.jar;
set JAVA_COMPILER=NONE

%JAVA_HOME%\bin\java -Xmx100m com.adventnet.tools.update.installer.UpdateManager -u conf %*
cd bin



