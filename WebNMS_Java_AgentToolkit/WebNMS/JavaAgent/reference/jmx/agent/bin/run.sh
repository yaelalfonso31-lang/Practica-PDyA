#$Id: run.sh,v 1.2 2009/08/26 06:15:39 babji Exp $
#!/bin/sh



if [ -z "${JAVA_HOME}" ]; then

   echo "JAVA_HOME is not set ..."

   exit 1

else

	export JAVA_HOME

fi




cd ../../../..
ATKT_HOME=`pwd`;

CLASSPATH=$JAVA_HOME/jre/lib/classes.zip:$JAVA_HOME/lib/tools.jar:.:$ATKT_HOME/reference/shoppingcart/classes:$ATKT_HOME/reference/jmx/agent/bin:$ATKT_HOME/jars/JimiProClasses.zip:./classes:$ATKT_HOME/jars/AdventNetSnmp.jar:$ATKT_HOME/jars/AdventNetSnmpAgent.jar:$ATKT_HOME/jars/AdventNetJmxAgent.jar:$ATKT_HOME/jars/AdventNetAgentUtilities.jar:$ATKT_HOME/jars/AdventNetAgentRuntimeUtilities.jar:$ATKT_HOME/jars/AdventNetAgentToolkit.jar:$ATKT_HOME/jars/AdventNetTL1.jar:$ATKT_HOME/jars/AdventNetTL1Agent.jar:$ATKT_HOME/jars/BuilderSwing.jar:$ATKT_HOME/jars/xml.jar:$ATKT_HOME/jars/jaxp.jar:$ATKT_HOME/jars/crimson.jar:$ATKT_HOME/jars/xalan.jar:$ATKT_HOME/jars/javax.servlet.jar:$ATKT_HOME/jars/org.mortbay.jetty.jar:$ATKT_HOME/jars/AdventNetLogging.jar:$ATKT_HOME/jars/jasper.jar:$ATKT_HOME/jars/AdventNetAgentWCF.jar:$ATKT_HOME/jars/webserver.jar:$ATKT_HOME/jars/servlet.jar



PATH=$JAVA_HOME/bin:$PATH

JAVA_COMPILER=NONE

export JAVA_HOME

export PATH

export JAVA_COMPILER

export CLASSPATH

java refimpl.shoppingcart.jmx.ShoppingCartAgent $*

cd reference/jmx/agent/bin
