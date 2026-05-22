#$Id: startJMXAgent.sh,v 1.3 2009/08/26 04:29:02 babji Exp $
#set your JAVA_HOME variable here
#JAVA_HOME=/javadir/jdk1.2.2
JAVA_COMPILER=NONE

export JAVA_HOME
export JAVA_COMPILER

cd ../../..

CLASSES=examples/jmx/discovery/classes

# Set your CLASSPATH 
CLASSPATH=$JAVA_HOME/jre/lib/rt.jar:$CLASSES:jars/crimson.jar:jars/jaxp.jar:jars/AdventNetJmxAgent.jar:jars/AdventNetAgentUtilities.jar:jars/AdventNetAgentRuntimeUtilities.jar:jars/AdventNetLogging.jar:jars/org.mortbay.jetty.jar:jars/servlet.jar:servlets:jars/crimson.jar:jars/jaxp.jar:jars/xalan.jar:./jars/com.mortbay.jetty.jar:./servlets:./jars/AdventNetLogging.jar:./jars/AdventNetAgentRuntimeUtilities.jar:jars/AdventNetJmxAgent.jar:jars/jasper.jar:jars/webserver.jar:jars/AdventNetAgentWCF.jar 
export CLASSPATH

$JAVA_HOME/bin/java examples.jmx.discovery.DynamicJmxAgent
