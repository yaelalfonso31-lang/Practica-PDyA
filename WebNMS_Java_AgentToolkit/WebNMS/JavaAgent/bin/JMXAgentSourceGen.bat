
call .\setenv.bat

cd ..

%JAVA_HOME%\bin\java -mx200M com.adventnet.agent.compiler.jmxcompiler.commandline.CmdLineJMXCompiler %*

cd bin
