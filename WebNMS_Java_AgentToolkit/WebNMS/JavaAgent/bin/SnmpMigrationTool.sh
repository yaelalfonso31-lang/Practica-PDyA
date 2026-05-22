#!/bin/sh

if [ -z "${JAVA_HOME}" ]; then
   echo "JAVA_HOME is not set ..."
   exit 1
else 
	export JAVA_HOME
fi

ATKT_HOME=..
export ATKT_HOME

CLASSPATH=$CLASSPATH:.:$ATKT_HOME/jars/AdventNetSNMPAgentTools.jar
export CLASSPATH

$JAVA_HOME/bin/java com.adventnet.agent.snmp.migration.ConfFileConversion
