@echo off

rem ----------

rem Checking for JAVA_HOME

rem ----------


rem set JAVA_HOME=c:\jdk1.2



echo Info : Set JAVA_HOME without double quotes ....

if exist "%JAVA_HOME%\bin\java.exe"  goto JavaHome


if "%JAVA_HOME%"=="" goto noJavaHome



echo ### Info : Set JAVA_HOME without double quotes ....

rem if  exist "%JAVA_HOME%\lib\tools.jar" goto JavaHome



if NOT exist "%JAVA_HOME%\lib\tools.jar" goto toolserror

:toolserror

echo."	

echo ###    !   WARNING   !  ###	

echo ### java source compilation  needs JAVA_HOME/lib/tools.jar

echo ### jdk only contains this jar and not jre.   

echo ### It seems that JRE is set as JAVA_HOME in this console now.      

echo ### Please correct this. If not so, NoClassDefFoundError may occur on source compilation.

echo ### This is only a warning message...                               

echo."	

pause

goto  proceed



:noJavaHome


echo."

echo    Warning : Java_Home environment variable is not set.

echo              please set the JAVA_HOME environment variable

echo              in AgentToolkit.bat file.

echo."

pause

goto END

:JavaHome


if NOT exist "%JAVA_HOME%\lib\tools.jar" goto toolserror

if exist "%JAVA_HOME%\lib\tools.jar" goto proceed



:proceed
set PATH=.\lib;%PATH%;


set CLASSPATH=%JAVA_HOME%\lib\tools.jar;.;.\jars\AdventNetNPrevalent.jar;.\jars\AdventNetLauncher.jar;.\jars\AdventNetLicense.jar;.\conf;.\jars\AdventNetUpdateManagerInstaller.jar;.\jars\AdventNetUtils.jar;.\jars\ApiUtils.jar;.\jars\AdventNetUI.jar;.\jars\crimson.jar;.\jars\xalan.jar;.\jars\jaxp.jar;.\jars\JimiProClasses.zip;.\images;.\jars\AdventNetAgentUIUtilities.jar;.\jars\AdventNetAgentUtilities.jar;.\jars\AdventNetAgentRuntimeUtilities.jar;


set JAVA_COMPILER=NONE


"%JAVA_HOME%\bin\java" -mx200M com.adventnet.tools.launcher.Launcher -c "conf"  -tools.licenseDir "conf"


:END
