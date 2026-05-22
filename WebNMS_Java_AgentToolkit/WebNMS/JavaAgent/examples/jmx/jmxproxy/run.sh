#$Id: run.sh,v 1.2 2009/08/26 04:29:02 babji Exp $
#!/bin/sh

if [ -z "${JAVA_HOME}" ] ; then
        echo "ERROR: JAVA_HOME environment variable not set." 1>&2 
        exit 1
fi

# Set the AgentToolkit HOME

cd ../../../

CLASSES=examples/jmx/jmxproxy/classes


CLASSPATH=$JAVA_HOME/jre/lib/rt.jar:$JAVA_HOME/lib/tools.jar:$JAVA_HOME/jre/lib/rt.jar:$JAVA_HOME/lib/tools.jar:$CLASSES:classes:jars/AdventNetSnmp.jar:jars/AdventNetSnmpAgent.jar:jars/AdventNetJmxAgent.jar:jars/AdventNetAgentUtilities.jar:jars/AdventNetAgentRuntimeUtilities.jar:jars/AdventNetAgentToolkit.jar:jars/AdventNetTL1.jar:jars/AdventNetTL1Agent.jar:jars/BuilderSwing.jar:jars/xml.jar:jars/jaxp.jar:jars/crimson.jar:jars/xalan.jar:jars/servlet.jar:jars/webserver.jar:jars/jasper.jar:jars/AdventNetAgentWCF.jar:jars/AdventNetLogging.jar:servlets:
export CLASSPATH 

# Set your PATH 
PATH=$JAVA_HOME/bin/:$PATH
export PATH 

JAVA_COMPILER=NONE
export JAVA_COMPILER


# Run the class file 
echo "Executing the classes "
$JAVA_HOME/bin/java examples.jmx.jmxproxy.JMXProxyAgent $*


cd examples/jmx/jmxproxy
