#$Id: run.sh,v 1.3 2009/08/26 04:29:02 babji Exp $
#!/bin/sh

if [ -z "${JAVA_HOME}" ] ; then
        echo "ERROR: JAVA_HOME environment variable not set." 1>&2 
        exit 1
fi

# Set the AgentToolkit HOME

cd ../../..

CLASSES=examples/jmx/dynamicMBean/classes

# Set your CLASSPATH 
CLASSPATH=$JAVA_HOME/jre/lib/rt.jar:$CLASSES:jars/crimson.jar:jars/jaxp.jar:jars/AdventNetJmxAgent.jar:jars/AdventNetAgentUtilities.jar:jars/AdventNetAgentRuntimeUtilities.jar:jars/AdventNetLogging.jar:jars/org.mortbay.jetty.jar:jars/servlet.jar:servlets:jars/crimson.jar:jars/jaxp.jar:jars/xalan.jar:jars/AdventNetAgentWCF.jar:jars/jasper.jar:jars/webserver.jar:
export CLASSPATH

# Set your PATH 
PATH=$JAVA_HOME/bin/:$PATH
export PATH 

JAVA_COMPILER=NONE
export JAVA_COMPILER


# Run the class file 
echo "Executing the classes "
$JAVA_HOME/bin/java examples.jmx.dynamicmbean.DynamicJmxAgent $*


cd examples/jmx/dynamicMBean
