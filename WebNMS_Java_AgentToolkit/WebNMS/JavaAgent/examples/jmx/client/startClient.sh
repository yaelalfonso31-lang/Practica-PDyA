#$Id: startClient.sh,v 1.2 2009/08/26 04:29:02 babji Exp $
#!/bin/sh

#set your JAVA_HOME variable here

if [ -z "${JAVA_HOME}" ] ; then
        echo "ERROR: JAVA_HOME environment variable not set." 1>&2 
        exit 1
fi


cd ../../..

JAVA_COMPILER=NONE

export JAVA_HOME
export JAVA_COMPILER

CLASSPATH=$JAVA_HOME/jre/lib/rt.jar::$JAVA_HOME/lib/dt.jar:$JAVA_HOME/lib/tools.jar:./examples/jmx/client/classes:./classes:./jars/crimson.jar:./jars/jaxp.jar:./jars/xalan.jar:./jars/AdventNetSnmp.jar:./jars/AdventNetSnmpAgent.jar:./jars/AdventNetAgentToolkit.jar:./jars/xml.jar:./jars/servlet.jar:./jars/org.mortbay.jetty.jar:./servlets:./jars/AdventNetJmxAgent.jar:./jars/AdventNetAgentRuntimeUtilities.jar:./jars/AdventNetLogging.jar:
export CLASSPATH

# Run the class file 
echo "Executing the classes "

$JAVA_HOME/bin/java examples.jmx.client.DynamicJmxClient  $*

cd examples/jmx/client
