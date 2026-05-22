#!/bin/sh
. ./setenv.sh

cd ..

$JAVA_HOME/bin/java com.adventnet.utils.jmx.JmxXMLTranslator $*

cd bin
