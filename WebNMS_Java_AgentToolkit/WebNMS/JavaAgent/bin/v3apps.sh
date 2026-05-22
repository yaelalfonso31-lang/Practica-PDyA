#!/bin/sh
. ./setenv.sh

cd ..

$JAVA_HOME/bin/java -mx200M -DJAVA_HOME=$JAVA_HOME -classpath $CLASSPATH -mx200M com.adventnet.agent.v3apps.SnmpV3DataEntry

cd bin
