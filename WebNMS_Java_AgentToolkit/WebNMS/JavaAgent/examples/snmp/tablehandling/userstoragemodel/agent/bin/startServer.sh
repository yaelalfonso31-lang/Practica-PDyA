# $Id: startServer.sh,v 1.1 2003/10/22 17:07:16 lokesh Exp $
#!/bin/sh

if [ -z "${JAVA_HOME}" ] ; then
        echo "ERROR: JAVA_HOME environment variable not set." 1>&2 
        exit 1
fi

# Set the AgentToolkit HOME
ATKT_HOME=../../../../../../

# Set your CLASSPATH 
CLASSPATH=$ATKT_HOME/classes:$ATKT_HOME/jars/crimson.jar:$ATKT_HOME/jars/jaxp.jar:$ATKT_HOME/jars/xalan.jar:$ATKT_HOME/jars/AdventNetSnmpAgent.jar:$ATKT_HOME/jars/AdventNetSnmp.jar:.:/$ATKT_HOME/jars/AdventNetAgentRuntimeUtilities.jar:$JAVA_HOME/lib/classes.zip:$ATKT_HOME/mibs:$ATKT_HOME/mibs/classes:$ATKT_HOME/mibs/datafiles:./classes:$CLASSPATH
export CLASSPATH

# Set your PATH 
PATH=$JAVA_HOME/bin/:$PATH
export PATH 

JAVA_COMPILER=NONE
export JAVA_COMPILER

# Run the class file 
echo "Executing the class file ServerInfoProvider"
$JAVA_HOME/bin/java examples.tables.userStorageModel.info.ServerInfoProvider
