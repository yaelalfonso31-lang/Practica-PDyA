

call .\setenv.bat

cd ..

%JAVA_HOME%\bin\java -mx200M com.adventnet.agent.compiler.tl1compiler.commandline.CmdLineTL1Compiler %*

cd bin
