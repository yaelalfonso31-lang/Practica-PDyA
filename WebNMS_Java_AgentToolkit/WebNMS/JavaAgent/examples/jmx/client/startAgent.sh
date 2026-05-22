#$Id: startAgent.sh,v 1.2 2009/08/26 04:29:02 babji Exp $
#!/bin/sh

#set your JAVA_HOME variable here

if [ -z "${JAVA_HOME}" ] ; then
        echo "ERROR: JAVA_HOME environment variable not set." 1>&2 
        exit 1
fi



JAVA_COMPILER=NONE

export JAVA_HOME
export JAVA_COMPILER

cd ../../..

CLASSES=examples/jmx/client/classes

# Set your CLASSPATH 
CLASSPATH=$JAVA_HOME/jre/lib/rt.jar:$JAVA_HOME/lib/dt.jar:$JAVA_HOME/lib/tools.jar:$CLASSES:jars/crimson.jar:jars/jaxp.jar:jars/AdventNetJmxAgent.jar:jars/AdventNetAgentRuntimeUtilities.jar:jars/AdventNetLogging.jar:jars/org.mortbay.jetty.jar:jars/servlet.jar:servlets:jars/jasper.jar:jars/AdventNetAgentWCF.jar:jars/webserver.jar:

export CLASSPATH

# Run the class file 
echo "Executing the classes "

$JAVA_HOME/bin/java examples.jmx.client.DynamicJmxAgent

cd examples/jmx/client
