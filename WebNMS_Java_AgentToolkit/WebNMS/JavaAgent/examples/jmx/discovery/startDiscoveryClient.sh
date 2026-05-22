#$Id: startDiscoveryClient.sh,v 1.2 2009/08/26 04:29:02 babji Exp $
cd ../../..
#set your JAVA_HOME variable here
#JAVA_HOME=/javadir/jdk1.2.2
JAVA_COMPILER=NONE

export JAVA_HOME
export JAVA_COMPILER

CLASSPATH=$JAVA_HOME/jre/lib/rt.jar:./examples/jmx/discovery/classes:./classes:./jars/crimson.jar:./jars/jaxp.jar:./jars/xalan.jar:./jars/AdventNetSnmp.jar:./jars/AdventNetSnmpAgent.jar:./jars/AdventNetAgentToolkit.jar:./jars/xml.jar:./jars/servlet.jar:./jars/com.mortbay.jetty.jar:./servlets:./jars/AdventNetLogging.jar:./jars/AdventNetAgentRuntimeUtilities.jar:jars/AdventNetJmxAgent.jar
export CLASSPATH

$JAVA_HOME/bin/java examples.jmx.discovery.TestClient

cd examples/jmx/discovery
