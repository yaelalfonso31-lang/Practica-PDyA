@echo off
call .\setenv.bat


cd ..



rem ## As java source compilation  needs "com/sun/tools/javac/Main.class" of lib/tools.jar, jdk should be set as JAVA_HOME. 
rem ## But if jre is set as JAVA_HOME, ClassNotFoundException will occur on source compilation.
rem ## Hence this check ....
rem
echo Info : Set JAVA_HOME without double quotes ....


if "%JAVA_HOME%"=="" goto END



if  exist "%java_home%\lib\tools.jar" goto DONE
if NOT exist "%java_home%\lib\tools.jar" goto toolserror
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
 
goto DONE

:DONE
"%JAVA_HOME%\bin\java" -mx200M com.adventnet.agent.compiler.jmxcompiler.JMXCompiler	


goto END

:END
cd bin


