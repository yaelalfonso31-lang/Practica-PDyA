#$Id: compile.sh,v 1.2 2009/08/26 04:29:02 babji Exp $
#!/bin/sh

if [ -z "${JAVA_HOME}" ] ; then
        echo "ERROR: JAVA_HOME environment variable not set." 1>&2 
        exit 1
fi

# Set the AgentToolkit HOME

ATKT_HOME=../../../

CLASSES=examples/jmx/jmxproxy/classes

echo $CLASSES


CLASSPATH=$JAVA_HOME/jre/lib/rt.jar:$JAVA_HOME/lib/tools.jar:$JAVA_HOME/jre/lib/rt.jar:$JAVA_HOME/lib/tools.jar:$CLASSES:classes:$ATKT_HOME/jars/AdventNetSnmp.jar:$ATKT_HOME/jars/AdventNetSnmpAgent.jar:$ATKT_HOME/jars/AdventNetJmxAgent.jar:$ATKT_HOME/jars/AdventNetAgentUtilities.jar:$ATKT_HOME/jars/AdventNetAgentRuntimeUtilities.jar:$ATKT_HOME/jars/AdventNetAgentToolkit.jar:$ATKT_HOME/jars/AdventNetTL1.jar:$ATKT_HOME/jars/AdventNetTL1Agent.jar:$ATKT_HOME/jars/BuilderSwing.jar:$ATKT_HOME/jars/xml.jar:jars/jaxp.jar:$ATKT_HOME/jars/crimson.jar:$ATKT_HOME/jars/xalan.jar:$ATKT_HOME/jars/servlet.jar:$ATKT_HOME/jars/webserver.jar:$ATKT_HOME/jars/jasper.jar:$ATKT_HOME/jars/AdventNetAgentWCF.jar:$ATKT_HOME/jars/AdventNetLogging.jar:
export CLASSPATH 

# Set your PATH 
PATH=$JAVA_HOME/bin/:$PATH
export PATH 

JAVA_COMPILER=NONE
export JAVA_COMPILER

# echo $CLASSPATH

# Compile the files 


echo "compiling source files:	 $*"

$JAVA_HOME/bin/javac  -d classes *.java

