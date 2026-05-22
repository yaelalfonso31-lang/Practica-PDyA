#$Id: run.sh,v 1.2 2009/08/26 04:29:21 babji Exp $
#!/bin/sh

if [ -z "${JAVA_HOME}" ]; then
   echo "JAVA_HOME is not set ..."
   exit 1
else 
	export JAVA_HOME
fi

ATKT_HOME="../../../../../"

CLASSPATH=$JAVA_HOME/jre/lib/rt.jar:.:$ATKT_HOME/jars/AdventNetAgentRuntimeUtilities.jar:$ATKT_HOME/jars/AdventNetAgentUtilities.jar:$ATKT_HOME/jars/AdventNetTL1.jar:$ATKT_HOME/jars/AdventNetTL1Agent.jar:$ATKT_HOME/jars/AdventNetLogging.jar:

export CLASSPATH

JAVA_COMPILER=NONE

export JAVA_COMPILER

java com.myCompany.myPackage.AdventNetTL1Agent $*
