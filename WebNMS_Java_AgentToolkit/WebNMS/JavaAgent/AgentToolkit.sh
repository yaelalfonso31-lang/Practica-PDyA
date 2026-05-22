#!/bin/sh

ATKT_HOME=`pwd`

if [ -z "${JAVA_HOME}" ]; then
   echo "JAVA_HOME is not set ..."
   exit 1
fi

# Add your java path with path
LD_LIBRARY_PATH=$ATKT_HOME/lib:
PATH=$JAVA_HOME/bin:$PATH
export PATH LD_LIBRARY_PATH

# find java version
java -version > err 2>&1
cat err | grep -i "java version" > err1 2>&1
VER=`cat err1 | cut -d' ' -f3`
NUM=`echo $VER | cut -c4`

# Set CLASSPATH
CLASSPATH=./jars/AdventNetNPrevalent.jar:./jars/AdventNetLauncher.jar:./jars/AdventNetLicense.jar:./conf:./jars/AdventNetUpdateManagerInstaller.jar:./jars/AdventNetUtils.jar:./jars/ApiUtils.jar:./jars/AdventNetUI.jar:./jars/crimson.jar:./jars/xalan.jar:./jars/jaxp.jar:./jars/JimiProClasses.zip:./images:./jars/AdventNetAgentUIUtilities.jar:./jars/AdventNetAgentUtilities.jar:./jars/AdventNetAgentRuntimeUtilities.jar:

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

# As java source compilation  needs "com/sun/tools/javac/Main.class" of lib/tools.jar, jdk should be set as JAVA_HOME. 
# But if jre is set as JAVA_HOME, ClassNotFoundException will occur on source compilation.
# Hence this check ....
if [ ! -f ${JAVA_HOME}/lib/tools.jar ]
then
 echo ""	
 echo "#########################    !   WARNING   !  ################################################"	
 echo "### java source compilation  needs JAVA_HOME/lib/tools.jar                                  ##"
 echo "### jdk only contains this jar and not jre.                                                 ##"   
 echo "### It seems that JRE is set as JAVA_HOME in this console now.                              ##"      
 echo "### Please correct this. If not so, NoClassDefFoundError may occur on source compilation.   ##"
 echo "### This is only a warning message...                                                       ##"                               
 echo "##############################################################################################"	
 echo ""	
 # This "sleep" is to let the user have the sufficient time to read the "WARNING" message .....
 sleep 9	
fi	


# Java calls main class
$JAVA_HOME/bin/java -DJAVA_HOME=$JAVA_HOME com.adventnet.tools.launcher.Launcher -c "conf"  -tools.licenseDir "conf"

