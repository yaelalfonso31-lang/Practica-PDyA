rem set JAVA_HOME=


set ATKT_HOME=..\..\..\..\

set CLASSPATH=%JAVA_HOME%\lib\classes.zip;.;%ATKT_HOME%\jars\AdventNetSnmp.jar;%ATKT_HOME%\jars\AdventNetAgentUtilities.jar;%ATKT_HOME%\jars\AdventNetSnmpAgent.jar;%ATKT_HOME%\jars\AdventNetLogging.jar;%ATKT_HOME%\jars\AdventNetAgentRuntimeUtilities.jar;%ATKT_HOME%\jars\crimson.jar;%ATKT_HOME%\jars\jaxp.jar;%ATKT_HOME%\jars\xalan.jar;%ATKT_HOME%\reference\snmp\agent\bin;%ATKT_HOME%\reference\shoppingcart\classes

set JAVA_COMPILER=NONE

if exist "%JAVA_HOME%\bin\java.exe" goto JavaHome
echo Warning : JAVA_HOME environment variable is not set.
pause
goto Done
:JavaHome
%JAVA_HOME%\bin\java refimpl.shoppingcart.snmp.ShoppingCartAgent %*

