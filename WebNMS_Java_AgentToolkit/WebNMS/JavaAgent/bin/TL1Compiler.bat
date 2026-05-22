

call .\setenv.bat

cd ..

%JAVA_HOME%\bin\java -mx200M com.adventnet.agent.compiler.tl1compiler.TL1Compiler

cd bin
