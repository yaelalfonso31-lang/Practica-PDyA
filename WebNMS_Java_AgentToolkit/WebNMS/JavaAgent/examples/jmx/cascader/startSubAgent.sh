#$Id: startSubAgent.sh,v 1.2 2009/08/26 04:29:01 babji Exp $
#!/bin/sh

if [ -z "${JAVA_HOME}" ] ; then
        echo "ERROR: JAVA_HOME environment variable not set." 1>&2 
        exit 1
fi

# Set the AgentToolkit HOME

cd ../../..
# Set your CLASSPATH 
CLASSPATH=$JAVA_HOME/lib/dt.jar:examples/jmx/cascader/classes:jars/crimson.jar:jars/jaxp.jar:jars/xalan.jar:jars/AdventNetSnmpAgent.jar:jars/AdventNetLogging.jar:jars/AdventNetAgentRuntimeUtilities.jar:jars/AdventNetJmxAgent.jar:jars/AdventNetSnmp.jar:jars/com.mortbay.Jetty.jar:jars/servlet.jar:servlets:
export CLASSPATH

# Set your PATH 
PATH=$JAVA_HOME/bin/:$PATH
export PATH 

JAVA_COMPILER=NONE
export JAVA_COMPILER


# Run the class file 
echo "Executing the classes "
$JAVA_HOME/bin/java examples.jmx.cascader.StandardJmxAgent $*

cd examples/jmx/cascader
