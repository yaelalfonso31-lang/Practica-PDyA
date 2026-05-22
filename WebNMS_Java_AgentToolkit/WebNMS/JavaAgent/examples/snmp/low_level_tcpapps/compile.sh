# $Id: compile.sh,v 1.1 2003/10/22 17:07:07 lokesh Exp $
#!/bin/sh

if [ -z "${JAVA_HOME}" ] ; then
        echo "ERROR: JAVA_HOME environment variable is not set." 
        exit 1
fi

# Set the AgentToolkit HOME
ATKT_HOME=../../../

# Set your CLASSPATH 
CLASSPATH=$ATKT_HOME/jars/AdventNetSnmp.jar:$ATKT_HOME/jars/AdventNetSnmpAgent.jar:$ATKT_HOME/jars/AdventNetLogging.jar
export CLASSPATH

# Set your PATH 
PATH=$JAVA_HOME/bin/:$PATH
export PATH 

echo $CLASSPATH

# Compile the files 
echo "compiling source files $*"
$JAVA_HOME/bin/javac  -d classes/ $*
