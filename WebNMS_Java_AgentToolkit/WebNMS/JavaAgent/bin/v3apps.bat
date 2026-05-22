

call .\setenv.bat

cd ..

%JAVA_HOME%\bin\java -mx200M com.adventnet.agent.v3apps.SnmpV3DataEntry

cd bin
