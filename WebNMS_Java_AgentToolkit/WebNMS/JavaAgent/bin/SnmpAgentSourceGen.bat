

call .\setenv.bat

cd ..

%JAVA_HOME%\bin\java -mx200M com.adventnet.agent.compiler.mibcompiler.commandline.CmdLineMibCompiler %*

cd bin
