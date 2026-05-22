

call .\setenv.bat

cd ..

%JAVA_HOME%\bin\java -mx200M com.adventnet.snmp.snmpv3.ui.RemoteConfiguration 

cd bin
