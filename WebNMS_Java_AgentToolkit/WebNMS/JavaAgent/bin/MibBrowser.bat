rem #$Id: MibBrowser.bat,v 1.1 2003/10/22 17:02:11 lokesh Exp $


call .\setenv.bat

cd ..

%JAVA_HOME%\bin\java -mx200M com.adventnet.agent.utilities.ui.snmp.MibBrowserApplication

cd bin
