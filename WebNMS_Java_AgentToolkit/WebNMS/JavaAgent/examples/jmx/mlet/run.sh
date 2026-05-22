#$Id: run.sh,v 1.3 2009/08/26 04:29:02 babji Exp $
#!/bin/sh

if [ -z "${JAVA_HOME}" ] ; then
        echo "ERROR: JAVA_HOME environment variable not set." 1>&2 
        exit 1
fi

# Set the AgentToolkit HOME

cd ../../..
# Set your CLASSPATH 
CLASSPATH=$JAVA_HOME/jre/lib/rt.jar:$JAVA_HOME/lib/dt.jar:$JAVA_HOME/lib/tools.jar:./examples/jmx/mlet/classes:./classes:./jars/crimson.jar:./jars/jaxp.jar:./jars/xalan.jar:./jars/AdventNetSnmp.jar:./jars/AdventNetSnmpAgent.jar:./jars/AdventNetAgentToolkit.jar:./jars/xml.jar:./jars/servlet.jar:./jars/org.mortbay.jetty.jar:./servlets:./jars/AdventNetTL1.jar:./jars/AdventNetLogging.jar:./jars/AdventNetAgentUtilities.jar:./jars/AdventNetAgentRuntimeUtilities.jar:./jars/AdventNetJmxAgent.jar:jars/jasper.jar:jars/AdventNetAgentWCF.jar:jars/webserver.jar:
export CLASSPATH

# Set your PATH 
PATH=$JAVA_HOME/bin/:$PATH
export PATH 

JAVA_COMPILER=NONE
export JAVA_COMPILER


# Run the class file 
echo "Executing the classes "
$JAVA_HOME/bin/java examples.jmx.mlet.MLetAgent $*

cd examples/jmx/mlet
