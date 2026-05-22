#$Id: compile.sh,v 1.2 2009/08/26 04:29:15 babji Exp $
#!/bin/sh

if [ -z "${JAVA_HOME}" ]; then
   echo "JAVA_HOME is not set ..."
   exit 1
else 
	export JAVA_HOME
fi


JAVA_COMPILER=NONE
export JAVA_COMPILER

ATKT_HOME=../../../../../..
CLASSPATH=/javadir/jdk1.3/jre/lib/classes.zip:.:$ATKT_HOME/jars/AdventNetSnmp.jar:$ATKT_HOME/jars/AdventNetAgentUtilities.jar:$ATKT_HOME/jars/AdventNetSnmpAgent.jar:$ATKT_HOME/jars/AdventNetLogging.jar:$ATKT_HOME/jars/AdventNetAgentRuntimeUtilities.jar:$ATKT_HOME/jars/crimson.jar:$ATKT_HOME/jars/jaxp.jar:$ATKT_HOME/jars/xalan.jar

PATH=$JAVA_HOME/bin:$PATH
export JAVA_HOME
export PATH
export CLASSPATH 
JAVA_COMPILER=NONE 
export JAVA_COMPILER 
javac ../src/examples/snmp/tables/*.java ../src/examples/tables/userStorageModel/info/*.java -d . $*
