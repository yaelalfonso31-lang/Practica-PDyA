#!/bin/sh

cd ..

if [ -z "${JAVA_HOME}" ]; then
   echo "JAVA_HOME is not set ..."
   exit 1
else 
	export JAVA_HOME
fi

ATKT_HOME=`pwd`
LD_LIBRARY_PATH=$ATKT_HOME/lib:
export LD_LIBRARY_PATH

CLASSPATH=$JAVA_HOME/lib/dt.jar:$JAVA_HOME/lib/tools.jar:$JAVA_HOME/jre/lib/rt.jar:.:$ATKT_HOME/jars/AdventNetNPrevalent.jar:$ATKT_HOME/jars/AdventNetLauncher.jar:$ATKT_HOME/jars/AdventNetLicense.jar:$ATKT_HOME/images:$ATKT_HOME/conf:$ATKT_HOME/jars/AdventNetUpdateManagerInstaller.jar:$ATKT_HOME/jars/swingall.jar:$ATKT_HOME/jars/JimiProClasses.zip:$ATKT_HOME/mibs/classes:$ATKT_HOME/jars/AdventNetAgentRuntimeUtilities.jar:$ATKT_HOME/jars/AdventNetAgentUIUtilities.jar:$ATKT_HOME/jars/AdventNetJMXAgentTools.jar:$ATKT_HOME/jars/AdventNetSNMPAgentTools.jar:$ATKT_HOME/jars/AdventNetTL1AgentTools.jar:$ATKT_HOME/jars/AdventNetSnmp.jar:$ATKT_HOME/jars/AdventNetSnmpAgent.jar:$ATKT_HOME/jars/AdventNetAgentUtilities.jar:$ATKT_HOME/jars/AdventNetJmxAgent.jar:$ATKT_HOME/jars/AdventNetTL1Editor.jar:$ATKT_HOME/jars/AdventNetTL1.jar:$ATKT_HOME/jars/AdventNetTL1Agent.jar:$ATKT_HOME/jars/AdventNetRefImpl.jar:$ATKT_HOME/jars/AdventNetRuleEngine.jar:$ATKT_HOME/jars/BuilderSwing.jar:$ATKT_HOME/jars/servlet.jar:$ATKT_HOME/jars/webserver.jar:$ATKT_HOME/servlets:$ATKT_HOME/jars/crimson.jar:$ATKT_HOME/jars/jaxp.jar:$ATKT_HOME/jars/xalan.jar:$ATKT_HOME/jars/AdventNetJMacs.jar:$ATKT_HOME/jars/AdventNetAppMgmt.jar:$ATKT_HOME/jars/AdventNetUtils.jar:$ATKT_HOME/jars/ApiUtils.jar:$ATKT_HOME/jars/AdventNetLogging.jar:$ATKT_HOME/jars/AdventNetCCLUtils.jar:$ATKT_HOME/jars/jasper.jar:$ATKT_HOME/jars/AdventNetAgentWCF.jar:$ATKT_HOME/jars/MibBrowser.jar:$ATKT_HOME/jars/AdventNetCCLXMLParser.jar:$ATKT_HOME/jars/AdventNetSNMPv3AdminTool.jar

export CLASSPATH

JAVA_COMPILER=NONE
export JAVA_COMPILER

cd bin
