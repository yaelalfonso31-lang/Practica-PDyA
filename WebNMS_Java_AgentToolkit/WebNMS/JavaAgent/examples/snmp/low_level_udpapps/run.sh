# $Id: run.sh,v 1.1 2003/10/22 17:07:07 lokesh Exp $
#!/bin/sh

if [ -z "${JAVA_HOME}" ] ; then
        echo "ERROR: JAVA_HOME environment variable not set." 1>&2 
        exit 1
fi

# Set the AgentToolkit HOME
ATKT_HOME=../../../

# Set your CLASSPATH 
CLASSPATH=$ATKT_HOME/jars/AdventNetSnmp.jar:$ATKT_HOME/examples/snmp/low_level_udpapps/classes:$ATKT_HOME/jars/AdventNetLogging.jar:
export CLASSPATH

# Set your PATH 
PATH=$JAVA_HOME/bin/:$PATH
export PATH 

JAVA_COMPILER=NONE
export JAVA_COMPILER

# Run the class file 
echo "Executing the class file $1"
$JAVA_HOME/bin/java  $*
