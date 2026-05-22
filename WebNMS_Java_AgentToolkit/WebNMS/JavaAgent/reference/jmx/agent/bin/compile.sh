#$Id: compile.sh,v 1.2 2009/08/26 06:15:39 babji Exp $
#!/bin/sh

if [ -z "${JAVA_HOME}" ]; then
   echo "JAVA_HOME is not set ..."
   exit 1
else
	export JAVA_HOME
fi


JAVA_COMPILER=NONE
export JAVA_COMPILER

ATKT_HOME=../../../../
CLASSPATH=/javadir/jdk1.3/jre/lib/classes.zip:.:$ATKT_HOME/reference/shoppingcart/classes:$ATKT_HOME/jars/JimiProClasses.zip:$ATKT_HOME/classes:$ATKT_HOME/jars/AdventNetSnmp.jar:$ATKT_HOME/jars/AdventNetSnmpAgent.jar:$ATKT_HOME/jars/AdventNetJmxAgent.jar:$ATKT_HOME/jars/AdventNetAgentUtilities.jar:$ATKT_HOME/jars/AdventNetAgentRuntimeUtilities.jar:$ATKT_HOME/jars/AdventNetAgentToolkit.jar:$ATKT_HOME/jars/AdventNetTL1.jar:$ATKT_HOME/jars/AdventNetTL1Agent.jar:$ATKT_HOME/jars/BuilderSwing.jar:$ATKT_HOME/jars/xml.jar:$ATKT_HOME/jars/jaxp.jar:$ATKT_HOME/jars/crimson.jar:$ATKT_HOME/jars/xalan.jar:$ATKT_HOME/jars/javax.servlet.jar:$ATKT_HOME/jars/org.mortbay.jetty.jar:$ATKT_HOME/jars/AdventNetLogging.jar

PATH=$JAVA_HOME/bin:$PATH
export JAVA_HOME
export PATH
export CLASSPATH
JAVA_COMPILER=NONE
export JAVA_COMPILER
javac ../src/*.java -d . $*
