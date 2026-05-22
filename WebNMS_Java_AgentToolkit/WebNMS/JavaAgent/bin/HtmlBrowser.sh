#!/bin/sh

. ./setenv.sh


cd ..
ATKT_HOME=`pwd`

if [ -z "${JAVA_HOME}" ]; then
   echo "JAVA_HOME is not set ..."
   exit 1
fi

# Add your java path with path
PATH=$JAVA_HOME/bin:$PATH
export PATH

# find java version
java -version > err 2>&1
cat err | grep -i "java version" > err1 2>&1
VER=`cat err1 | cut -d' ' -f3`
NUM=`echo $VER | cut -c4` 

# Set CLASSPATH
# CLASSPATH=.:./classes:./conf:./jars/AdventNetUpdateManager.jar:./jars/AdventNetSnmp.jar:./jars/AdventNetSnmpAgent.jar:./jars/swingall.jar:./jars/crimson.jar:./jars/xmlparser.jar:./jars/jaxp.jar:./jars/JimiProClasses.zip:./jars/AdventNetAgentToolkit.jar

# Add your java path with classpath
if [ "$NUM" != "1" ]; then
	CLASSPATH=$JAVA_HOME/lib/tools.jar:$JAVA_HOME/lib/dt.jar:$JAVA_HOME/jre/lib/rt.jar:$CLASSPATH
else	
	CLASSPATH=$JAVA_HOME/lib/classes.zip:$CLASSPATH
fi
export CLASSPATH

JAVA_COMPILER=NONE
export JAVA_COMPILER

rm -f err
rm -f err1

# Java calls main class 
$JAVA_HOME/bin/java -DJAVA_HOME=$JAVA_HOME com.adventnet.agent.webbrowser.BrowserPath

