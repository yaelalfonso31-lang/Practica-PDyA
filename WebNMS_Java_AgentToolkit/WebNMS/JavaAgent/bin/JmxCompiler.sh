#!/bin/sh

. ./setenv.sh

cd ..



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


$JAVA_HOME/bin/java -mx200M -DJAVA_HOME=$JAVA_HOME com.adventnet.agent.compiler.jmxcompiler.JMXCompiler

cd bin
