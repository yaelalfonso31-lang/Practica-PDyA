#!/bin/sh

. ./setenv.sh

cd ..

$JAVA_HOME/bin/java -mx200M -DJAVA_HOME=$JAVA_HOME com.adventnet.agent.compiler.jmxcompiler.commandline.CmdLineJMXCompiler $*

cd bin
