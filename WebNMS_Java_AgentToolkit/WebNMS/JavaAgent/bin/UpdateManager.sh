#!/bin/sh
# Searching for java in your system.

cd ..

PRODUCT_HOME=.
export PRODUCT_HOME

JAVA_EXE=`which java`
if [ $? -ne 0 ]; then
	echo java command not found
	exit 1
fi

JAVA_HOME_DIR=`dirname $JAVA_EXE`

JAVA_HOME=`dirname $JAVA_HOME_DIR`

JAVA_COMPILER=NONE
export JAVA_HOME JAVA_COMPILER
LD_LIBRARY_PATH=./lib:$LD_LIBRARY_PATH
export LD_LIBRARY_PATH
CLASSPATH=./jars/AdventNetUpdateManagerInstaller.jar:./jars/crimson.jar:./jars/jaxp.jar:./jars/JimiProClasses.zip:./jars/xalan.jar
export CLASSPATH

$JAVA_HOME/bin/java -Xmx100m com.adventnet.tools.update.installer.UpdateManager -u conf $*
cd bin

